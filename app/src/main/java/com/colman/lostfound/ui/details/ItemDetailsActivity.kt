package com.colman.lostfound.ui.details

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.colman.lostfound.lostFoundRepository
import com.colman.lostfound.ui.edit.EditItemActivity
import com.colman.lostfound.ui.theme.LostFoundTheme

class ItemDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val initialItemId = intent.getStringExtra(EXTRA_ITEM_ID)
        if (initialItemId == null) {
            finish()
            return
        }

        val repository = lostFoundRepository
        setContent {
            LostFoundTheme {
                // Keep the displayed ID in saveable state so an ID change in EditItemActivity
                // updates this screen immediately and survives configuration changes.
                var currentItemId by rememberSaveable { mutableStateOf(initialItemId) }
                val items by repository.items.collectAsStateWithLifecycle()
                val item = items.firstOrNull { it.id == currentItemId }

                val editLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.StartActivityForResult(),
                ) { result ->
                    if (result.resultCode != RESULT_OK) return@rememberLauncherForActivityResult
                    if (EditItemActivity.wasDeleted(result.data)) {
                        finish()
                        return@rememberLauncherForActivityResult
                    }
                    EditItemActivity.updatedItemId(result.data)?.let { updatedId ->
                        currentItemId = updatedId
                    }
                }

                ItemDetailsScreen(
                    item = item,
                    onBackClick = { finish() },
                    onEditClick = {
                        editLauncher.launch(EditItemActivity.createIntent(this, currentItemId))
                    },
                )
            }
        }
    }

    companion object {
        private const val EXTRA_ITEM_ID = "com.colman.lostfound.EXTRA_ITEM_ID"

        fun createIntent(context: Context, itemId: String): Intent =
            Intent(context, ItemDetailsActivity::class.java).putExtra(EXTRA_ITEM_ID, itemId)
    }
}
