package adc_2026

import adc_2025.println
import adc_2025.readInput
import kotlin.math.min

fun main() {

	fun matchWithIllegals(str: String, str2: String): Pair<String, Boolean> {
		if (str.length != str2.length) throw IllegalArgumentException()
		val builder = StringBuilder()
		for (idx in str.indices) {
			if (str[idx] == '?' && str2[idx] == '?') {
				builder.append("?")
				continue
			}
			if (str[idx] != '?' && str2[idx] == '?') {
				builder.append(str[idx])
				continue
			}
			if (str2[idx] != '?' && str[idx] == '?') {
				builder.append(str2[idx])
				continue
			}
			if (str[idx] == str2[idx]) {
				builder.append(str[idx])
				continue
			}
			if (str[idx] != str2[idx]) return builder.toString() to false
		}
		return builder.toString() to true
	}

	fun counter(input: String, windowSize: Int = 1): Int {
		if (input.isEmpty()) return 0
		if (windowSize > input.length) return windowSize

		val pattern = input.substring(0, windowSize)
		var isMatching = true
		var start = windowSize
		var probables = ""

		while (start < input.length) {
			val maxRange = min(start + windowSize, input.length)
			var chunk = input.substring(start..<maxRange)

			val pattenChunk = probables.ifEmpty { pattern }
			if (pattenChunk.length > chunk.length)
				chunk += "?".repeat(pattenChunk.length - chunk.length)

			val (newPattern, match) = matchWithIllegals(pattenChunk, chunk)
			if (match) probables = newPattern

			if (!match) {
				isMatching = false
				break
			}
			start += windowSize
		}
		if (isMatching) return windowSize

		return counter(input, windowSize + 1)
	}

	fun part1(input: List<String>): Int = input.sumOf(::counter)
	fun part2(input: List<String>): Int = counter(input.joinToString(""))


// Or read a large test input from the `src/Day01_test.txt` file:
	val testInput = readInput("Day04.test")
	check(part1(testInput) == 16)
	check(part2(testInput) == 16)

// Read the input from the `src/Day01.txt` file.
	val input = readInput("Day04")
	part1(input).println()
	part2(input).println()
}
