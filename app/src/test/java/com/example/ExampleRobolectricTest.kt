package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.SlideDeckData
import com.example.model.HotspotAction
import com.example.model.LinkType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read app name from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Yuk, Jelajah IPAS!", appName)
    }

    @Test
    fun `all 75 slide assets and metadata exist and hotspots are valid`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals(75, SlideDeckData.pages.size)

        for (pageNumber in 1..75) {
            val page = SlideDeckData.getPage(pageNumber)
            assertEquals(pageNumber, page.pageNumber)
            assertTrue("Hotspots missing for slide $pageNumber", page.hotspots.isNotEmpty())

            page.hotspots.forEach { hotspot ->
                assertTrue(hotspot.xFraction in 0f..1f)
                assertTrue(hotspot.yFraction in 0f..1f)
                assertTrue(hotspot.widthFraction > 0f && hotspot.heightFraction > 0f)
                if (hotspot.action is HotspotAction.NavigateToSlide) {
                    val target = hotspot.action.targetPage
                    assertTrue("Invalid target $target on slide $pageNumber", target in 1..75)
                }
            }

            context.assets.open(SlideDeckData.assetPath(pageNumber)).use { stream ->
                assertTrue("Empty asset for slide $pageNumber", stream.available() > 0)
            }
        }
    }

    @Test
    fun `all 8 ZEP QUIZ URLs and 13 YouTube links match expected slides`() {
        assertEquals(8, SlideDeckData.zepQuizLinks.size)
        val expectedQuizUrls = mapOf(
            48 to "https://quiz.zep.us/id/play/lrWOdR",
            49 to "https://quiz.zep.us/id/play/lrWOno",
            50 to "https://quiz.zep.us/id/play/vlWOb9",
            51 to "https://quiz.zep.us/id/play/xp7Pd7",
            52 to "https://quiz.zep.us/id/play/M1nYVg",
            53 to "https://quiz.zep.us/id/play/z57W4m",
            54 to "https://quiz.zep.us/id/play/GdaWYg",
            55 to "https://quiz.zep.us/id/play/NJB6kv"
        )
        expectedQuizUrls.forEach { (page, url) ->
            val link = SlideDeckData.getPage(page).externalLink
            assertNotNull(link)
            assertEquals(LinkType.ZEP_QUIZ, link!!.type)
            assertEquals(url, link.url)
        }

        val expectedVideoPages = (57..65).toList() + (67..70).toList()
        assertEquals(expectedVideoPages.size, SlideDeckData.youtubeLinks.size)
        expectedVideoPages.forEach { page ->
            val link = SlideDeckData.getPage(page).externalLink
            assertNotNull("Missing YouTube link on slide $page", link)
            assertEquals(LinkType.YOUTUBE, link!!.type)
            assertTrue(link.url.startsWith("https://www.youtube.com/"))
        }
    }
}
