import Currency
import java.io.Reader

class ChangeCalculator {
    val Coins = listOf(
        Currency ("$2", 200),
        Currency ("$1", 100),
        Currency ("50c", 50),
        Currency ("20c", 20),
        Currency ("10c", 10),
        Currency ("5c", 5)
    )

    fun Calc (Value : Int) : String {

        if (Value <= 0) {
            return "Error! Value is not a valid number, or is blank!"
        }

        var RoundedAmount : Int = ((Value + 2) / 5 * 5)
        var Result = "The change for ${Value} cents after rounding is:\n"

        for (coin in Coins) {
            val count = RoundedAmount / coin.Value

            if (count > 0) {
               Result += "$count ${coin.Name} coin\n"

                RoundedAmount %= coin.Value
            }
        }
        return Result
    }
}