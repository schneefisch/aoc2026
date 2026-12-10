package aoc

object Day08 : Day {
    override fun part1(input: String): Any {
        val (seed, startText, lengthText) = input.lines()
            .map { it.substringAfter(": ") }
        val start = startText.toInt()
        val length = lengthText.toInt()

        val stringBuilder = StringBuilder(seed)
        var n = 1
        while (stringBuilder.length < (start + length)) {
            // get N characters starting from Position N
            stringBuilder.append(
                stringBuilder
                    .substring(n - 1, n - 1 + n)
                    .reversed()
            )
            n++
        }

        return stringBuilder.substring(start - 1, start + length - 1)
    }

    override fun part2(input: String): Any {
        val (seed, startText, lengthText) = input.lines()
            .map { it.substringAfter(": ") }
        val offset = 100000000000000L
        val start = startText.toLong() + offset
        val length = lengthText.toInt()
        val seedLength = seed.length

        // note: the whole string would be way too large
        // to large for my memory
        // and to large for the java stringbuilder
        //
        // with gauss sum I can get the iteration and length
        println("seed length = ${seed.length}")

        val k = generateSequence(1L) { it + 1 }
            .takeWhile { (it * (it + 1L) / 2L) + seedLength < start }
            .last()
            .toInt()

        // last k before the string is longer than the start
        // required block is k+1 (and maybe k+2)
        println("k = $k")
        val stringBuilder = StringBuilder(seed)
        var n = 1
        while (stringBuilder.length < 2 * (k + 2)) {
            stringBuilder.append(
                stringBuilder
                    .substring(n - 1, (n - 1) + n)
                    .reversed()
            )
            n++
        }
        val myString = stringBuilder.toString()

        // build blocks
        val builder2 = StringBuilder()
        builder2.append(myString.substring(k, 2 * k + 1).reversed())
        builder2.append(myString.substring(k+1, 2 * (k+3)).reversed())

        val kSum = k.toLong() * (k.toLong() + 1L) / 2L // could produce an int out of range
        val startS =  start - seedLength - kSum - 1

        require(startS < Int.MAX_VALUE) { "startS must be in the INT range" }

        return builder2.toString().substring(startS.toInt(), startS.toInt() + length)
    }
}
