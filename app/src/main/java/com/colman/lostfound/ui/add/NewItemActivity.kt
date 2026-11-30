package com.colman.lostfound.ui.add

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

class NewItemActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = lostFoundRepository
        setContent {
            LostFoundTheme {
                var title by rememberSaveable { mutableStateOf("") }
                var id by rememberSaveable { mutableStateOf("") }
                var phone by rememberSaveable { mutableStateOf("") }
                var location by rememberSaveable { mutableStateOf("") }
                var isReturned by rememberSaveable { mutableStateOf(false) }
                var formError by rememberSaveable { mutableStateOf<FormError?>(null) }

                NewItemScreen(
                    title = title,
                    id = id,
                    phone = phone,
                    location = location,
                    isReturned = isReturned,
                    formError = formError,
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
                        val newItem = LostFoundItem(
                            id = id,
                            title = title,
                            phone = phone,
                            location = location,
                            isReturned = isReturned,
                        )
                        val result = repository.add(newItem)
                        if (result == RepositoryResult.Success) {
                            finish()
                        } else {
                            formError = result.toFormError()
                        }
                    },
                    onCancelClick = { finish() },
                )
            }
        }
    }

    companion object {
        fun createIntent(context: Context): Intent =
            Intent(context, NewItemActivity::class.java)
    }
}
