fun main(args: Array<String>) {
    args.groupBy { it }
        .mapValues { it.value.size }
        .toList()
        .sortedWith(compareByDescending<Pair<String, Int>> { it.second }.thenBy { it.first })
        .forEach { (word, count) ->
            println("$word $count")
        }
}