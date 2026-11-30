package com.colman.lostfound.ui.add

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
fun NewItemScreen(
    title: String,
    id: String,
    phone: String,
    location: String,
    isReturned: Boolean,
    formError: FormError?,
    onTitleChange: (String) -> Unit,
    onIdChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onLocationChange: (String) -> Unit,
    onReturnedChange: (Boolean) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.new_item_title)) },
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
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun NewItemScreenPreview() {
    LostFoundTheme {
        NewItemScreen(
            title = "Red Umbrella",
            id = "LF-201",
            phone = "052-555-0199",
            location = "Building C Entrance",
            isReturned = false,
            formError = null,
            onTitleChange = {},
            onIdChange = {},
            onPhoneChange = {},
            onLocationChange = {},
            onReturnedChange = {},
            onSaveClick = {},
            onCancelClick = {},
        )
    }
}
