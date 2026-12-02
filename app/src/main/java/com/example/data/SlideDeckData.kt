package com.example.data

import java.net.URLEncoder
import com.example.model.ExternalResourceLink
import com.example.model.HotspotAction
import com.example.model.LinkType
import com.example.model.SlideHotspot
import com.example.model.SlidePage
import com.example.model.SlideSection

object SlideDeckData {

    private const val PAGE_COVER = 1
    private const val PAGE_PROFIL = 2
    private const val PAGE_MENU = 3
    private const val PAGE_MATERI_LIST = 4
    private const val PAGE_EVALUASI_LIST = 47
    private const val PAGE_VIDEO_PEMB_LIST = 56
    private const val PAGE_VIDEO_EXP_LIST = 66
    private const val PAGE_TATA_CARA_LIST = 71

    private val babTitles = mapOf(
        1 to "Keajaiban Tubuhku",
        2 to "Dahulu, Kini, dan Nanti",
        3 to "Peduli dan Berbagi",
        4 to "Siklus Hidup yang Menakjubkan",
        5 to "Bijak Berbelanja Kebutuhan",
        6 to "Energi, Sang Pemberi Kekuatan!",
        7 to "Jejak Penjelajah",
        8 to "Rahasia Tiga Wujud Zat"
    )

    private val materiRanges = listOf(
        1 to (5..11),
        2 to (12..17),
        3 to (18..22),
        4 to (23..27),
        5 to (28..32),
        6 to (33..37),
        7 to (38..42),
        8 to (43..46)
    )

    val zepQuizLinks: Map<Int, ExternalResourceLink> = mapOf(
        48 to ExternalResourceLink(
            type = LinkType.ZEP_QUIZ,
            title = "Evaluasi Bab 1: Keajaiban Tubuhku",
            subtitle = "ZEP QUIZ • Kuis oleh naila",
            url = "https://quiz.zep.us/id/play/lrWOdR"
        ),
        49 to ExternalResourceLink(
            type = LinkType.ZEP_QUIZ,
            title = "Evaluasi Bab 2: Dahulu, Kini, dan Nanti",
            subtitle = "ZEP QUIZ • Kuis oleh naila",
            url = "https://quiz.zep.us/id/play/lrWOno"
        ),
        50 to ExternalResourceLink(
            type = LinkType.ZEP_QUIZ,
            title = "Evaluasi Bab 3: Peduli dan Berbagi",
            subtitle = "ZEP QUIZ • Kuis oleh naila",
            url = "https://quiz.zep.us/id/play/vlWOb9"
        ),
        51 to ExternalResourceLink(
            type = LinkType.ZEP_QUIZ,
            title = "Evaluasi Bab 4: Siklus Hidup yang Menakjubkan",
            subtitle = "ZEP QUIZ • Kuis oleh naila",
            url = "https://quiz.zep.us/id/play/xp7Pd7"
        ),
        52 to ExternalResourceLink(
            type = LinkType.ZEP_QUIZ,
            title = "Evaluasi Bab 5: Bijak Berbelanja Kebutuhan",
            subtitle = "ZEP QUIZ • Kuis oleh naila",
            url = "https://quiz.zep.us/id/play/M1nYVg"
        ),
        53 to ExternalResourceLink(
            type = LinkType.ZEP_QUIZ,
            title = "Evaluasi Bab 6: Energi, Sang Pemberi Kekuatan!",
            subtitle = "ZEP QUIZ • Kuis oleh naila",
            url = "https://quiz.zep.us/id/play/z57W4m"
        ),
        54 to ExternalResourceLink(
            type = LinkType.ZEP_QUIZ,
            title = "Evaluasi Bab 7: Jejak Penjelajah",
            subtitle = "ZEP QUIZ • Kuis oleh naila",
            url = "https://quiz.zep.us/id/play/GdaWYg"
        ),
        55 to ExternalResourceLink(
            type = LinkType.ZEP_QUIZ,
            title = "Evaluasi Bab 8: Rahasia Tiga Wujud Zat",
            subtitle = "ZEP QUIZ • Kuis oleh naila",
            url = "https://quiz.zep.us/id/play/NJB6kv"
        )
    )

    private fun youtubeSearchUrl(query: String): String =
        "https://www.youtube.com/results?search_query=" + URLEncoder.encode(query, "UTF-8")

    val youtubeLinks: Map<Int, ExternalResourceLink> = mapOf(
        57 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Pancaindra Manusia: Bagian dan Fungsinya | IPAS SD",
            subtitle = "YouTube • Ruang Belajar Channel (Bab 1)",
            url = youtubeSearchUrl("Pancaindra Manusia Bagian dan Fungsinya IPAS SD Ruang Belajar Channel")
        ),
        58 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "IPAS Kelas 3 | Bab 2 Dahulu Kini dan Nanti | Rangkuman Kurikulum Merdeka",
            subtitle = "YouTube • Mudah Ingat SD (Bab 2)",
            url = youtubeSearchUrl("IPAS Kelas 3 Bab 2 Dahulu Kini dan Nanti Rangkuman Kurikulum Merdeka Mudah Ingat SD")
        ),
        59 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Animasi Pembelajaran Siklus Hidup Manusia",
            subtitle = "YouTube • wijaysarsipp (Bab 3)",
            url = youtubeSearchUrl("Animasi Pembelajaran Siklus Hidup Manusia wijaysarsipp")
        ),
        60 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Daur Hidup Hewan: Metamorfosis dan Ametamorfosis",
            subtitle = "YouTube • Ruang Belajar Channel (Bab 4 - 1/2)",
            url = youtubeSearchUrl("Daur Hidup Hewan Metamorfosis dan Ametamorfosis Ruang Belajar Channel")
        ),
        61 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Animasi Pembelajaran Siklus Hidup Tumbuhan | IPAS Kelas 3 Bab 4",
            subtitle = "YouTube • Bu Guru Ria (Bab 4 - 2/2)",
            url = youtubeSearchUrl("Animasi Pembelajaran Siklus Hidup Tumbuhan IPAS Kelas 3 Bab 4 Bu Guru Ria")
        ),
        62 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "KENALI JENIS UANG DAN FUNGSINYA || RANGKUMAN MATERI IPAS || FASE B",
            subtitle = "YouTube • enno dewi (Bab 5)",
            url = youtubeSearchUrl("KENALI JENIS UANG DAN FUNGSINYA RANGKUMAN MATERI IPAS FASE B enno dewi")
        ),
        63 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Perubahan Energi di Sekitar Kita | IPAS Kelas 4 Bab 1",
            subtitle = "YouTube • Ruang Belajar Channel (Bab 6)",
            url = youtubeSearchUrl("Perubahan Energi di Sekitar Kita IPAS Kelas 4 Bab 1 Ruang Belajar Channel")
        ),
        64 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Video Pembelajaran Belanja di Pasar Tradisional",
            subtitle = "YouTube • HM Virtual Reality (Bab 7)",
            url = youtubeSearchUrl("Video Pembelajaran Belanja di Pasar Tradisional HM Virtual Reality")
        ),
        65 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Perubahan Wujud Benda | IPA | SayaBisa",
            subtitle = "YouTube • SayaBisa (Bab 8)",
            url = youtubeSearchUrl("Perubahan Wujud Benda IPA SayaBisa")
        ),
        67 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "60 Hari pelihara Ulat bulu sampai berubah menjadi kupu-kupu langka",
            subtitle = "YouTube • Dunia Makro (Eksperimen Bab 4 - 1/2)",
            url = youtubeSearchUrl("60 Hari pelihara Ulat bulu sampai berubah menjadi kupu-kupu langka Dunia Makro")
        ),
        68 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Eksperimen Sains: Kacang Ajaib | Cara mudah Menanam Kacang di Dalam Gelas",
            subtitle = "YouTube • Studycle Kids (Eksperimen Bab 4 - 2/2)",
            url = youtubeSearchUrl("Eksperimen Sains Kacang Ajaib Cara mudah Menanam Kacang di Dalam Gelas Studycle Kids")
        ),
        69 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Membuat Kincir Angin Dari Kertas Origami Yang Mudah",
            subtitle = "YouTube • Patmawati Hasan (Eksperimen Bab 6)",
            url = youtubeSearchUrl("Membuat Kincir Angin Dari Kertas Origami Yang Mudah Patmawati Hasan")
        ),
        70 to ExternalResourceLink(
            type = LinkType.YOUTUBE,
            title = "Eksperimen Ajaib! Bikin Cairan Ajaib (Oobleck) Cuma 2 Bahan",
            subtitle = "YouTube • Next Education (Eksperimen Bab 8)",
            url = youtubeSearchUrl("Eksperimen Ajaib Bikin Cairan Ajaib Oobleck Cuma 2 Bahan Non-Newtonian Fluid Next Education")
        )
    )

    private fun circleBtn(
        x: Float,
        y: Float = 0.012f,
        sizeW: Float = 0.130f,
        sizeH: Float = 0.082f,
        tag: String,
        desc: String,
        target: Int
    ) = SlideHotspot(
        xFraction = x,
        yFraction = y,
        widthFraction = sizeW,
        heightFraction = sizeH,
        testTag = tag,
        contentDescription = desc,
        action = HotspotAction.NavigateToSlide(target),
        isCircle = true
    )

    private fun eightBabGridHotspots(
        prefix: String,
        targets: Map<Int, Int>
    ): List<SlideHotspot> {
        val leftX = 0.090f
        val rightX = 0.510f
        val leftW = 0.415f
        val rightW = 0.430f
        val h = 0.080f
        val ys = listOf(0.278f, 0.398f, 0.514f, 0.634f)
        return listOf(
            circleBtn(
                x = 0.735f,
                y = 0.012f,
                sizeW = 0.118f,
                sizeH = 0.072f,
                tag = "${prefix}_btn_menu",
                desc = "Kembali ke Menu Utama",
                target = PAGE_MENU
            ),
            circleBtn(
                x = 0.865f,
                y = 0.012f,
                sizeW = 0.118f,
                sizeH = 0.072f,
                tag = "${prefix}_btn_home",
                desc = "Kembali ke Halaman Awal",
                target = PAGE_COVER
            )
        ) + (1..8).map { bab ->
            val row = (bab - 1) / 2
            val isRight = (bab % 2 == 0)
            SlideHotspot(
                xFraction = if (isRight) rightX else leftX,
                yFraction = ys[row],
                widthFraction = if (isRight) rightW else leftW,
                heightFraction = h,
                testTag = "${prefix}_btn_bab_$bab",
                contentDescription = "Buka Bab $bab: ${babTitles[bab]}",
                action = HotspotAction.NavigateToSlide(targets.getValue(bab))
            )
        }
    }

    private fun threeBabListHotspots(
        prefix: String,
        bab4Target: Int,
        bab6Target: Int,
        bab7Target: Int
    ): List<SlideHotspot> = listOf(
        circleBtn(
            x = 0.735f,
            y = 0.012f,
            sizeW = 0.118f,
            sizeH = 0.072f,
            tag = "${prefix}_btn_menu",
            desc = "Kembali ke Menu Utama",
            target = PAGE_MENU
        ),
        circleBtn(
            x = 0.865f,
            y = 0.012f,
            sizeW = 0.118f,
            sizeH = 0.072f,
            tag = "${prefix}_btn_home",
            desc = "Kembali ke Halaman Awal",
            target = PAGE_COVER
        ),
        SlideHotspot(
            xFraction = 0.220f,
            yFraction = 0.340f,
            widthFraction = 0.560f,
            heightFraction = 0.092f,
            testTag = "${prefix}_btn_bab_4",
            contentDescription = "Buka Bab 4: Siklus Hidup yang Menakjubkan",
            action = HotspotAction.NavigateToSlide(bab4Target)
        ),
        SlideHotspot(
            xFraction = 0.220f,
            yFraction = 0.470f,
            widthFraction = 0.560f,
            heightFraction = 0.092f,
            testTag = "${prefix}_btn_bab_6",
            contentDescription = "Buka Bab 6: Energi, Sang Pemberi Kekuatan!",
            action = HotspotAction.NavigateToSlide(bab6Target)
        ),
        SlideHotspot(
            xFraction = 0.220f,
            yFraction = 0.598f,
            widthFraction = 0.560f,
            heightFraction = 0.092f,
            testTag = "${prefix}_btn_bab_7",
            contentDescription = "Buka Bab 7 / Bab 8 Eksperimen",
            action = HotspotAction.NavigateToSlide(bab7Target)
        )
    )

    val pages: Map<Int, SlidePage> = buildMap {
        // 1: Cover
        put(
            1,
            SlidePage(
                pageNumber = 1,
                section = SlideSection.COVER,
                title = "Yuk, Jelajah IPAS!",
                swipeNextPage = 2,
                hotspots = listOf(
                    SlideHotspot(
                        xFraction = 0.520f,
                        yFraction = 0.495f,
                        widthFraction = 0.400f,
                        heightFraction = 0.175f,
                        testTag = "cover_btn_start",
                        contentDescription = "Mulai Jelajah",
                        action = HotspotAction.NavigateToSlide(PAGE_PROFIL)
                    )
                )
            )
        )

        // 2: Profil Pengembang
        put(
            2,
            SlidePage(
                pageNumber = 2,
                section = SlideSection.PROFIL,
                title = "Profil Pengembang",
                swipePrevPage = 1,
                swipeNextPage = 3,
                hotspots = listOf(
                    circleBtn(
                        x = 0.692f,
                        y = 0.012f,
                        sizeW = 0.125f,
                        sizeH = 0.075f,
                        tag = "profil_btn_back",
                        desc = "Kembali ke Sampul",
                        target = PAGE_COVER
                    ),
                    circleBtn(
                        x = 0.838f,
                        y = 0.012f,
                        sizeW = 0.125f,
                        sizeH = 0.075f,
                        tag = "profil_btn_next",
                        desc = "Lanjut ke Menu Utama",
                        target = PAGE_MENU
                    )
                )
            )
        )

        // 3: Menu
        put(
            3,
            SlidePage(
                pageNumber = 3,
                section = SlideSection.MENU,
                title = "Menu Utama",
                hotspots = listOf(
                    circleBtn(
                        x = 0.818f,
                        y = 0.014f,
                        sizeW = 0.122f,
                        sizeH = 0.075f,
                        tag = "menu_btn_home",
                        desc = "Kembali ke Halaman Awal",
                        target = PAGE_COVER
                    ),
                    SlideHotspot(
                        xFraction = 0.180f,
                        yFraction = 0.186f,
                        widthFraction = 0.655f,
                        heightFraction = 0.118f,
                        testTag = "menu_btn_materi",
                        contentDescription = "Buka Materi",
                        action = HotspotAction.NavigateToSlide(PAGE_MATERI_LIST)
                    ),
                    SlideHotspot(
                        xFraction = 0.180f,
                        yFraction = 0.314f,
                        widthFraction = 0.655f,
                        heightFraction = 0.118f,
                        testTag = "menu_btn_evaluasi",
                        contentDescription = "Buka Evaluasi",
                        action = HotspotAction.NavigateToSlide(PAGE_EVALUASI_LIST)
                    ),
                    SlideHotspot(
                        xFraction = 0.180f,
                        yFraction = 0.452f,
                        widthFraction = 0.655f,
                        heightFraction = 0.118f,
                        testTag = "menu_btn_tata_cara",
                        contentDescription = "Buka Tata Cara Experiment",
                        action = HotspotAction.NavigateToSlide(PAGE_TATA_CARA_LIST)
                    ),
                    SlideHotspot(
                        xFraction = 0.180f,
                        yFraction = 0.588f,
                        widthFraction = 0.655f,
                        heightFraction = 0.118f,
                        testTag = "menu_btn_video_pembelajaran",
                        contentDescription = "Buka Video Pembelajaran",
                        action = HotspotAction.NavigateToSlide(PAGE_VIDEO_PEMB_LIST)
                    ),
                    SlideHotspot(
                        xFraction = 0.180f,
                        yFraction = 0.725f,
                        widthFraction = 0.655f,
                        heightFraction = 0.118f,
                        testTag = "menu_btn_video_experiment",
                        contentDescription = "Buka Video Experiment",
                        action = HotspotAction.NavigateToSlide(PAGE_VIDEO_EXP_LIST)
                    )
                )
            )
        )

        // 4: Daftar Bab Materi
        put(
            4,
            SlidePage(
                pageNumber = 4,
                section = SlideSection.MATERI_LIST,
                title = "Daftar Bab - Materi",
                hotspots = eightBabGridHotspots(
                    prefix = "materi_list",
                    targets = materiRanges.associate { (bab, range) -> bab to range.first }
                )
            )
        )

        // 5..46: Materi Bab 1..8
        materiRanges.forEach { (bab, range) ->
            val pagesInBab = range.toList()
            val total = pagesInBab.size
            pagesInBab.forEachIndexed { idx, p ->
                val isFirst = idx == 0
                val isLast = idx == total - 1
                val prevTarget = if (isFirst) PAGE_MATERI_LIST else p - 1
                val nextTarget = if (isLast) null else p + 1

                val hotspots = when {
                    p == 5 -> listOf(
                        circleBtn(0.575f, 0.015f, 0.120f, 0.075f, "slide_${p}_btn_back", "Kembali ke Daftar Bab", prevTarget),
                        circleBtn(0.715f, 0.015f, 0.120f, 0.075f, "slide_${p}_btn_list", "Daftar Bab Materi", PAGE_MATERI_LIST),
                        circleBtn(0.855f, 0.015f, 0.120f, 0.075f, "slide_${p}_btn_next", "Halaman Berikutnya", p + 1)
                    )
                    p == 11 -> listOf(
                        circleBtn(0.625f, 0.013f, 0.135f, 0.084f, "slide_${p}_btn_back", "Halaman Sebelumnya", prevTarget),
                        circleBtn(0.780f, 0.013f, 0.135f, 0.084f, "slide_${p}_btn_list", "Daftar Bab Materi", PAGE_MATERI_LIST)
                    )
                    isLast -> listOf(
                        circleBtn(0.680f, 0.012f, 0.138f, 0.086f, "slide_${p}_btn_back", "Halaman Sebelumnya", prevTarget),
                        circleBtn(0.838f, 0.012f, 0.138f, 0.086f, "slide_${p}_btn_list", "Daftar Bab Materi", PAGE_MATERI_LIST)
                    )
                    else -> listOf(
                        circleBtn(
                            0.525f,
                            0.012f,
                            0.138f,
                            0.086f,
                            "slide_${p}_btn_back",
                            if (isFirst) "Kembali ke Daftar Bab" else "Halaman Sebelumnya",
                            prevTarget
                        ),
                        circleBtn(0.680f, 0.012f, 0.138f, 0.086f, "slide_${p}_btn_list", "Daftar Bab Materi", PAGE_MATERI_LIST),
                        circleBtn(0.838f, 0.012f, 0.138f, 0.086f, "slide_${p}_btn_next", "Halaman Berikutnya", nextTarget!!)
                    )
                }

                put(
                    p,
                    SlidePage(
                        pageNumber = p,
                        section = SlideSection.MATERI,
                        title = "Bab $bab: ${babTitles[bab]}",
                        babNumber = bab,
                        pageInBab = idx + 1,
                        totalInBab = total,
                        swipePrevPage = if (isFirst) null else p - 1,
                        swipeNextPage = nextTarget,
                        hotspots = hotspots
                    )
                )
            }
        }

        // 47: Daftar Bab Evaluasi
        put(
            47,
            SlidePage(
                pageNumber = 47,
                section = SlideSection.EVALUASI_LIST,
                title = "Daftar Bab - Evaluasi",
                hotspots = eightBabGridHotspots(
                    prefix = "evaluasi_list",
                    targets = (1..8).associateWith { bab -> 47 + bab }
                )
            )
        )

        // 48..55: Evaluasi Bab 1..8
        (1..8).forEach { bab ->
            val p = 47 + bab
            val quizLink = zepQuizLinks.getValue(p)
            put(
                p,
                SlidePage(
                    pageNumber = p,
                    section = SlideSection.EVALUASI,
                    title = quizLink.title,
                    babNumber = bab,
                    externalLink = quizLink,
                    hotspots = listOf(
                        circleBtn(0.675f, 0.010f, 0.138f, 0.086f, "evaluasi_${bab}_btn_list", "Daftar Bab Evaluasi", PAGE_EVALUASI_LIST),
                        circleBtn(0.830f, 0.010f, 0.138f, 0.086f, "evaluasi_${bab}_btn_home", "Kembali ke Menu Utama", PAGE_MENU),
                        SlideHotspot(
                            xFraction = 0.035f,
                            yFraction = 0.275f,
                            widthFraction = 0.930f,
                            heightFraction = 0.435f,
                            testTag = "evaluasi_${bab}_tablet_link",
                            contentDescription = "Buka ZEP QUIZ Bab $bab",
                            action = HotspotAction.OpenExternalLink(quizLink)
                        ),
                        SlideHotspot(
                            xFraction = 0.590f,
                            yFraction = 0.720f,
                            widthFraction = 0.340f,
                            heightFraction = 0.190f,
                            testTag = "evaluasi_${bab}_qr_link",
                            contentDescription = "Buka Link QR ZEP QUIZ Bab $bab",
                            action = HotspotAction.OpenExternalLink(quizLink)
                        )
                    )
                )
            )
        }

        // 56: Daftar Bab Video Pembelajaran
        put(
            56,
            SlidePage(
                pageNumber = 56,
                section = SlideSection.VIDEO_PEMBELAJARAN_LIST,
                title = "Daftar Bab - Video Pembelajaran",
                hotspots = eightBabGridHotspots(
                    prefix = "video_pemb_list",
                    targets = mapOf(
                        1 to 57,
                        2 to 58,
                        3 to 59,
                        4 to 60,
                        5 to 62,
                        6 to 63,
                        7 to 64,
                        8 to 65
                    )
                )
            )
        )

        // 57..65: Video Pembelajaran
        val videoPembBabMap = mapOf(
            57 to 1,
            58 to 2,
            59 to 3,
            60 to 4,
            61 to 4,
            62 to 5,
            63 to 6,
            64 to 7,
            65 to 8
        )
        (57..65).forEach { p ->
            val bab = videoPembBabMap.getValue(p)
            val ytLink = youtubeLinks.getValue(p)
            val topRightSecond = if (p == 60) {
                circleBtn(0.840f, 0.010f, 0.138f, 0.086f, "video_${p}_btn_next", "Video Bab 4 Berikutnya", 61)
            } else {
                circleBtn(0.830f, 0.010f, 0.138f, 0.086f, "video_${p}_btn_home", "Kembali ke Menu Utama", PAGE_MENU)
            }

            put(
                p,
                SlidePage(
                    pageNumber = p,
                    section = SlideSection.VIDEO_PEMBELAJARAN,
                    title = "Video Bab $bab: ${babTitles[bab]}",
                    babNumber = bab,
                    pageInBab = if (p == 60) 1 else if (p == 61) 2 else null,
                    totalInBab = if (bab == 4) 2 else null,
                    swipePrevPage = if (p == 61) 60 else null,
                    swipeNextPage = if (p == 60) 61 else null,
                    externalLink = ytLink,
                    hotspots = listOf(
                        circleBtn(0.675f, 0.010f, 0.138f, 0.086f, "video_${p}_btn_list", "Daftar Bab Video Pembelajaran", PAGE_VIDEO_PEMB_LIST),
                        topRightSecond,
                        SlideHotspot(
                            xFraction = 0.085f,
                            yFraction = 0.310f,
                            widthFraction = 0.830f,
                            heightFraction = 0.380f,
                            testTag = "video_${p}_youtube_player",
                            contentDescription = "Tonton Video YouTube: ${ytLink.title}",
                            action = HotspotAction.OpenExternalLink(ytLink)
                        )
                    )
                )
            )
        }

        // 66: Daftar Bab Video Experiment
        put(
            66,
            SlidePage(
                pageNumber = 66,
                section = SlideSection.VIDEO_EXPERIMENT_LIST,
                title = "Daftar Bab - Video Experiment",
                hotspots = threeBabListHotspots(
                    prefix = "video_exp_list",
                    bab4Target = 67,
                    bab6Target = 69,
                    bab7Target = 70
                )
            )
        )

        // 67..70: Video Experiment
        val videoExpBabMap = mapOf(
            67 to 4,
            68 to 4,
            69 to 6,
            70 to 8
        )
        (67..70).forEach { p ->
            val bab = videoExpBabMap.getValue(p)
            val ytLink = youtubeLinks.getValue(p)
            val topRightSecond = if (p == 67) {
                circleBtn(0.840f, 0.010f, 0.138f, 0.086f, "video_exp_${p}_btn_next", "Video Experiment Bab 4 Berikutnya", 68)
            } else {
                circleBtn(0.830f, 0.010f, 0.138f, 0.086f, "video_exp_${p}_btn_home", "Kembali ke Menu Utama", PAGE_MENU)
            }

            put(
                p,
                SlidePage(
                    pageNumber = p,
                    section = SlideSection.VIDEO_EXPERIMENT,
                    title = "Video Eksperimen Bab $bab",
                    babNumber = bab,
                    pageInBab = if (p == 67) 1 else if (p == 68) 2 else null,
                    totalInBab = if (bab == 4) 2 else null,
                    swipePrevPage = if (p == 68) 67 else null,
                    swipeNextPage = if (p == 67) 68 else null,
                    externalLink = ytLink,
                    hotspots = listOf(
                        circleBtn(0.675f, 0.010f, 0.138f, 0.086f, "video_exp_${p}_btn_list", "Daftar Bab Video Experiment", PAGE_VIDEO_EXP_LIST),
                        topRightSecond,
                        SlideHotspot(
                            xFraction = 0.085f,
                            yFraction = 0.355f,
                            widthFraction = 0.830f,
                            heightFraction = 0.355f,
                            testTag = "video_exp_${p}_youtube_player",
                            contentDescription = "Tonton Video YouTube: ${ytLink.title}",
                            action = HotspotAction.OpenExternalLink(ytLink)
                        )
                    )
                )
            )
        }

        // 71: Daftar Bab Tata Cara Experiment
        put(
            71,
            SlidePage(
                pageNumber = 71,
                section = SlideSection.TATA_CARA_LIST,
                title = "Daftar Bab - Tata Cara Experiment",
                hotspots = threeBabListHotspots(
                    prefix = "tata_cara_list",
                    bab4Target = 72,
                    bab6Target = 74,
                    bab7Target = 75
                )
            )
        )

        // 72..75: Tata Cara Experiment
        put(
            72,
            SlidePage(
                pageNumber = 72,
                section = SlideSection.TATA_CARA,
                title = "Tata Cara Eksperimen Bab 4 (1/2)",
                babNumber = 4,
                pageInBab = 1,
                totalInBab = 2,
                swipeNextPage = 73,
                hotspots = listOf(
                    circleBtn(0.675f, 0.010f, 0.138f, 0.086f, "tata_72_btn_list", "Daftar Bab Tata Cara Experiment", PAGE_TATA_CARA_LIST),
                    circleBtn(0.845f, 0.010f, 0.138f, 0.086f, "tata_72_btn_next", "Eksperimen Berikutnya", 73)
                )
            )
        )
        put(
            73,
            SlidePage(
                pageNumber = 73,
                section = SlideSection.TATA_CARA,
                title = "Tata Cara Eksperimen Bab 4 (2/2)",
                babNumber = 4,
                pageInBab = 2,
                totalInBab = 2,
                swipePrevPage = 72,
                swipeNextPage = 74,
                hotspots = listOf(
                    circleBtn(0.525f, 0.010f, 0.138f, 0.086f, "tata_73_btn_back", "Eksperimen Sebelumnya", 72),
                    circleBtn(0.675f, 0.010f, 0.138f, 0.086f, "tata_73_btn_list", "Daftar Bab Tata Cara Experiment", PAGE_TATA_CARA_LIST),
                    circleBtn(0.835f, 0.010f, 0.138f, 0.086f, "tata_73_btn_next", "Eksperimen Bab 6", 74)
                )
            )
        )
        put(
            74,
            SlidePage(
                pageNumber = 74,
                section = SlideSection.TATA_CARA,
                title = "Tata Cara Eksperimen Bab 6",
                babNumber = 6,
                swipePrevPage = 73,
                swipeNextPage = 75,
                hotspots = listOf(
                    circleBtn(0.525f, 0.010f, 0.138f, 0.086f, "tata_74_btn_back", "Eksperimen Sebelumnya", 73),
                    circleBtn(0.675f, 0.010f, 0.138f, 0.086f, "tata_74_btn_list", "Daftar Bab Tata Cara Experiment", PAGE_TATA_CARA_LIST),
                    circleBtn(0.830f, 0.010f, 0.138f, 0.086f, "tata_74_btn_next", "Eksperimen Bab 8", 75)
                )
            )
        )
        put(
            75,
            SlidePage(
                pageNumber = 75,
                section = SlideSection.TATA_CARA,
                title = "Tata Cara Eksperimen Bab 8",
                babNumber = 8,
                swipePrevPage = 74,
                hotspots = listOf(
                    circleBtn(0.525f, 0.010f, 0.138f, 0.086f, "tata_75_btn_back", "Eksperimen Sebelumnya", 74),
                    circleBtn(0.675f, 0.010f, 0.138f, 0.086f, "tata_75_btn_list", "Daftar Bab Tata Cara Experiment", PAGE_TATA_CARA_LIST),
                    circleBtn(0.830f, 0.010f, 0.138f, 0.086f, "tata_75_btn_home", "Kembali ke Menu Utama", PAGE_MENU)
                )
            )
        )
    }

    fun getPage(pageNumber: Int): SlidePage = pages[pageNumber] ?: pages.getValue(1)

    fun assetPath(pageNumber: Int): String =
        "slides/slide_${pageNumber.toString().padStart(2, '0')}.webp"
}
