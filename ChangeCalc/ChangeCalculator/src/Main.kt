fun main() {
var ChangeCalculator = ChangeCalculator()

    println("Please enter the amount in cents to calculate your change:")

    val input = readln().toIntOrNull() ?: -1
    println (ChangeCalculator.Calc(input))
}
