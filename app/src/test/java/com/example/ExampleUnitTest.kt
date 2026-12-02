package com.example

import com.example.data.SlideDeckData
import com.example.model.HotspotAction
import com.example.model.LinkType
import com.example.model.SlideSection
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun `slide deck covers all 75 pages and valid hotspot targets`() {
        assertEquals(75, SlideDeckData.pages.size)
        assertEquals(SlideSection.COVER, SlideDeckData.getPage(1).section)
        assertEquals(SlideSection.PROFIL, SlideDeckData.getPage(2).section)
        assertEquals(SlideSection.MENU, SlideDeckData.getPage(3).section)
        assertEquals(SlideSection.MATERI_LIST, SlideDeckData.getPage(4).section)
        assertEquals(SlideSection.EVALUASI_LIST, SlideDeckData.getPage(47).section)
        assertEquals(SlideSection.VIDEO_PEMBELAJARAN_LIST, SlideDeckData.getPage(56).section)
        assertEquals(SlideSection.VIDEO_EXPERIMENT_LIST, SlideDeckData.getPage(66).section)
        assertEquals(SlideSection.TATA_CARA_LIST, SlideDeckData.getPage(71).section)

        for (pageNumber in 1..75) {
            val page = SlideDeckData.getPage(pageNumber)
            assertEquals(pageNumber, page.pageNumber)
            assertTrue("Hotspots missing for slide $pageNumber", page.hotspots.isNotEmpty())
            page.hotspots.forEach { hotspot ->
                assertTrue(hotspot.xFraction in 0f..1f)
                assertTrue(hotspot.yFraction in 0f..1f)
                assertTrue(hotspot.widthFraction > 0f && hotspot.heightFraction > 0f)
                if (hotspot.action is HotspotAction.NavigateToSlide) {
                    assertTrue(hotspot.action.targetPage in 1..75)
                }
            }
        }
    }

    @Test
    fun `menu navigates to all five main sections`() {
        val menuTargets = SlideDeckData.getPage(3).hotspots
            .mapNotNull { (it.action as? HotspotAction.NavigateToSlide)?.targetPage }
            .toSet()
        assertEquals(setOf(1, 4, 47, 56, 66, 71), menuTargets)
    }

    @Test
    fun `materi chapters span 8 chapters sequentially`() {
        val materiPages = (5..46).map { SlideDeckData.getPage(it) }
        assertTrue(materiPages.all { it.section == SlideSection.MATERI })
        assertEquals((1..8).toSet(), materiPages.mapNotNull { it.babNumber }.toSet())
    }

    @Test
    fun `all 8 ZEP QUIZ URLs and 13 YouTube links match expected slides`() {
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
