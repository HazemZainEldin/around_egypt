package com.example.aroundegypt.classes

import com.google.gson.JsonElement

data class Site(
    val id: String = "",
    val title: String = "",
    val cover_photo: String? = "",
    val description: String? = "",
    val views_no: Int = 0,
    val likes_no: Int = 0,
    val recommended: Int = 0,
    val has_video: Int = 0,

    // Make all inconsistent fields JsonElement to avoid crashes
    val tags: JsonElement? = null,
    val city: City? = null,
    val tour_html: String = "",
    val famous_figure: String = "",
    val period: JsonElement? = null,
    val era: JsonElement? = null,
    val founded: String = "",
    val detailed_description: String? = "",
    val address: String = "",
    val gmap_location: JsonElement? = null,
    val opening_hours: JsonElement? = null,
    val translated_opening_hours: JsonElement? = null,
    val starting_price: Int = 0,
    val ticket_prices: JsonElement? = null,
    val experience_tips: JsonElement? = null,
    val is_liked: JsonElement? = null,
    val reviews: JsonElement? = null,

    val rating: Int = 0,
    val reviews_no: Int = 0,
    val audio_url: String = "",
    val has_audio: Boolean = false
)

fun Site.cityName(): String = city?.name ?: ""

data class City(
    val id: Int,
    val name: String,
    val disable: Any?,
    val top_pick: Int
)
