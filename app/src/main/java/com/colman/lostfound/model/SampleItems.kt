package com.colman.lostfound.model

object SampleItems {
    fun defaults(): List<LostFoundItem> = listOf(
        LostFoundItem(
            id = "LF-101",
            title = "Blue Insulated Water Bottle",
            phone = "052-418-2910",
            location = "Library, 2nd Floor",
            isReturned = false,
        ),
        LostFoundItem(
            id = "LF-102",
            title = "Wireless Earbuds Case",
            phone = "054-792-1104",
            location = "Building B, Room 204",
            isReturned = false,
        ),
        LostFoundItem(
            id = "LF-103",
            title = "USB-C Laptop Charger",
            phone = "050-631-8842",
            location = "Computer Science Lab 3",
            isReturned = true,
        ),
        LostFoundItem(
            id = "LF-104",
            title = "Student ID Card",
            phone = "053-209-4471",
            location = "Campus Cafeteria",
            isReturned = false,
        ),
        LostFoundItem(
            id = "LF-105",
            title = "Black Spiral Notebook",
            phone = "058-315-7720",
            location = "Main Auditorium",
            isReturned = true,
        ),
    )
}
