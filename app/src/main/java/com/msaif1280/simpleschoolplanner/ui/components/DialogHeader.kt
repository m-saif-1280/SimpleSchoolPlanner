package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Header for popups/dialogs.
 *
 * @param title Title of the popup
 * @param iconImageVector The icon, passed to Icon's imageVector (e.g. Icons.Default.Delete)
 * @param modifier The modifier(s) to be applied to the header
 * @param desc Description for the icon (Icon's `contentDescription`)
 * @param iconTint The color of the icon. Default is the primary accent color
 */
@Composable
fun DialogHeader(
    title: String,
    iconImageVector: ImageVector,
    modifier: Modifier = Modifier,
    desc: String? = null,
    iconTint: Color = MaterialTheme.colorScheme.primary
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = iconImageVector,
            contentDescription = desc,
            tint = iconTint,
            modifier = Modifier.size(32.dp)
        )

        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}