package com.example.firstmobilelab

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalDensity

@Composable
fun BusinessCardApp() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.safeDrawing.asPaddingValues())
        ) {
            BusinessCardResponsive()
        }
    }
}

@Composable
private fun BusinessCardResponsive() {
    val cfg = LocalConfiguration.current
    val isLandscape = cfg.orientation == Configuration.ORIENTATION_LANDSCAPE
    if (isLandscape) {
        BusinessCardLandscape()
    } else {
        BusinessCardPortrait()
    }
}

@Composable
private fun BusinessCardPortrait() {
    val padH = dimensionResource(R.dimen.screen_padding_h)
    val padV = dimensionResource(R.dimen.screen_padding_v)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = padH, vertical = padV),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AvatarBlock()
            Spacer(Modifier.height(dimensionResource(R.dimen.gap_after_avatar)))
            Text(
                text = stringResource(R.string.full_name),
                fontSize = spFromDimen(R.dimen.text_name_size),
                fontWeight = FontWeight.Medium,
                color = colorResource(R.color.primary_text)
            )
            Spacer(Modifier.height(dimensionResource(R.dimen.gap_after_name)))
            Text(
                text = stringResource(R.string.role_title),
                fontSize = spFromDimen(R.dimen.text_role_size),
                fontWeight = FontWeight.SemiBold,
                color = colorResource(R.color.accent_text)
            )
            Spacer(Modifier.height(dimensionResource(R.dimen.gap_after_role)))
            Text(
                text = stringResource(R.string.group_or_course),
                fontSize = spFromDimen(R.dimen.text_group_size),
                fontWeight = FontWeight.Normal,
                color = colorResource(R.color.secondary_text)
            )
        }
        ContactBlock(
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
private fun BusinessCardLandscape() {
    val padH = dimensionResource(R.dimen.screen_padding_h)
    val padV = dimensionResource(R.dimen.screen_padding_v)
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = padH, vertical = padV),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.landscape_gap))
    ) {
        Column(
            modifier = Modifier.widthIn(min = dimensionResource(R.dimen.landscape_left_min_width)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AvatarBlock()
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = dimensionResource(R.dimen.landscape_text_start_pad)),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.full_name),
                fontSize = spFromDimen(R.dimen.text_name_size),
                fontWeight = FontWeight.Medium,
                color = colorResource(R.color.primary_text)
            )
            Spacer(Modifier.height(dimensionResource(R.dimen.gap_after_name)))
            Text(
                text = stringResource(R.string.role_title),
                fontSize = spFromDimen(R.dimen.text_role_size),
                fontWeight = FontWeight.SemiBold,
                color = colorResource(R.color.accent_text)
            )
            Spacer(Modifier.height(dimensionResource(R.dimen.gap_after_role)))
            Text(
                text = stringResource(R.string.group_or_course),
                fontSize = spFromDimen(R.dimen.text_group_size),
                fontWeight = FontWeight.Normal,
                color = colorResource(R.color.secondary_text)
            )
            Spacer(Modifier.height(dimensionResource(R.dimen.landscape_contacts_top_gap)))
            ContactBlock(modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun AvatarBlock() {
    val avatarSize = dimensionResource(R.dimen.avatar_size)
    val corner = dimensionResource(R.dimen.avatar_corner)
    val innerPad = dimensionResource(R.dimen.avatar_inner_padding)
    Box(
        modifier = Modifier
            .size(avatarSize)
            .clip(RoundedCornerShape(corner))
            .background(colorResource(R.color.avatar_bg)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.android_logo),
            contentDescription = stringResource(R.string.avatar_content_description),
            modifier = Modifier
                .padding(innerPad)
                .fillMaxSize()
        )
    }
}

@Composable
private fun ContactBlock(modifier: Modifier = Modifier) {
    val blockMinWidth = dimensionResource(R.dimen.contact_block_min_width)
    val rowGap = dimensionResource(R.dimen.contact_row_gap)
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(rowGap)
    ) {
        Divider(
            modifier = Modifier
                .widthIn(min = blockMinWidth)
                .padding(bottom = 4.dp),
            color = colorResource(R.color.divider)
        )
        ContactRow(
            iconRes = android.R.drawable.ic_menu_call,
            text = stringResource(R.string.phone_value)
        )
        ContactRow(
            iconRes = android.R.drawable.ic_menu_share,
            text = stringResource(R.string.telegram_value)
        )
        ContactRow(
            iconRes = android.R.drawable.ic_dialog_email,
            text = stringResource(R.string.email_value)
        )
    }
}

@Composable
private fun ContactRow(
    iconRes: Int,
    text: String
) {
    val minWidth = dimensionResource(R.dimen.contact_block_min_width)
    val iconSize = dimensionResource(R.dimen.contact_icon_size)
    val gap = dimensionResource(R.dimen.contact_icon_text_gap)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.widthIn(min = minWidth),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(iconSize)
            )
            Spacer(Modifier.width(gap))
            Text(
                text = text,
                fontSize = spFromDimen(R.dimen.text_contact_size),
                color = colorResource(R.color.primary_text)
            )
        }
    }
}

@Composable
private fun spFromDimen(dimenRes: Int): TextUnit {
    val res = LocalContext.current.resources
    val px = res.getDimension(dimenRes)
    return with(LocalDensity.current) { px.toSp() }
}