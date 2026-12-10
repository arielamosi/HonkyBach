package com.colman.lostfound.ui.components

import androidx.annotation.StringRes
import com.colman.lostfound.R
import com.colman.lostfound.model.RepositoryResult

enum class FormError {
    BlankTitle,
    BlankId,
    DuplicateId,
    NotFound,
}

fun RepositoryResult.toFormError(): FormError? = when (this) {
    RepositoryResult.Success -> null
    RepositoryResult.BlankTitle -> FormError.BlankTitle
    RepositoryResult.BlankId -> FormError.BlankId
    RepositoryResult.DuplicateId -> FormError.DuplicateId
    RepositoryResult.NotFound -> FormError.NotFound
}

@StringRes
fun FormError.messageResId(): Int = when (this) {
    FormError.BlankTitle -> R.string.error_blank_title
    FormError.BlankId -> R.string.error_blank_id
    FormError.DuplicateId -> R.string.error_duplicate_id
    FormError.NotFound -> R.string.error_item_not_found
}
