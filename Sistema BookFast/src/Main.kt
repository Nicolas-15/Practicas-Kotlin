import kotlinx.coroutines.*
fun main() = runBlocking {
    println("=== SISTEMA BOOKFAST ===")

    val catalogo = listOf(
        LibroFisico(titulo = "El principito", precio = 8000, autor = "Antoine de Saint Exupery", costoEnvio = 2000),
        LibroDigital(titulo = "1984", precio = 5000, autor = "George Orwell", formato = "PDF"),
        LibroFisico(titulo = "Cien años de soledad", precio = 15000, autor = "Gabriel Garcia Marquez", costoEnvio = 3000),
        LibroDigital(titulo = "Clean Code", precio = 15000,autor = "Robert C. Martin" , formato= "ePub")
    )

    val sistema = BookFast(catalogo)
    sistema.mostrarCatalogo()
    do {
        println("\nIngrese su seleccion [Numeros separados por coma(,)]:")
        val seleccion = readLine()?.split(",")?.
        map { it.trim().toInt() }?: emptyList()
    }while (!sistema.agregarAlCarrito(seleccion))

    println("Cliente tipo [regular/vip/premium]:")
    val cliente = Cliente.fromString(tipo = readLine()!!) ?:
    Cliente(tipo = "Regular", descuento = 0.05)

   sistema.procesarPedido(cliente)

}