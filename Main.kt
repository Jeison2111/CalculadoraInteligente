fun main() {
    print("Digite a expressão: ")
    val input = readLine() ?: ""

    // Validação de mínimo de 9 caracteres
    if (input.length < 9) {
        println("Erro: mínimo de 9 caracteres!")
        return
    }

    try {
        val resultado = calcularExpressao(input.replace(" ", ""))
        println("Resultado: $resultado")
    } catch (e: Exception) {
        println("Erro ao calcular: ${e.message}")
    }
}

// Função principal que resolve parênteses
fun calcularExpressao(expressao: String): Double {
    var expr = expressao

    // Resolve primeiro tudo que está entre parênteses
    while (expr.contains("(")) {
        val inicio = expr.lastIndexOf("(")
        val fim = expr.indexOf(")", inicio)

        val subExpressao = expr.substring(inicio + 1, fim)
        val valor = resolverSimples(subExpressao)

        expr = expr.replaceRange(inicio, fim + 1, valor.toString())
    }

    return resolverSimples(expr)
}

// Resolve expressão sem parênteses
fun resolverSimples(expr: String): Double {
    val numeros = mutableListOf<Double>()
    val operadores = mutableListOf<Char>()

    var numeroAtual = ""

    // Separar números e operadores
    expr.forEach { c ->
        if (c.isDigit() || c == '.') {
            numeroAtual += c
        } else {
            numeros.add(numeroAtual.toDouble())
            operadores.add(c)
            numeroAtual = ""
        }
    }
    numeros.add(numeroAtual.toDouble())

    // Mapa de operações
    val operacoes = mutableMapOf<Char, (Double, Double) -> Double>(
        '+' to { a, b -> a + b },
        '-' to { a, b -> a - b },
        '*' to { a, b -> a * b },
        '/' to { a, b -> a / b }
    )

    // Resolver * e /
    var i = 0
    while (i < operadores.size) {
        val op = operadores[i]
        if (op == '*' || op == '/') {
            val resultado = operacoes[op]!!.invoke(numeros[i], numeros[i + 1])
            numeros[i] = resultado
            numeros.removeAt(i + 1)
            operadores.removeAt(i)
        } else {
            i++
        }
    }

    // Resolver + e -
    i = 0
    while (i < operadores.size) {
        val op = operadores[i]
        val resultado = operacoes[op]!!.invoke(numeros[i], numeros[i + 1])
        numeros[i] = resultado
        numeros.removeAt(i + 1)
        operadores.removeAt(i)
    }

    return numeros[0]
}
