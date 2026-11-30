package com.colman.lostfound.ui.details

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.colman.lostfound.lostFoundRepository
import com.colman.lostfound.ui.edit.EditItemActivity
import com.colman.lostfound.ui.theme.LostFoundTheme

class ItemDetailsActivity : ComponentActivity() {
    private var currentItemId by mutableStateOf("")

    // Register on the Activity before onStart so results from EditItemActivity are delivered
    // before the first frame renders if this Activity was recreated in the background.
    private val editLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) { result ->
        if (result.resultCode != RESULT_OK) return@registerForActivityResult
        if (EditItemActivity.wasDeleted(result.data)) {
            finish()
            return@registerForActivityResult
        }
        EditItemActivity.updatedItemId(result.data)?.let { updatedId ->
            currentItemId = updatedId
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val resolvedId = savedInstanceState?.getString(STATE_CURRENT_ITEM_ID)
            ?: intent.getStringExtra(EXTRA_ITEM_ID)
        if (resolvedId == null) {
            finish()
            return
        }
        currentItemId = resolvedId

        val repository = lostFoundRepository
        setContent {
            LostFoundTheme {
                val items by repository.items.collectAsStateWithLifecycle()
                val item = items.firstOrNull { it.id == currentItemId }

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

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(STATE_CURRENT_ITEM_ID, currentItemId)
    }

    companion object {
        private const val EXTRA_ITEM_ID = "com.colman.lostfound.EXTRA_ITEM_ID"
        private const val STATE_CURRENT_ITEM_ID = "com.colman.lostfound.STATE_CURRENT_ITEM_ID"

        fun createIntent(context: Context, itemId: String): Intent =
            Intent(context, ItemDetailsActivity::class.java).putExtra(EXTRA_ITEM_ID, itemId)
    }
}
