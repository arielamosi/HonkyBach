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
        if (_items.value.any { it.id == normalized.id }) return RepositoryResult.DuplicateId

        _items.update { current -> listOf(normalized) + current }
        return RepositoryResult.Success
    }

    fun update(originalId: String, updatedItem: LostFoundItem): RepositoryResult {
        val current = _items.value
        val existingIndex = current.indexOfFirst { it.id == originalId }
        if (existingIndex == -1) return RepositoryResult.NotFound

        val normalized = updatedItem.normalized()
        if (normalized.title.isEmpty()) return RepositoryResult.BlankTitle
        if (normalized.id.isEmpty()) return RepositoryResult.BlankId

        val idChanged = normalized.id != originalId
        if (idChanged && current.any { it.id == normalized.id }) {
            return RepositoryResult.DuplicateId
        }

        _items.update { list ->
            list.mapIndexed { index, existing ->
                if (index == existingIndex) normalized else existing
            }
        }
        return RepositoryResult.Success
    }

    fun toggleReturned(itemId: String): RepositoryResult {
        if (_items.value.none { it.id == itemId }) return RepositoryResult.NotFound

        _items.update { current ->
            current.map { item ->
                if (item.id == itemId) item.copy(isReturned = !item.isReturned) else item
            }
        }
        return RepositoryResult.Success
    }

    fun delete(itemId: String): RepositoryResult {
        if (_items.value.none { it.id == itemId }) return RepositoryResult.NotFound

        _items.update { current -> current.filterNot { it.id == itemId } }
        return RepositoryResult.Success
    }
}
