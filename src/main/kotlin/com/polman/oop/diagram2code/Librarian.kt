package com.polman.oop.diagram2code

/**
 * class Librarian : Person {
 *  +staffCode: String
 *  +showInfo(): String
 *  +calculateFee(daysLate: Int): Double
 * }
 * Catatan :
 * - StaffCode non-blank
 * - calculateFee() selalu 0.0
 */
class Librarian(id: String, name: String, val staffCode: String) : Person(id,name){
    init{
        require(staffCode.isNotBlank()) { "Staff code gaboleh kosong" }
    }
    override fun showInfo(): String {
        return "Librarian[id=$id, name=$name, staffCode=$staffCode]}"
    }
    override fun calculateFee(daysLate: Int): Double {
        return 0.0
    }

    fun info(): String {
        return "Book(id=$id, name=$name, staffCode=$staffCode)"
    }
}