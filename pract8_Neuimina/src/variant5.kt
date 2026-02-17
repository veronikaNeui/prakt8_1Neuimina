fun main(){
    print("Введите название продукта: ")
    val name= readLine()
    print("Введите вес продукта: ")
    val weight= readLine()!!.toDouble()
    print("Введите жирность продукта: ")
    val fat= readLine()!!.toDouble()
    print("Введите производителя продукта: ")
    val manufacturer= readLine()
    print("Введите цену продукта: ")
    val price= readLine()!!.toDouble()

    val milk=DairyProduct("$name",weight,fat,"$manufacturer",price)
    milk.printLabel()
    milk.isDietary()
    print("Введите новую цену продукта: ")
    val newprice= readLine()!!.toDouble()
    milk.updatePrice(newprice)
}