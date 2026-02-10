fun main(args: Array<String>) {
    val input = if (args.isEmpty()) {
        System.`in`.bufferedReader().readText().split(Regex("\\s+")).filter { it.isNotBlank() }
    } else {
        args.toList()
    }

    input.groupBy { it }
        .mapValues { it.value.size }
        .toList()
        .sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first })
        .forEach { (word, count) ->
            println("$word $count")
        }

}