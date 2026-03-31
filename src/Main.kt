val pilha = mutableMapOf<Int, String>()
var nivel = 0 // Essa variável controla os níveis da pilha
var aux = ""

fun main() {

    val regex = Regex("^[0-9a-zA-Z+\\-*/()]+$")

    println("\nDigite aqui a sua expressão matematica:")
    val exp = readln().replace(" ", "")

    if (exp.length < 9) {
        println("Expressão muito curta (mínimo 9 caracteres)")
        return
    }

    if (!exp.matches(regex)) {
        println("Expressão negada.")
        return
    }

    println("Expressão aceita.")

    exp.forEach { c ->

        val nivelAtual = nivel
        prioridade(c)

        if (nivel == nivelAtual) {
            aux += c
            pilha[nivel] = aux
        } else {
            aux = ""
        }
    }

    println("\n--- PILHA POR NÍVEL ---")
    pilha.forEach { (n, valor) ->
        println("Nível $n -> $valor")
    }

    println("\n--- RESULTADO ---")
    try {
        val resultado = calcular(exp)
        println("Resultado: $resultado")
    } catch (_: Exception) {
        println("Erro ao calcular")
    }
}

fun prioridade(c: Char): Int {
    return when (c) {
        '(' -> nivel++
        ')' -> nivel--
        else -> nivel
    }
}

fun calcular(exp: String): Double {
    val tratada = exp.replace(Regex("[a-zA-Z]+"), "*1")
    return avaliar(tratada)
}

fun avaliar(exp: String): Double {
    val engine = javax.script.ScriptEngineManager().getEngineByName("JavaScript")
    return (engine.eval(exp) as Number).toDouble()
}