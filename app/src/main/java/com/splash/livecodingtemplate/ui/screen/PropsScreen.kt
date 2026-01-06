package com.splash.livecodingtemplate.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.splash.livecodingtemplate.R
import com.splash.livecodingtemplate.base.theme.LiveCodingTemplateTheme
import com.splash.livecodingtemplate.ui.model.PlayerUiModel
import com.splash.livecodingtemplate.ui.model.PropUiModel
import com.splash.livecodingtemplate.ui.model.PropsUiModel
import com.splash.livecodingtemplate.ui.model.TeamUiModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PropsScreen(viewModel: PropsViewModel) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.title)
                    )
                }
            )
        },
        contentWindowInsets = WindowInsets(0)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            when (state) {
                is PropsUiModel.Loading -> {
                    CircularProgressIndicator()
                }
                is PropsUiModel.Error -> {
                    Text(
                        text = stringResource(R.string.error)
                    )
                }
                is PropsUiModel.Content -> {
                    PropsContent(
                        state = state as PropsUiModel.Content
                    )
                }
            }
        }
    }
}

@Composable
private fun PropsContent(
    state: PropsUiModel.Content
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        state.props.forEach { prop ->
            PropItem(
                prop = prop
            )

            Spacer(
                modifier = Modifier
                    .height(8.dp)
            )
        }
    }
}

@Composable
private fun PropItem(
    prop: PropUiModel
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Header(
            prop = prop
        )

        PlayerInfo(
            player = prop.player
        )

        Actions()

        Spacer(
            modifier = Modifier
                .height(8.dp)
        )
    }
}

@Composable
private fun Header(
    prop: PropUiModel
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1.5f)
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.background,
                    ),
                )
            )
    ) {
        val teamLogoSize = (maxHeight.value * 1.3).dp

        AsyncImage(
            model = prop.team.logoUrl,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            alpha = 0.1f,
            modifier = Modifier
                .requiredSize(teamLogoSize)
                .align(Alignment.CenterStart)
                .offset(x = -(teamLogoSize - maxHeight)),
        )

        AsyncImage(
            model = prop.player.avatarUrl,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            alignment = Alignment.BottomCenter,
            modifier = Modifier
                .fillMaxHeight()
                .aspectRatio(1f),
        )

        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp),
        ) {
            Text(
                text = prop.line.toString(),
                style = MaterialTheme.typography.displayMedium,
            )

            Text(
                text = prop.typeDisplay.uppercase(),
                style = MaterialTheme.typography.bodySmall,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.End,
                modifier = Modifier
                    .width(64.dp)
            )
        }
    }
}

@Composable
private fun PlayerInfo(
    player: PlayerUiModel
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = player.name,
            style = MaterialTheme.typography.headlineMedium,
        )

        Text(
            text = " • ${player.position}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun Actions() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                horizontal = 8.dp
            )
    ) {
        Button(
            icon = R.drawable.ic_arrow_up,
            title = R.string.more,
            modifier = Modifier
                .weight(1f)
        )

        Button(
            icon = R.drawable.ic_arrow_down,
            title = R.string.less,
            modifier = Modifier
                .weight(1f)
        )
    }
}


@Composable
private fun Button(
    title: Int,
    icon: Int,
    modifier: Modifier,
) {
    Button(
        onClick = {},
        shape = RoundedCornerShape(4.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
        ),
        modifier = modifier,
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            modifier = Modifier
                .size(16.dp)
        )

        Spacer(
            modifier = Modifier
                .width(8.dp)
        )

        Text(
            text = stringResource(title),
            style = MaterialTheme.typography.headlineMedium,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LiveCodingTemplateTheme {
        PropsContent(
            state = PropsUiModel.Content(
                props = List(4) {
                    PropUiModel(
                        id = "1",
                        typeDisplay = "REC YDS",
                        line = 155.5f,
                        player = PlayerUiModel(
                            name = "T. McLaurin",
                            firstName = "Terry",
                            lastName = "McLaurin",
                            avatarUrl = "",
                            position = "WR",
                            jerseyNumber = "17"
                        ),
                        team = TeamUiModel(
                            name = "Washington",
                            color = Color(0xFF481010),
                            logoUrl = ""
                        )
                    )
                }
            )
        )
    }
}
