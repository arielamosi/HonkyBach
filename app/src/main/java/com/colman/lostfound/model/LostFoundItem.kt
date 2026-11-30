package com.colman.lostfound.model

data class LostFoundItem(
    val id: String,
    val title: String,
    val phone: String,
    val location: String,
    val isReturned: Boolean = false,
) {
    fun normalized(): LostFoundItem = copy(
        id = id.trim(),
        title = title.trim(),
        phone = phone.trim(),
        location = location.trim(),
    )
}
