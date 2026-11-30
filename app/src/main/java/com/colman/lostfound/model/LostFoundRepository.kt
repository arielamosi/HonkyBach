package com.colman.lostfound.model

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LostFoundRepository(
    initialItems: List<LostFoundItem> = SampleItems.defaults(),
) {
    private val _items = MutableStateFlow(initialItems)
    val items: StateFlow<List<LostFoundItem>> = _items.asStateFlow()

    fun findById(itemId: String): LostFoundItem? =
        _items.value.firstOrNull { it.id == itemId }

    fun add(item: LostFoundItem): RepositoryResult {
        val normalized = item.normalized()
        if (normalized.title.isEmpty()) return RepositoryResult.BlankTitle
        if (normalized.id.isEmpty()) return RepositoryResult.BlankId

        var result: RepositoryResult = RepositoryResult.Success
        _items.update { current ->
            if (current.any { it.id == normalized.id }) {
                result = RepositoryResult.DuplicateId
                current
            } else {
                result = RepositoryResult.Success
                listOf(normalized) + current
            }
        }
        return result
    }

    fun update(originalId: String, updatedItem: LostFoundItem): RepositoryResult {
        val normalized = updatedItem.normalized()
        if (normalized.title.isEmpty()) return RepositoryResult.BlankTitle
        if (normalized.id.isEmpty()) return RepositoryResult.BlankId

        var result: RepositoryResult = RepositoryResult.Success
        _items.update { current ->
            if (current.none { it.id == originalId }) {
                result = RepositoryResult.NotFound
                current
            } else if (normalized.id != originalId && current.any { it.id == normalized.id }) {
                result = RepositoryResult.DuplicateId
                current
            } else {
                result = RepositoryResult.Success
                current.map { existing ->
                    if (existing.id == originalId) normalized else existing
                }
            }
        }
        return result
    }

    fun toggleReturned(itemId: String): RepositoryResult {
        var result: RepositoryResult = RepositoryResult.Success
        _items.update { current ->
            if (current.none { it.id == itemId }) {
                result = RepositoryResult.NotFound
                current
            } else {
                result = RepositoryResult.Success
                current.map { item ->
                    if (item.id == itemId) item.copy(isReturned = !item.isReturned) else item
                }
            }
        }
        return result
    }

    fun delete(itemId: String): RepositoryResult {
        var result: RepositoryResult = RepositoryResult.Success
        _items.update { current ->
            if (current.none { it.id == itemId }) {
                result = RepositoryResult.NotFound
                current
            } else {
                result = RepositoryResult.Success
                current.filterNot { it.id == itemId }
            }
        }
        return result
    }
}
