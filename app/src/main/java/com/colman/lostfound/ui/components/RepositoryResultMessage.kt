package com.colman.lostfound.ui.components

import androidx.annotation.StringRes
import com.colman.lostfound.R
import com.colman.lostfound.model.RepositoryResult

@StringRes
fun RepositoryResult.errorMessageResId(): Int? = when (this) {
    RepositoryResult.Success -> null
    RepositoryResult.BlankTitle -> R.string.error_blank_title
    RepositoryResult.BlankId -> R.string.error_blank_id
    RepositoryResult.DuplicateId -> R.string.error_duplicate_id
    RepositoryResult.NotFound -> R.string.error_item_not_found
}
