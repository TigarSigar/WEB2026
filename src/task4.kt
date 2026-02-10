fun main(args: Array<String>) {
    args.groupBy { it }
        .toSortedMap()
        .forEach { (word, list) ->
            println("$word ${list.size}")
        }
}