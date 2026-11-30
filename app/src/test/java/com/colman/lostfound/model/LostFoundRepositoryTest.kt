package com.colman.lostfound.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class LostFoundRepositoryTest {

    private fun sampleItem(
        id: String = "LF-1",
        title: String = "Keys",
        phone: String = "050-111-2222",
        location: String = "Library",
        isReturned: Boolean = false,
    ) = LostFoundItem(
        id = id,
        title = title,
        phone = phone,
        location = location,
        isReturned = isReturned,
    )

    @Test
    fun add_validItem_prependsToTopAndTrimsFields() {
        val existing = sampleItem(id = "LF-1", title = "Existing")
        val repository = LostFoundRepository(listOf(existing))

        val result = repository.add(
            sampleItem(
                id = "  LF-2  ",
                title = "  Backpack  ",
                phone = "  052-000-0000  ",
                location = "  Building A  ",
            ),
        )

        assertEquals(RepositoryResult.Success, result)
        assertEquals(2, repository.items.value.size)
        val added = repository.items.value.first()
        assertEquals("LF-2", added.id)
        assertEquals("Backpack", added.title)
        assertEquals("052-000-0000", added.phone)
        assertEquals("Building A", added.location)
    }

    @Test
    fun add_blankTitle_returnsBlankTitleAndLeavesListUnchanged() {
        val repository = LostFoundRepository(emptyList())

        val result = repository.add(sampleItem(title = "   "))

        assertEquals(RepositoryResult.BlankTitle, result)
        assertTrue(repository.items.value.isEmpty())
    }

    @Test
    fun add_blankId_returnsBlankIdAndLeavesListUnchanged() {
        val repository = LostFoundRepository(emptyList())

        val result = repository.add(sampleItem(id = "   "))

        assertEquals(RepositoryResult.BlankId, result)
        assertTrue(repository.items.value.isEmpty())
    }

    @Test
    fun add_duplicateId_returnsDuplicateIdAndLeavesListUnchanged() {
        val existing = sampleItem(id = "LF-1", title = "Original")
        val repository = LostFoundRepository(listOf(existing))

        val result = repository.add(sampleItem(id = " LF-1 ", title = "Duplicate"))

        assertEquals(RepositoryResult.DuplicateId, result)
        assertEquals(listOf(existing), repository.items.value)
    }

    @Test
    fun toggleReturned_existingItem_flipsStatusInPlace() {
        val first = sampleItem(id = "LF-1", isReturned = false)
        val second = sampleItem(id = "LF-2", isReturned = true)
        val repository = LostFoundRepository(listOf(first, second))

        val firstToggle = repository.toggleReturned("LF-1")
        assertEquals(RepositoryResult.Success, firstToggle)
        assertTrue(repository.findById("LF-1")?.isReturned == true)
        assertEquals(listOf("LF-1", "LF-2"), repository.items.value.map { it.id })

        val secondToggle = repository.toggleReturned("LF-1")
        assertEquals(RepositoryResult.Success, secondToggle)
        assertFalse(repository.findById("LF-1")?.isReturned == true)
    }

    @Test
    fun toggleReturned_missingItem_returnsNotFound() {
        val repository = LostFoundRepository(listOf(sampleItem(id = "LF-1")))

        val result = repository.toggleReturned("LF-999")

        assertEquals(RepositoryResult.NotFound, result)
    }

    @Test
    fun update_changesAllFieldsIncludingId_replacesInPlace() {
        val first = sampleItem(id = "LF-1", title = "Old Title", isReturned = false)
        val second = sampleItem(id = "LF-2", title = "Other")
        val repository = LostFoundRepository(listOf(first, second))

        val updated = LostFoundItem(
            id = "LF-99",
            title = "New Title",
            phone = "054-999-8888",
            location = "Cafeteria",
            isReturned = true,
        )

        val result = repository.update(originalId = "LF-1", updatedItem = updated)

        assertEquals(RepositoryResult.Success, result)
        assertNull(repository.findById("LF-1"))
        assertEquals(updated, repository.findById("LF-99"))
        assertEquals(listOf("LF-99", "LF-2"), repository.items.value.map { it.id })
    }

    @Test
    fun update_trimsFieldsAndAllowsWhitespacePaddedSameId() {
        val original = sampleItem(id = "LF-1", title = "Wallet")
        val repository = LostFoundRepository(listOf(original))

        val result = repository.update(
            originalId = "LF-1",
            updatedItem = LostFoundItem(
                id = "  LF-1  ",
                title = "  Leather Wallet  ",
                phone = "  050-222-3333  ",
                location = "  Main Gate  ",
                isReturned = true,
            ),
        )

        assertEquals(RepositoryResult.Success, result)
        assertEquals(
            LostFoundItem(
                id = "LF-1",
                title = "Leather Wallet",
                phone = "050-222-3333",
                location = "Main Gate",
                isReturned = true,
            ),
            repository.findById("LF-1"),
        )
    }

    @Test
    fun update_blankTitle_returnsBlankTitleAndLeavesListUnchanged() {
        val original = sampleItem(id = "LF-1", title = "Keys")
        val repository = LostFoundRepository(listOf(original))

        val result = repository.update(
            originalId = "LF-1",
            updatedItem = original.copy(title = "   "),
        )

        assertEquals(RepositoryResult.BlankTitle, result)
        assertEquals(listOf(original), repository.items.value)
    }

    @Test
    fun update_blankId_returnsBlankIdAndLeavesListUnchanged() {
        val original = sampleItem(id = "LF-1", title = "Keys")
        val repository = LostFoundRepository(listOf(original))

        val result = repository.update(
            originalId = "LF-1",
            updatedItem = original.copy(id = "   "),
        )

        assertEquals(RepositoryResult.BlankId, result)
        assertEquals(listOf(original), repository.items.value)
    }

    @Test
    fun update_collidingNewIdIncludingWhitespace_returnsDuplicateIdAndKeepsOriginal() {
        val first = sampleItem(id = "LF-1", title = "First")
        val second = sampleItem(id = "LF-2", title = "Second")
        val repository = LostFoundRepository(listOf(first, second))

        val result = repository.update(
            originalId = "LF-1",
            updatedItem = first.copy(id = "  LF-2  ", title = "Renamed"),
        )

        assertEquals(RepositoryResult.DuplicateId, result)
        assertEquals(listOf(first, second), repository.items.value)
    }

    @Test
    fun update_missingOriginalId_returnsNotFound() {
        val repository = LostFoundRepository(listOf(sampleItem(id = "LF-1")))

        val result = repository.update(
            originalId = "LF-404",
            updatedItem = sampleItem(id = "LF-404", title = "Ghost"),
        )

        assertEquals(RepositoryResult.NotFound, result)
    }

    @Test
    fun update_matchesByIdEvenAfterListReordersWithPrepend() {
        val original = sampleItem(id = "LF-1", title = "Original")
        val repository = LostFoundRepository(listOf(original))
        repository.add(sampleItem(id = "LF-2", title = "Prepended"))

        val updated = original.copy(id = "LF-10", title = "Updated")
        val result = repository.update(originalId = "LF-1", updatedItem = updated)

        assertEquals(RepositoryResult.Success, result)
        assertEquals(listOf("LF-2", "LF-10"), repository.items.value.map { it.id })
        assertEquals("Updated", repository.findById("LF-10")?.title)
    }

    @Test
    fun delete_existingItem_removesOnlyThatItem() {
        val first = sampleItem(id = "LF-1")
        val second = sampleItem(id = "LF-2")
        val repository = LostFoundRepository(listOf(first, second))

        val result = repository.delete("LF-1")

        assertEquals(RepositoryResult.Success, result)
        assertNull(repository.findById("LF-1"))
        assertEquals(listOf(second), repository.items.value)
    }

    @Test
    fun delete_lastRemainingItem_leavesEmptyList() {
        val onlyItem = sampleItem(id = "LF-1")
        val repository = LostFoundRepository(listOf(onlyItem))

        val result = repository.delete("LF-1")

        assertEquals(RepositoryResult.Success, result)
        assertTrue(repository.items.value.isEmpty())
    }

    @Test
    fun delete_missingItem_returnsNotFound() {
        val repository = LostFoundRepository(listOf(sampleItem(id = "LF-1")))

        val result = repository.delete("LF-999")

        assertEquals(RepositoryResult.NotFound, result)
        assertEquals(1, repository.items.value.size)
    }
}
