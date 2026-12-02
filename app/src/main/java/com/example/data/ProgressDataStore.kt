package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.jelajahDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "jelajah_ipas_slide_progress"
)

data class StoredProgress(
    val lastVisitedPage: Int = 1,
    val visitedPages: Set<Int> = setOf(1),
    val openedLinks: Set<String> = emptySet()
)

class ProgressDataStore(private val context: Context) {

    private object Keys {
        val LAST_VISITED_PAGE = intPreferencesKey("last_visited_page")
        val VISITED_PAGES = stringSetPreferencesKey("visited_pages")
        val OPENED_LINKS = stringSetPreferencesKey("opened_links")
    }

    val progressFlow: Flow<StoredProgress> = context.jelajahDataStore.data.map { prefs ->
        val lastPage = prefs[Keys.LAST_VISITED_PAGE] ?: 1
        val visited = prefs[Keys.VISITED_PAGES]
            ?.mapNotNull { it.toIntOrNull() }
            ?.toSet()
            ?.ifEmpty { setOf(1) }
            ?: setOf(1)
        val links = prefs[Keys.OPENED_LINKS] ?: emptySet()
        StoredProgress(
            lastVisitedPage = lastPage.coerceIn(1, 75),
            visitedPages = visited,
            openedLinks = links
        )
    }

    suspend fun recordPageVisit(pageNumber: Int) {
        context.jelajahDataStore.edit { prefs ->
            prefs[Keys.LAST_VISITED_PAGE] = pageNumber
            val current = prefs[Keys.VISITED_PAGES]?.toMutableSet() ?: mutableSetOf("1")
            current.add(pageNumber.toString())
            prefs[Keys.VISITED_PAGES] = current
        }
    }

    suspend fun recordLinkOpened(url: String) {
        context.jelajahDataStore.edit { prefs ->
            val current = prefs[Keys.OPENED_LINKS]?.toMutableSet() ?: mutableSetOf()
            current.add(url)
            prefs[Keys.OPENED_LINKS] = current
        }
    }
}
