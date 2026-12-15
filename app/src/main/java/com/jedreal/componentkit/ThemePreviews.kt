
package com.jedreal.componentkit.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jedreal.componentkit.ui.components.*
import com.jedreal.componentkit.ui.theme.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(
    name = "Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton("Filled", onClick = {})
                KitButton(
                    "Tonal",
                    onClick = {},
                    style = KitButtonStyle.Tonal
                )
                KitButton(
                    "Outlined",
                    onClick = {},
                    style = KitButtonStyle.Outlined
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp)) {
                KitTextField(
                    value = "Juan",
                    onValueChange = {},
                    label = "Your name"
                )

                KitTextField(
                    value = "Invalid input",
                    onValueChange = {},
                    label = "Your name",
                    errorMessage = "Please enter a valid name"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(Status.Pending)
                StatusChip(Status.Active)
                StatusChip(Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(Modifier.padding(16.dp)) {
                KitCard(
                    title = "Collapsed Card",
                    subtitle = "Tap to see details",
                    expanded = false,
                    onExpandedChange = {}
                ) {
                    androidx.compose.material3.Text("Card details")
                }

                KitCard(
                    title = "Expanded Card",
                    subtitle = "Card with details",
                    expanded = true,
                    onExpandedChange = {}
                ) {
                    androidx.compose.material3.Text("This is the expanded card content.")
                }
            }
        }
    }
}


@ThemePreviews
@Composable
private fun KitSegmentedTogglePreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitSegmentedToggle(
                options = listOf("Day", "Week", "Month"),
                selectedIndex = 1,
                onSelect = {},
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}
