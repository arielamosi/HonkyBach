package com.colman.lostfound.model

sealed interface RepositoryResult {
    data object Success : RepositoryResult
    data object BlankTitle : RepositoryResult
    data object BlankId : RepositoryResult
    data object DuplicateId : RepositoryResult
    data object NotFound : RepositoryResult
}
