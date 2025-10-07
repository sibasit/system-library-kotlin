package com.polman.oop.diagram2code

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    private var availableCount: Int = totalCount

    init {
        require(id.isNotBlank()) { "id tidak boleh kosong" }
        require(title.isNotBlank()) { "title tidak boleh kosong" }
        require(author.isNotBlank()) { "author tidak boleh kosong" }
        require(year in 1400..2100) { "year harus antara 1400 dan 2100" }
        require(totalCount >= 0) { "totalCount tidak boleh negatif" }

        availableCount = totalCount
    }

    fun inStock(): Boolean = availableCount > 0

    override fun loan(to: Member): Boolean {
        return if (availableCount > 0) {
            availableCount--
            true
        } else {
            false
        }
    }

    fun returnOne() {
        if (availableCount >= totalCount) {
            throw IllegalArgumentException("stok sudah tersedia penuh (over-capacity)")
        }
        availableCount++
    }

    fun available(): Int = availableCount

    fun info(): String {
        return "Book(id=$id, title=$title, author=$author, year=$year, stock=$availableCount/$totalCount)"
    }
}
