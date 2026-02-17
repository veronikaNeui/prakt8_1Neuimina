class DairyProduct
    (val name:String,
var weight: Double,
val fat:Double,
val manufacturer:String,
var price:Double)
{
        fun updatePrice(newPrice:Double)
        {
            price=newPrice
            println("Цена на $name обновлена. Новая цена: $price руб.")
        }
    fun isDietary(){
        if (fat<5.0)
        {
            println("Это диетический продукт (жирность: $fat)")
        }
        else {
            println("Это калорийный продукт (жирность: $fat)")
        }
    }
    fun printLabel(){
        println("---Этикетка: $name | Производитель: $manufacturer | Вес: $weight ---")
    }
}