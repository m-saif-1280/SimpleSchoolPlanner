package com.msaif1280.simpleschoolplanner.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.msaif1280.simpleschoolplanner.ui.theme.SimpleSchoolPlannerTheme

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
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
    }
}

@PreviewLightDark
@Composable
fun PreviewDialogHeader() {
    SimpleSchoolPlannerTheme {
        Surface(shape = MaterialTheme.shapes.medium) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                DialogHeader(
                    title = "I am a test popup",
                    iconImageVector = Icons.Default.Settings
                )

                Text(
                    """
                Lorem ipsum dolor sit amet
                Sapiente eveniet omnis aspernatur. Eos exercitationem hic animi sunt repellat molestiae saepe officia. Laboriosam ipsa atque qui eveniet.

                Odit cumque numquam libero et sequi et ducimus ut. Eum eum iste officiis dolore expedita iste. Nostrum sunt sit aliquid. Sunt aut sunt iure ullam consequuntur. At ut ut eligendi. Error iusto rerum ad quia laudantium autem.
                """.trimIndent(),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}