abstract class Animal {
    abstract fun sound()
}

class Cat: Animal() {
    override fun sound() {
        println("Meow")
    }
}

fun main() {
    val cat = Cat()
    cat.sound()
}