fun main() {
    //laba2

//    println("Hello world!")
//    print("Введите первое число: ")
//    val number1 = readln().toInt()
//    print("Введите второе число: ")
//    val number2 = readln().toInt()
//    if (number1 > number2) {
//        println("Число $number1 больше чем число $number2")
//    } else {
//        println("Число $number2 больше чем число $number1")
//    }
//    val max= if (number1 > number2) number1 else number2
//    println("Максимальное число -$max")
//    val age = readln().toInt()
//    val status = if (age >= 18) "Взрослый" else "Ребёнок"
//    println(status)
//    print("Введите ваш уровень: ")
//    val level = readln().toInt()
//    print("У вас есть VIP-статус? (true/false): ")
//    val hasVIP = readln().toBoolean()
//    if ((level >= 30 && hasVIP) || level >= 50) {
//        println("Доступ разрешен!")
//    } else {
//        println("Доступ запрещен!")
//    }
//    val numbers = 1 ..  100
//    val symbol = 'a'  ..  'z'
//    print("Введите ваш уровень: ")
//    val level = readln().toInt()
//    if (level in 1.. 50) {
//        println("Уровень $level соответствует требованиям! Вы можете зайти в данж!")
//    } else {
//        println("Высокий уровень! Вход запрещён!")
//
//    }
//println("Начинаем ритуал защиты!")
//repeat(times = 5) { index ->
    //println("Заклинание защиты активировано! (Шаг ${index + 1})")
//}
//println("Замок защищен!")
//}
//    print("Введите порядковый номер месяца (1-12): ")
//    val index = readln().toInt()
//    var month = ""
//    when (index) {
//        1 -> month = "Январь"
//        2 -> month = "Февраль"
//        3 -> month = "Mарт"
//        4 -> month = "Апрель"
//        5 -> month = "Май"
//        6 -> month = "Июнь"
//        7 -> month = "Июль"
//        8 -> month = "Август"
//        9 -> month = "Сентябрь"
//        10 -> month = "Октябрь"
//        11 -> month = "Ноябрь"
//        12 -> month = "Декабрь"
//        else -> "некорректный номер"
//    }
//    if (index in 1..12) {
//        println("Вы ввели порядковый номер $index, ему соответствует месяц $month.")
//    }
// ДЗ 2
//  1
//    print("Введите ваш уровень: ")
//    val num=readln().toInt()
//    val status: String
//    val bonus: Int
//    when{
//        num<10->{
//            status="Новичок"
//            bonus=10
//        }
//        num < 50->{
//            status="Опытный"
//            bonus=30
//        }
//     else ->{
//         status="Опытный"
//         bonus=100
//     }
//    }
//println("$status! Вы получаете +$bonus HP")
//  2
//    print("Введите ваш возраст: ")
//   val age=readln().toInt()
//    if (age<12){
//        println("Вы ребенок")
//    }
//    else if (age<=17){
//        println("Вы подросток")
//    }
//    else{
//        println("Вы взрослый")
//    }
//  3
//        print("Введите число от 1 до 100: ")
//        val number = readln().toInt()
//
//        if (number in 10..50) {
//            println("Число $number входит в диапазон от 10 до 50")
//        } else {
//            println("Число $number НЕ входит в диапазон от 10 до 50")
//        }
//  4
//        print("Введите один символ: ")
//        val a = readln().first()
//
//        when (a) {
//            in '0'..'9' -> println("'$a' - это цифра")
//            in 'a'..'z' -> println("'$a' - это буква латинского алфавита")
//            ' ' -> println("'$a' - это пробел")
//            else -> println("'$a' - это спецсимвол")
//        }
//  5
//        val number = 5
//        var a = 1
//        repeat(10) {
//            val result = number * a
//            println("5 x $a = $result")
//            a++
//        }
//  6
//        val favorite = listOf("Один дома", "Легенда", "Сумерки", "Тор", "Дневник памяти")
//        println("Мои любимые фильмы:")
//        for (movie in favorite) {
//            println("• $movie (длина: ${movie.length} символов)")
//        }
//  7
//    print("Как тебя зовут? ")
//    val name = readln()
//
//    print("Сколько тебе лет? ")
//    val age = readln().toInt()
//    print("Какой твой любимый цвет? ")
//    val color = readln()
//    println("Привет, $name! Тебе $age год, и ты любишь $color.")
//}
}
