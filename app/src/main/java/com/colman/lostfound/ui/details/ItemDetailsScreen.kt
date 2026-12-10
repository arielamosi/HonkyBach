package com.colman.lostfound.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.colman.lostfound.R
import com.colman.lostfound.model.LostFoundItem
import com.colman.lostfound.model.SampleItems
import com.colman.lostfound.ui.components.ItemPicture
import com.colman.lostfound.ui.preview.ThemePreviews
import com.colman.lostfound.ui.theme.ContentMaxWidth
import com.colman.lostfound.ui.theme.LostFoundTheme
import com.colman.lostfound.ui.theme.spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemDetailsScreen(
    item: LostFoundItem?,
    onBackClick: () -> Unit,
    onEditClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spacing = MaterialTheme.spacing

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.item_details_title)) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = stringResource(R.string.action_back),
                        )
                    }
                },
                actions = {
                    if (item != null) {
                        IconButton(onClick = onEditClick) {
                            Icon(
                                painter = painterResource(R.drawable.ic_edit),
                                contentDescription = stringResource(R.string.action_edit),
                            )
                        }
                    }
                },
            )
        },
    ) { innerPadding ->
        if (item == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(spacing.xl),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = stringResource(R.string.item_not_found_message),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.widthIn(max = ContentMaxWidth),
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState()),
                contentAlignment = Alignment.TopCenter,
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = ContentMaxWidth)
                        .fillMaxWidth()
                        .padding(spacing.l),
                    verticalArrangement = Arrangement.spacedBy(spacing.l),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    ItemPicture(size = 136.dp)

                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center,
                    )

                    StatusBadge(isReturned = item.isReturned)

                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(spacing.l),
                            verticalArrangement = Arrangement.spacedBy(spacing.m),
                        ) {
                            DetailField(
                                label = stringResource(R.string.field_id),
                                value = item.id,
                            )
                            HorizontalDivider()
                            DetailField(
                                label = stringResource(R.string.field_phone),
                                value = item.phone.ifBlank { stringResource(R.string.label_not_provided) },
                            )
                            HorizontalDivider()
                            DetailField(
                                label = stringResource(R.string.field_location),
                                value = item.location.ifBlank { stringResource(R.string.label_not_provided) },
                            )
                        }
                    }

                    Button(
                        onClick = onEditClick,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_edit),
                            contentDescription = null,
                        )
                        Spacer(modifier = Modifier.width(spacing.s))
                        Text(stringResource(R.string.action_edit))
                    }
                }
            }
        }
    }
}

@Composable
private fun StatusBadge(isReturned: Boolean) {
    val spacing = MaterialTheme.spacing
    val containerColor = if (isReturned) {
        MaterialTheme.colorScheme.secondaryContainer
    } else {
        MaterialTheme.colorScheme.primaryContainer
    }
    val contentColor = if (isReturned) {
        MaterialTheme.colorScheme.onSecondaryContainer
    } else {
        MaterialTheme.colorScheme.onPrimaryContainer
    }
    val labelResId = if (isReturned) R.string.status_returned else R.string.status_open

    Surface(
        color = containerColor,
        contentColor = contentColor,
        shape = MaterialTheme.shapes.small,
    ) {
        Text(
            text = stringResource(labelResId),
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = spacing.m, vertical = spacing.xs),
        )
    }
}

@Composable
private fun DetailField(
    label: String,
    value: String,
) {
    Column(verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xs)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}

@ThemePreviews
@Composable
private fun ItemDetailsScreenPreview() {
    LostFoundTheme {
        ItemDetailsScreen(
            item = SampleItems.defaults().first(),
            onBackClick = {},
            onEditClick = {},
        )
    }
}
