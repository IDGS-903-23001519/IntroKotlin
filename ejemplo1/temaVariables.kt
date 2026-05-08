fun main(){
    val saludo: String = "Hola" //Inmutable
    var nombre: String = "kotlin" //Mutables
    println("$saludo $nombre")

    
    println("Ingresa primer numero")
    val num1 = readln().toInt()
    println("Ingresa segundo numero")
    val num2 = readln().toInt()

    var suma = num1 + num2
    println("La suma es: $suma")

}



