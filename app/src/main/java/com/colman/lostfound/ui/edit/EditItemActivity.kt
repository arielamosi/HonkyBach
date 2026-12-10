package com.colman.lostfound.ui.edit

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.colman.lostfound.lostFoundRepository
import com.colman.lostfound.model.LostFoundItem
import com.colman.lostfound.model.RepositoryResult
import com.colman.lostfound.ui.components.FormError
import com.colman.lostfound.ui.components.toFormError
import com.colman.lostfound.ui.theme.LostFoundTheme

class EditItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val originalItemId = intent.getStringExtra(EXTRA_ITEM_ID)
        val repository = lostFoundRepository
        val initialItem = originalItemId?.let { repository.findById(it) }
        if (originalItemId == null || initialItem == null) {
            finish()
            return
        }

        val originalDisplayName = initialItem.title.ifBlank { originalItemId }

        setContent {
            LostFoundTheme {
                var title by rememberSaveable { mutableStateOf(initialItem.title) }
                var id by rememberSaveable { mutableStateOf(initialItem.id) }
                var phone by rememberSaveable { mutableStateOf(initialItem.phone) }
                var location by rememberSaveable { mutableStateOf(initialItem.location) }
                var isReturned by rememberSaveable { mutableStateOf(initialItem.isReturned) }
                var formError by rememberSaveable { mutableStateOf<FormError?>(null) }
                var showDeleteDialog by rememberSaveable { mutableStateOf(false) }

                EditItemScreen(
                    title = title,
                    id = id,
                    phone = phone,
                    location = location,
                    isReturned = isReturned,
                    originalDisplayName = originalDisplayName,
                    formError = formError,
                    showDeleteDialog = showDeleteDialog,
                    onTitleChange = {
                        title = it
                        if (formError == FormError.BlankTitle) formError = null
                    },
                    onIdChange = {
                        id = it
                        if (formError == FormError.BlankId || formError == FormError.DuplicateId) {
                            formError = null
                        }
                    },
                    onPhoneChange = { phone = it },
                    onLocationChange = { location = it },
                    onReturnedChange = { isReturned = it },
                    onSaveClick = {
                        val updatedItem = LostFoundItem(
                            id = id,
                            title = title,
                            phone = phone,
                            location = location,
                            isReturned = isReturned,
                        )
                        val result = repository.update(
                            originalId = originalItemId,
                            updatedItem = updatedItem,
                        )
                        if (result == RepositoryResult.Success) {
                            val resultIntent = Intent().putExtra(
                                EXTRA_UPDATED_ITEM_ID,
                                updatedItem.normalized().id,
                            )
                            setResult(RESULT_OK, resultIntent)
                            finish()
                        } else {
                            formError = result.toFormError()
                        }
                    },
                    onCancelClick = { finish() },
                    onDeleteRequest = { showDeleteDialog = true },
                    onDeleteDismiss = { showDeleteDialog = false },
                    onDeleteConfirm = {
                        showDeleteDialog = false
                        val result = repository.delete(originalItemId)
                        if (result == RepositoryResult.Success) {
                            val resultIntent = Intent().putExtra(EXTRA_DELETED, true)
                            setResult(RESULT_OK, resultIntent)
                            finish()
                        } else {
                            formError = result.toFormError()
                        }
                    },
                )
            }
        }
    }

    companion object {
        private const val EXTRA_ITEM_ID = "com.colman.lostfound.EXTRA_ITEM_ID"
        private const val EXTRA_UPDATED_ITEM_ID = "com.colman.lostfound.EXTRA_UPDATED_ITEM_ID"
        private const val EXTRA_DELETED = "com.colman.lostfound.EXTRA_DELETED"

        fun createIntent(context: Context, itemId: String): Intent =
            Intent(context, EditItemActivity::class.java).putExtra(EXTRA_ITEM_ID, itemId)

        fun updatedItemId(resultIntent: Intent?): String? =
            resultIntent?.getStringExtra(EXTRA_UPDATED_ITEM_ID)

        fun wasDeleted(resultIntent: Intent?): Boolean =
            resultIntent?.getBooleanExtra(EXTRA_DELETED, false) == true
    }
}
