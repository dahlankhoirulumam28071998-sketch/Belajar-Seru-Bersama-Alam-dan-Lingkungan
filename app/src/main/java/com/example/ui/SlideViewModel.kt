package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ProgressDataStore
import com.example.data.SlideDeckData
import com.example.model.SlidePage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SlideUiState(
    val currentPageNumber: Int = 1,
    val navigationDirection: Int = 1,
    val backStack: List<Int> = emptyList(),
    val lastSavedPage: Int = 1,
    val visitedPages: Set<Int> = setOf(1),
    val openedLinks: Set<String> = emptySet()
) {
    val currentPage: SlidePage
        get() = SlideDeckData.getPage(currentPageNumber)

    val canNavigateBack: Boolean
        get() = backStack.isNotEmpty() || currentPageNumber != 1
}

class SlideViewModel(application: Application) : AndroidViewModel(application) {

    private val progressDataStore = ProgressDataStore(application.applicationContext)

    private val _uiState = MutableStateFlow(SlideUiState())
    val uiState: StateFlow<SlideUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            progressDataStore.progressFlow.collect { stored ->
                _uiState.update { state ->
                    state.copy(
                        lastSavedPage = stored.lastVisitedPage,
                        visitedPages = stored.visitedPages,
                        openedLinks = stored.openedLinks
                    )
                }
            }
        }
    }

    fun navigateTo(targetPage: Int) {
        val clamped = targetPage.coerceIn(1, 75)
        val current = _uiState.value.currentPageNumber
        if (clamped == current) return

        val direction = if (clamped >= current) 1 else -1
        _uiState.update { state ->
            val updatedStack = if (clamped == 1) {
                emptyList()
            } else {
                (state.backStack + current).takeLast(50)
            }
            state.copy(
                currentPageNumber = clamped,
                navigationDirection = direction,
                backStack = updatedStack
            )
        }

        viewModelScope.launch {
            progressDataStore.recordPageVisit(clamped)
        }
    }

    fun navigateBack() {
        val state = _uiState.value
        val previous = state.backStack.lastOrNull()
        val target = previous ?: if (state.currentPageNumber != 1) 1 else return
        val newStack = if (previous != null) state.backStack.dropLast(1) else emptyList()

        _uiState.update {
            it.copy(
                currentPageNumber = target,
                navigationDirection = -1,
                backStack = newStack
            )
        }

        viewModelScope.launch {
            progressDataStore.recordPageVisit(target)
        }
    }

    fun markLinkOpened(url: String) {
        viewModelScope.launch {
            progressDataStore.recordLinkOpened(url)
        }
    }
}
