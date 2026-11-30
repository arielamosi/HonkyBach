package com.colman.lostfound.ui.edit

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.colman.lostfound.R
import com.colman.lostfound.ui.components.FormError
import com.colman.lostfound.ui.components.ItemFormContent
import com.colman.lostfound.ui.theme.LostFoundTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditItemScreen(
    title: String,
    id: String,
    phone: String,
    location: String,
    isReturned: Boolean,
    originalDisplayName: String,
    formError: FormError?,
    showDeleteDialog: Boolean,
    onTitleChange: (String) -> Unit,
    onIdChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onLocationChange: (String) -> Unit,
    onReturnedChange: (Boolean) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit,
    onDeleteRequest: () -> Unit,
    onDeleteDismiss: () -> Unit,
    onDeleteConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.edit_item_title)) },
                navigationIcon = {
                    IconButton(onClick = onCancelClick) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = stringResource(R.string.action_back),
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        ItemFormContent(
            title = title,
            id = id,
            phone = phone,
            location = location,
            isReturned = isReturned,
            formError = formError,
            onTitleChange = onTitleChange,
            onIdChange = onIdChange,
            onPhoneChange = onPhoneChange,
            onLocationChange = onLocationChange,
            onReturnedChange = onReturnedChange,
            onSaveClick = onSaveClick,
            onCancelClick = onCancelClick,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
                .imePadding(),
            onDeleteClick = onDeleteRequest,
        )
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = onDeleteDismiss,
            title = { Text(stringResource(R.string.delete_dialog_title)) },
            text = {
                Text(stringResource(R.string.delete_dialog_message, originalDisplayName))
            },
            confirmButton = {
                TextButton(onClick = onDeleteConfirm) {
                    Text(
                        text = stringResource(R.string.action_delete),
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = onDeleteDismiss) {
                    Text(stringResource(R.string.action_cancel))
                }
            },
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EditItemScreenPreview() {
    LostFoundTheme {
        EditItemScreen(
            title = "Blue Insulated Water Bottle",
            id = "LF-101",
            phone = "052-418-2910",
            location = "Library, 2nd Floor",
            isReturned = false,
            originalDisplayName = "Blue Insulated Water Bottle",
            formError = null,
            showDeleteDialog = false,
            onTitleChange = {},
            onIdChange = {},
            onPhoneChange = {},
            onLocationChange = {},
            onReturnedChange = {},
            onSaveClick = {},
            onCancelClick = {},
            onDeleteRequest = {},
            onDeleteDismiss = {},
            onDeleteConfirm = {},
        )
    }
}
