package com.mysnapgoals.app.ui.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.stringResource
import com.mysnapgoals.app.R
import com.mysnapgoals.app.ui.components.Button3D
import com.mysnapgoals.app.ui.home.state.TaskFilterType
import com.mysnapgoals.app.ui.home.state.TaskSort
import com.mysnapgoals.app.ui.theme.SnapGoalsTheme
import kotlinx.coroutines.launch
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.selection.selectable
import androidx.compose.ui.semantics.Role

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterSheet(
    initialFilterType: TaskFilterType,
    initialSort: TaskSort,
    initialDoneOnly: Boolean,
    onApply: (TaskFilterType, TaskSort, Boolean) -> Unit,
    onClear: () -> Unit,
    onDismiss: () -> Unit
) {
    var filterType by remember(initialFilterType) { mutableStateOf(initialFilterType) }
    var sort by remember(initialSort) { mutableStateOf(initialSort) }
    var doneOnly by remember(initialDoneOnly) { mutableStateOf(initialDoneOnly) }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val scope = rememberCoroutineScope()

    fun closeSheet() {
        scope.launch {
            sheetState.hide()
            onDismiss()
        }
    }

    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = { closeSheet() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text(stringResource(R.string.filter_title), style = MaterialTheme.typography.titleLarge)

            Spacer(Modifier.height(12.dp))
            Text(stringResource(R.string.filter_type_title), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))

            RadioRow(stringResource(R.string.filter_type_all), filterType == TaskFilterType.ALL) { filterType = TaskFilterType.ALL }
            RadioRow(stringResource(R.string.filter_type_todos), filterType == TaskFilterType.TODO) { filterType = TaskFilterType.TODO }
            RadioRow(stringResource(R.string.filter_type_goals), filterType == TaskFilterType.GOAL) { filterType = TaskFilterType.GOAL }

            Spacer(Modifier.height(12.dp))
            HorizontalDivider()
            Spacer(Modifier.height(12.dp))

            Text(stringResource(R.string.filter_sort_title), style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))

            RadioRow(stringResource(R.string.filter_sort_recent), sort == TaskSort.RECENT) { sort = TaskSort.RECENT }
            RadioRow(stringResource(R.string.filter_sort_alpha), sort == TaskSort.ALPHA) { sort = TaskSort.ALPHA }

            Spacer(Modifier.height(12.dp))
            HorizontalDivider()
            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { doneOnly = !doneOnly },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(stringResource(R.string.filter_done_only))
                Switch(checked = doneOnly, onCheckedChange = { doneOnly = it })
            }

            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button3D(
                    onClick = {
                        onClear()
                        closeSheet()
                    },
                    modifier = Modifier.weight(1f),
                    height = 44.dp,
                    depth = 4.dp
                ) { Text(stringResource(R.string.filter_clear)) }

                Button3D(
                    onClick = {
                        onApply(filterType, sort, doneOnly)
                        closeSheet()
                    },
                    modifier = Modifier.weight(1f),
                    height = 44.dp,
                    depth = 4.dp
                ) { Text(stringResource(R.string.filter_apply)) }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun RadioRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label)
        RadioButton(selected = selected, onClick = null)
    }
}

@Composable
@Preview(showBackground = true)
fun FilterSheetPreview() {
    SnapGoalsTheme {
        FilterSheet(
            initialFilterType = TaskFilterType.TODO,
            initialSort = TaskSort.RECENT,
            initialDoneOnly = false,
            onApply = {_,_,_ ->},
            onClear = {}
        ) { }
    }
}
