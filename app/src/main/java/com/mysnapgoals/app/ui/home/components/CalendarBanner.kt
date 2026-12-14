package com.mysnapgoals.app.ui.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import com.mysnapgoals.app.R
import com.mysnapgoals.app.ui.components.Button3D
import com.mysnapgoals.app.ui.components.Panel3D
import com.mysnapgoals.app.ui.theme.SnapGoalsTheme

@Composable
fun CalendarBanner(
    timeText: String,
    dayOfWeekText: String,
    dateText: String,
    modifier: Modifier = Modifier,
    onPomodoroClick: () -> Unit = {}
) {
    Panel3D(
        modifier = modifier
            .fillMaxWidth(),
        depth = 6.dp,
        elevation = 10.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                // Localized short time can carry a day-period suffix ("4:17 p. m.", "4:17 PM").
                // Show it smaller next to the digits so the clock never gets clipped.
                val (clock, dayPeriod) = splitDayPeriod(timeText)
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = clock,
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        softWrap = false
                    )
                    if (dayPeriod != null) {
                        Text(
                            text = dayPeriod,
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                            softWrap = false,
                            modifier = Modifier.padding(start = 4.dp, bottom = 6.dp)
                        )
                    }
                }
            }

            // No weight here: the button takes the width its label needs (intrinsic width, since
            // Button3D fills its parent), so it never gets truncated with large system text.
            Box(
                modifier = Modifier
                    .width(IntrinsicSize.Max)
                    .padding(horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Button3D(
                    text = stringResource(R.string.calendar_pomodoro),
                    onClick = onPomodoroClick,
                    height = 38.dp,
                    depth = 3.dp
                )
            }

            Box(
                modifier = Modifier.weight(1f),
                contentAlignment = Alignment.CenterEnd
            ) {
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = dateText,
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.End,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = dayOfWeekText,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewCalendarBanner() {
    SnapGoalsTheme {
        CalendarBanner(
            timeText= "09:42",
            dayOfWeekText= "Lunes",
            dateText= "2025/12/31"
        )
    }
}

private fun splitDayPeriod(time: String): Pair<String, String?> {
    val match = Regex("""^(\S+)[\s\u00A0\u202F]+(.+)$""").find(time.trim()) ?: return time to null
    return match.groupValues[1] to match.groupValues[2]
}
