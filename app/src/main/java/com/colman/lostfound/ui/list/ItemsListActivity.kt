package com.colman.lostfound.ui.list

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.colman.lostfound.lostFoundRepository
import com.colman.lostfound.ui.add.NewItemActivity
import com.colman.lostfound.ui.details.ItemDetailsActivity
import com.colman.lostfound.ui.theme.LostFoundTheme

class ItemsListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val repository = lostFoundRepository
        setContent {
            LostFoundTheme {
                val items by repository.items.collectAsStateWithLifecycle()
                ItemsListScreen(
                    items = items,
                    onItemClick = { itemId ->
                        startActivity(ItemDetailsActivity.createIntent(this, itemId))
                    },
                    onToggleReturned = { itemId ->
                        repository.toggleReturned(itemId)
                    },
                    onAddClick = {
                        startActivity(NewItemActivity.createIntent(this))
                    },
                )
            }
        }
    }
}
