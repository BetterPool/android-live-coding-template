package com.splash.livecodingtemplate.ui.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.core.graphics.toColorInt
import com.splash.livecodingtemplate.Config
import com.splash.livecodingtemplate.data.model.PlayerDTO
import com.splash.livecodingtemplate.data.model.PropDTO
import com.splash.livecodingtemplate.data.model.TeamInfoDTO

@Immutable
sealed interface PropsUiModel {
    data object Loading : PropsUiModel
    data object Error : PropsUiModel
    data class Content(
        val props: List<PropUiModel>
    ) : PropsUiModel
}

@Immutable
data class PropUiModel(
    val id: String,
    val typeDisplay: String,
    val line: Float,
    val player: PlayerUiModel,
    val team: TeamUiModel,
)

@Immutable
data class PlayerUiModel(
    val name: String,
    val firstName: String,
    val lastName: String,
    val avatarUrl: String,
    val position: String,
    val jerseyNumber: String?,
)

@Immutable
data class TeamUiModel(
    val name: String,
    val color: Color?,
    val logoUrl: String,
)

fun PropDTO.toUiModel() = PropUiModel(
    id = id,
    typeDisplay = typeDisplay,
    line = line,
    player = entity.playerDetails.toUiModel(league, entity.id),
    team = team.toUiModel(league)
)

fun PlayerDTO.toUiModel(leagueAlias: String, playerId: String) = PlayerUiModel(
    name = abbreviatedName,
    firstName = firstName,
    lastName = lastName,
    avatarUrl = getPlayerAvatarUrl(leagueAlias, playerId),
    position = position,
    jerseyNumber = jerseyNumber,
)

fun TeamInfoDTO.toUiModel(leagueAlias: String) = TeamUiModel(
    name = name,
    color = Color.parse(primaryColor),
    logoUrl = getTeamLogoUrl(leagueAlias, id),
)

fun getPlayerAvatarUrl(leagueAlias: String, playerId: String) = "${Config.ASSETS_URL}$leagueAlias/$playerId.png"

fun getTeamLogoUrl(leagueAlias: String, teamId: String) = "${Config.ASSETS_URL}$leagueAlias/$teamId.png"

fun Color.Companion.parse(colorString: String): Color = try {
    Color(color = colorString.toColorInt())
} catch (_: Exception) {
    Unspecified
}
