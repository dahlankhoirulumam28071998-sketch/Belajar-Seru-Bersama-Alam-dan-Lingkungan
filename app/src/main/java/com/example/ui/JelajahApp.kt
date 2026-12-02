package com.example.ui

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.BackHandler
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.model.ExternalResourceLink
import com.example.model.HotspotAction
import kotlinx.coroutines.launch

@Composable
fun JelajahApp(
    viewModel: SlideViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var fallbackLinkDialog by remember { mutableStateOf<ExternalResourceLink?>(null) }

    BackHandler(enabled = uiState.canNavigateBack) {
        viewModel.navigateBack()
    }

    val copyLink: (ExternalResourceLink) -> Unit = { link ->
        copyUrlToClipboard(context, link.title, link.url)
        coroutineScope.launch {
            snackbarHostState.showSnackbar(context.getString(R.string.link_copied_message))
        }
    }

    val openExternalLink: (ExternalResourceLink) -> Unit = { link ->
        viewModel.markLinkOpened(link.url)
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link.url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            copyUrlToClipboard(context, link.title, link.url)
            fallbackLinkDialog = link
            coroutineScope.launch {
                snackbarHostState.showSnackbar(context.getString(R.string.link_open_error))
            }
        }
    }

    SlideViewerScreen(
        uiState = uiState,
        snackbarHostState = snackbarHostState,
        fallbackLinkDialog = fallbackLinkDialog,
        onDismissFallbackDialog = { fallbackLinkDialog = null },
        onHotspotClick = { action ->
            when (action) {
                is HotspotAction.NavigateToSlide -> viewModel.navigateTo(action.targetPage)
                is HotspotAction.OpenExternalLink -> openExternalLink(action.link)
            }
        },
        onNavigateToPage = viewModel::navigateTo,
        onOpenLink = openExternalLink,
        onCopyLink = copyLink
    )
}

private fun copyUrlToClipboard(context: Context, label: String, url: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
    clipboard?.setPrimaryClip(ClipData.newPlainText(label, url))
}
