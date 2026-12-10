package com.colman.lostfound.ui.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.colman.lostfound.R
import com.colman.lostfound.model.LostFoundItem
import com.colman.lostfound.model.SampleItems
import com.colman.lostfound.ui.components.ItemPicture
import com.colman.lostfound.ui.preview.ThemePreviews
import com.colman.lostfound.ui.theme.ContentMaxWidth
import com.colman.lostfound.ui.theme.FabBottomClearance
import com.colman.lostfound.ui.theme.LostFoundTheme
import com.colman.lostfound.ui.theme.spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemsListScreen(
    items: List<LostFoundItem>,
    onItemClick: (String) -> Unit,
    onToggleReturned: (String) -> Unit,
    onAddClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = MaterialTheme.spacing

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.items_list_title)) },
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = stringResource(R.string.action_add_item),
                )
            }
        },
    ) { innerPadding ->
        if (items.isEmpty()) {
            EmptyItemsState(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(spacing.xl),
            )
        } else {
            val layoutDirection = LocalLayoutDirection.current
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = innerPadding.calculateStartPadding(layoutDirection) + spacing.l,
                    end = innerPadding.calculateEndPadding(layoutDirection) + spacing.l,
                    top = innerPadding.calculateTopPadding() + spacing.s,
                    bottom = innerPadding.calculateBottomPadding() + FabBottomClearance,
                ),
                verticalArrangement = Arrangement.spacedBy(spacing.m),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                items(
                    items = items,
                    key = { item -> item.id },
                ) { item ->
                    LostFoundItemRow(
                        item = item,
                        onRowClick = { onItemClick(item.id) },
                        onToggleReturned = { onToggleReturned(item.id) },
                        modifier = Modifier
                            .widthIn(max = ContentMaxWidth)
                            .fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Composable
private fun LostFoundItemRow(
    item: LostFoundItem,
    onRowClick: () -> Unit,
    onToggleReturned: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = MaterialTheme.spacing
    val checkboxLabel = stringResource(R.string.cd_returned_checkbox, item.title)

    ElevatedCard(
        onClick = onRowClick,
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = spacing.m, vertical = spacing.m),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ItemPicture(
                size = 56.dp,
                contentDescription = null,
            )

            Spacer(modifier = Modifier.width(spacing.m))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(spacing.xs),
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (item.isReturned) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(R.string.label_id_prefix, item.id),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Checkbox(
                checked = item.isReturned,
                onCheckedChange = { onToggleReturned() },
                modifier = Modifier.semantics {
                    contentDescription = checkboxLabel
                },
            )
        }
    }
}

@Composable
private fun EmptyItemsState(modifier: Modifier = Modifier) {
    val spacing = MaterialTheme.spacing

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.widthIn(max = ContentMaxWidth),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(spacing.s),
        ) {
            ItemPicture(
                size = 96.dp,
                contentDescription = null,
            )
            Text(
                text = stringResource(R.string.empty_list_title),
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center,
            )
            Text(
                text = stringResource(R.string.empty_list_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@ThemePreviews
@Composable
private fun ItemsListScreenPreview() {
    LostFoundTheme {
        ItemsListScreen(
            items = SampleItems.defaults(),
            onItemClick = {},
            onToggleReturned = {},
            onAddClick = {},
        )
    }
}

@ThemePreviews
@Composable
private fun ItemsListScreenEmptyPreview() {
    LostFoundTheme {
        ItemsListScreen(
            items = emptyList(),
            onItemClick = {},
            onToggleReturned = {},
            onAddClick = {},
        )
    }
}
