package com.example.ui

import android.content.Context
import android.graphics.BitmapFactory
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SlideDeckData
import com.example.model.ExternalResourceLink
import com.example.model.HotspotAction
import com.example.model.LinkType
import com.example.model.SlidePage
import com.example.model.SlideSection
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private const val SLIDE_ASPECT_RATIO = 1410f / 2250f

@Composable
fun SlideViewerScreen(
    uiState: SlideUiState,
    snackbarHostState: SnackbarHostState,
    fallbackLinkDialog: ExternalResourceLink?,
    onDismissFallbackDialog: () -> Unit,
    onHotspotClick: (HotspotAction) -> Unit,
    onNavigateToPage: (Int) -> Unit,
    onOpenLink: (ExternalResourceLink) -> Unit,
    onCopyLink: (ExternalResourceLink) -> Unit
) {
    val page = uiState.currentPage
    val backdropGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFAE2B),
            Color(0xFFF3BA42),
            Color(0xFF7BB82D)
        )
    )

    Scaffold(
        containerColor = Color.Transparent,
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            SlideBottomBar(
                page = page,
                onNavigateToPage = onNavigateToPage,
                onOpenLink = onOpenLink,
                onCopyLink = onCopyLink
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(backdropGradient)
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = page,
                transitionSpec = {
                    val dir = if (uiState.navigationDirection >= 0) 1 else -1
                    (slideInHorizontally(animationSpec = tween(220)) { width -> dir * (width / 5) } +
                        fadeIn(animationSpec = tween(180))) togetherWith
                        (slideOutHorizontally(animationSpec = tween(180)) { width -> -dir * (width / 6) } +
                            fadeOut(animationSpec = tween(150)))
                },
                label = "slide_page_transition"
            ) { targetPage ->
                SlideCanvas(
                    page = targetPage,
                    onHotspotClick = onHotspotClick,
                    onSwipePrev = targetPage.swipePrevPage?.let { prev -> { onNavigateToPage(prev) } },
                    onSwipeNext = targetPage.swipeNextPage?.let { next -> { onNavigateToPage(next) } }
                )
            }
        }
    }

    if (fallbackLinkDialog != null) {
        ExternalLinkFallbackDialog(
            link = fallbackLinkDialog,
            onDismiss = onDismissFallbackDialog,
            onCopy = { onCopyLink(fallbackLinkDialog) },
            onRetryOpen = {
                onDismissFallbackDialog()
                onOpenLink(fallbackLinkDialog)
            }
        )
    }
}

@Composable
private fun SlideCanvas(
    page: SlidePage,
    onHotspotClick: (HotspotAction) -> Unit,
    onSwipePrev: (() -> Unit)?,
    onSwipeNext: (() -> Unit)?
) {
    val context = LocalContext.current
    val slideBitmap by produceState<ImageBitmap?>(initialValue = null, key1 = page.pageNumber) {
        value = loadSlideBitmap(context, page.pageNumber)
    }

    var dragAccumulated by remember(page.pageNumber) { mutableFloatStateOf(0f) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .then(
                if (onSwipePrev != null || onSwipeNext != null) {
                    Modifier.pointerInput(page.pageNumber) {
                        detectHorizontalDragGestures(
                            onDragStart = { dragAccumulated = 0f },
                            onHorizontalDrag = { _, dragAmount ->
                                dragAccumulated += dragAmount
                            },
                            onDragEnd = {
                                val threshold = 90f
                                when {
                                    dragAccumulated < -threshold && onSwipeNext != null -> onSwipeNext()
                                    dragAccumulated > threshold && onSwipePrev != null -> onSwipePrev()
                                }
                                dragAccumulated = 0f
                            }
                        )
                    }
                } else {
                    Modifier
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        val maxW = maxWidth
        val maxH = maxHeight
        val containerRatio = maxW.value / maxH.value.coerceAtLeast(1f)
        val (slideW, slideH) = if (containerRatio > SLIDE_ASPECT_RATIO) {
            (maxH * SLIDE_ASPECT_RATIO) to maxH
        } else {
            maxW to (maxW / SLIDE_ASPECT_RATIO)
        }

        Box(
            modifier = Modifier
                .size(width = slideW, height = slideH)
                .testTag("slide_canvas_${page.pageNumber}"),
            contentAlignment = Alignment.Center
        ) {
            val bitmap = slideBitmap
            if (bitmap != null) {
                Image(
                    bitmap = bitmap,
                    contentDescription = stringResource(
                        id = R.string.slide_desc_format,
                        page.pageNumber,
                        page.title
                    ),
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }

            page.hotspots.forEach { hotspot ->
                val shape = if (hotspot.isCircle) CircleShape else RoundedCornerShape(16.dp)
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .offset(
                            x = slideW * hotspot.xFraction,
                            y = slideH * hotspot.yFraction
                        )
                        .size(
                            width = slideW * hotspot.widthFraction,
                            height = slideH * hotspot.heightFraction
                        )
                        .minimumInteractiveComponentSize()
                        .clip(shape)
                        .clickable(onClickLabel = hotspot.contentDescription) {
                            onHotspotClick(hotspot.action)
                        }
                        .semantics {
                            contentDescription = hotspot.contentDescription
                            role = Role.Button
                        }
                        .testTag(hotspot.testTag)
                )
            }
        }
    }
}

@Composable
private fun SlideBottomBar(
    page: SlidePage,
    onNavigateToPage: (Int) -> Unit,
    onOpenLink: (ExternalResourceLink) -> Unit,
    onCopyLink: (ExternalResourceLink) -> Unit
) {
    val externalLink = page.externalLink
    val showChapterBar = page.section == SlideSection.MATERI || page.section == SlideSection.TATA_CARA

    if (externalLink == null && !showChapterBar) return

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        if (externalLink != null) {
            ExternalLinkActionBar(
                link = externalLink,
                onOpenLink = { onOpenLink(externalLink) },
                onCopyLink = { onCopyLink(externalLink) }
            )
        } else if (showChapterBar) {
            ChapterProgressPill(
                page = page,
                onPrev = page.swipePrevPage?.let { prev -> { onNavigateToPage(prev) } },
                onNext = page.swipeNextPage?.let { next -> { onNavigateToPage(next) } },
                onMenu = { onNavigateToPage(3) }
            )
        }
    }
}

@Composable
private fun ExternalLinkActionBar(
    link: ExternalResourceLink,
    onOpenLink: () -> Unit,
    onCopyLink: () -> Unit
) {
    val isYouTube = link.type == LinkType.YOUTUBE
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
        tonalElevation = 6.dp,
        shadowElevation = 6.dp,
        modifier = Modifier.widthIn(max = 560.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = link.title,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = link.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            FilledTonalIconButton(
                onClick = onCopyLink,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("btn_copy_external_link")
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = stringResource(R.string.action_copy_link)
                )
            }

            Button(
                onClick = onOpenLink,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isYouTube) Color(0xFFD32F2F) else MaterialTheme.colorScheme.primary
                ),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag(if (isYouTube) "btn_open_youtube" else "btn_open_zep_quiz")
            ) {
                Icon(
                    imageVector = if (isYouTube) Icons.Rounded.PlayArrow else Icons.Rounded.Quiz,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(
                        if (isYouTube) R.string.action_open_youtube else R.string.action_open_quiz
                    ),
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun ChapterProgressPill(
    page: SlidePage,
    onPrev: (() -> Unit)?,
    onNext: (() -> Unit)?,
    onMenu: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(999.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
        tonalElevation = 4.dp,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            IconButton(
                onClick = onMenu,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("pill_btn_menu")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Home,
                    contentDescription = stringResource(R.string.action_menu),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            if (onPrev != null) {
                IconButton(
                    onClick = onPrev,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("pill_btn_prev")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                        contentDescription = stringResource(R.string.action_back)
                    )
                }
            }

            val pageLabel = if (page.pageInBab != null && page.totalInBab != null && page.babNumber != null) {
                "Bab ${page.babNumber} • ${page.pageInBab}/${page.totalInBab}"
            } else {
                page.title
            }
            Text(
                text = pageLabel,
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 8.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            if (onNext != null) {
                IconButton(
                    onClick = onNext,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("pill_btn_next")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                        contentDescription = stringResource(R.string.action_next)
                    )
                }
            }
        }
    }
}

@Composable
private fun ExternalLinkFallbackDialog(
    link: ExternalResourceLink,
    onDismiss: () -> Unit,
    onCopy: () -> Unit,
    onRetryOpen: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = link.title,
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = link.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = link.url,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        },
        confirmButton = {
            Button(onClick = onRetryOpen) {
                Text(
                    text = stringResource(
                        if (link.type == LinkType.YOUTUBE) R.string.action_open_youtube else R.string.action_open_quiz
                    )
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onCopy) {
                Text(text = stringResource(R.string.action_copy_link))
            }
        }
    )
}

private suspend fun loadSlideBitmap(context: Context, pageNumber: Int): ImageBitmap? =
    withContext(Dispatchers.IO) {
        runCatching {
            context.assets.open(SlideDeckData.assetPath(pageNumber)).use { stream ->
                BitmapFactory.decodeStream(stream)?.asImageBitmap()
            }
        }.getOrNull()
    }
