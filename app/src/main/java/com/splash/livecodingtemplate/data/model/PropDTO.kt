package com.splash.livecodingtemplate.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class PropDTO(
    val id: String,
    val league: String,
    @Json(name = "type_display")
    val typeDisplay: String,
    val line: Float,
    val entity: EntityDTO,
    val team: TeamInfoDTO,
)

@JsonClass(generateAdapter = true)
data class EntityDTO(
    val id: String,
    @Json(name = "player_details")
    val playerDetails: PlayerDTO,
)

@JsonClass(generateAdapter = true)
data class PlayerDTO(
    @Json(name = "abbreviated_name")
    val abbreviatedName: String,
    @Json(name = "first_name")
    val firstName: String,
    @Json(name = "last_name")
    val lastName: String,
    val position: String,
    @Json(name = "jersey_number")
    val jerseyNumber: String?,
)

@JsonClass(generateAdapter = true)
data class TeamInfoDTO(
    val id: String,
    val name: String,
    @Json(name = "primary_color")
    val primaryColor: String,
)
