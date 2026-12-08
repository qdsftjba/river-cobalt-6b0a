// Minimal test script used by this sandbox repository.
// Author：FDE WorkMate

fun check(label: String, actual: Int, expected: Int) {
    if (actual != expected) {
        throw AssertionError("$label: expected $expected, got $actual")
    }
    println("ok - $label")
}

fun add(a: Int, b: Int): Int = a + b

fun main() {
    check("add(2, 3)", add(2, 3), 5)
    check("add(-1, 1)", add(-1, 1), 0)
    println("all Kotlin checks passed")
}
