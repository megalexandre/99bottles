package poodi._bottles

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

class BottlesTest {

    @Test
    fun `test the first verse`() {
        val expected =
            "99 bottles of beer on the wall, 99 bottles of beer.\n" +
                    "Take one down and pass it around, 98 bottles of beer on the wall.\n"

        assertEquals(expected, Bottles().verse(99))
    }

    @Test
    @Disabled("skip")
    fun `test another verse`() {
        val expected =
            "3 bottles of beer on the wall, 3 bottles of beer.\n" +
                    "Take one down and pass it around, 2 bottles of beer on the wall.\n"

        assertEquals(expected, Bottles().verse(3))
    }

    @Test
    @Disabled("skip")
    fun `test verse 2`() {
        val expected =
            "2 bottles of beer on the wall, 2 bottles of beer.\n" +
                    "Take one down and pass it around, 1 bottle of beer on the wall.\n"

        assertEquals(expected, Bottles().verse(2))
    }

    @Test
    @Disabled("skip")
    fun `test verse 1`() {
        val expected =
            "1 bottle of beer on the wall, 1 bottle of beer.\n" +
                    "Take it down and pass it around, no more bottles of beer on the wall.\n"

        assertEquals(expected, Bottles().verse(1))
    }

    @Test
    @Disabled("skip")
    fun `test verse 0`() {
        val expected =
            "No more bottles of beer on the wall, no more bottles of beer.\n" +
                    "Go to the store and buy some more, 99 bottles of beer on the wall.\n"

        assertEquals(expected, Bottles().verse(0))
    }

    @Test
    @Disabled("skip")
    fun `test a couple verses`() {
        val expected =
            "99 bottles of beer on the wall, 99 bottles of beer.\n" +
                    "Take one down and pass it around, 98 bottles of beer on the wall.\n\n" +
                    "98 bottles of beer on the wall, 98 bottles of beer.\n" +
                    "Take one down and pass it around, 97 bottles of beer on the wall.\n"

        assertEquals(expected, Bottles().verses(99, 98))
    }

    @Test
    @Disabled("skip")
    fun `test a few verses`() {
        val expected =
            "2 bottles of beer on the wall, 2 bottles of beer.\n" +
                    "Take one down and pass it around, 1 bottle of beer on the wall.\n\n" +
                    "1 bottle of beer on the wall, 1 bottle of beer.\n" +
                    "Take it down and pass it around, no more bottles of beer on the wall.\n\n" +
                    "No more bottles of beer on the wall, no more bottles of beer.\n" +
                    "Go to the store and buy some more, 99 bottles of beer on the wall.\n"

        assertEquals(expected, Bottles().verses(2, 0))
    }

    @Test
    @Disabled("skip")
    fun `test the whole song`() {
        val expected = """
            99 bottles of beer on the wall, 99 bottles of beer.
            Take one down and pass it around, 98 bottles of beer on the wall.

            98 bottles of beer on the wall, 98 bottles of beer.
            Take one down and pass it around, 97 bottles of beer on the wall.

            ... (todo o restante igual ao Ruby) ...
        """.trimIndent()

        assertEquals(expected, Bottles().song())
    }
}
