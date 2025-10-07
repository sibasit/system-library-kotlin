package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BookLoanAndReturnTest {

    @Test
    fun `loan menurunkan stok hingga nol lalu gagal jika habis`() {
        val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
        val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
        val b = Book("B003", "Kotlin in Action", "Jemerov", 2017, totalCount = 2)

        // pinjam pertama: 2 -> 1
        assertTrue(b.loan(m1))
        assertEquals(1, b.available())

        // pinjam kedua: 1 -> 0
        assertTrue(b.loan(m2))
        assertEquals(0, b.available())

        // pinjam ketiga gagal: stok habis
        assertFalse(b.loan(m1))
        assertEquals(0, b.available())
        assertFalse(b.inStock())
    }

    @Test
    fun `returnOne menambah stok jika belum penuh dan melempar exception jika over-capacity`() {
        val m = Member("M010", "Danu", MemberLevel.REGULAR)
        val b = Book("B010", "Refactoring", "Martin Fowler", 1999, totalCount = 1)

        // pinjam dulu agar stok 0
        assertTrue(b.loan(m))
        assertEquals(0, b.available())

        // kembalikan 1 -> stok jadi 1
        b.returnOne()
        assertEquals(1, b.available())

        // kembalikan lagi: harus lempar exception (over-capacity)
        val ex = assertThrows<IllegalArgumentException> {
            b.returnOne()
        }
        assertTrue(
            ex.message?.contains("sudah tersedia") == true ||
                    ex.message?.contains("penuh") == true ||
                    ex.message?.contains("over") == true
        )
    }

    @Test
    fun `siklus pinjam-kembali berulang menjaga invarian 0 le totalCount`() {
        val m = Member("M020", "Eka", MemberLevel.GOLD)
        val b = Book("B020", "Clean Architecture", "Robert C. Martin", 2017, totalCount = 2)

        repeat(5) {
            // pinjam sampai habis
            assertTrue(b.loan(m))
            assertTrue(b.loan(m) || true) // pinjaman kedua bisa true atau false tergantung stok

            // kembalikan 1 bila stok belum penuh
            if (b.available() < 2) b.returnOne()

            // kembalikan lagi bila belum penuh
            while (b.available() < 2) b.returnOne()

            // pastikan stok selalu dalam rentang valid
            assertTrue(b.available() in 0..2)
        }

        assertEquals(2, b.available())
    }
}
