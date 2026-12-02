package com.example.model

enum class SlideSection {
    COVER,
    PROFIL,
    MENU,
    MATERI_LIST,
    MATERI,
    EVALUASI_LIST,
    EVALUASI,
    VIDEO_PEMBELAJARAN_LIST,
    VIDEO_PEMBELAJARAN,
    VIDEO_EXPERIMENT_LIST,
    VIDEO_EXPERIMENT,
    TATA_CARA_LIST,
    TATA_CARA
}

enum class LinkType {
    YOUTUBE,
    ZEP_QUIZ
}

data class ExternalResourceLink(
    val type: LinkType,
    val title: String,
    val subtitle: String,
    val url: String
)

sealed interface HotspotAction {
    data class NavigateToSlide(val targetPage: Int) : HotspotAction
    data class OpenExternalLink(val link: ExternalResourceLink) : HotspotAction
}

data class SlideHotspot(
    val xFraction: Float,
    val yFraction: Float,
    val widthFraction: Float,
    val heightFraction: Float,
    val testTag: String,
    val contentDescription: String,
    val action: HotspotAction,
    val isCircle: Boolean = false
)

data class SlidePage(
    val pageNumber: Int,
    val section: SlideSection,
    val title: String,
    val babNumber: Int? = null,
    val pageInBab: Int? = null,
    val totalInBab: Int? = null,
    val swipePrevPage: Int? = null,
    val swipeNextPage: Int? = null,
    val hotspots: List<SlideHotspot>,
    val externalLink: ExternalResourceLink? = null
)
