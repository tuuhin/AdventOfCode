package adc_2026

import adc_2025.println
import adc_2025.readInput

fun main() {
	fun part1(input: List<String>): Int {
		val numberInput = input.map { it.toInt() }
		return numberInput
			.associateWith { number -> numberInput.count { n -> n == number } }
			.asSequence()
			.sortedByDescending { (_, v) -> v }
			.take(3)
			.map { (k, v) -> k }
			.fold(1) { acc, i -> acc * i }
	}

	fun part2(input: List<String>): Int {
		val numberInput = input.map { it.toInt() }
		return numberInput
			.associateWith { number -> numberInput.count { n -> n == number } }
			.asSequence()
			.sortedBy { (_, v) -> v }
			.take(3)
			.map { (k, v) -> k }
			.fold(1) { acc, i -> acc * i }
	}

	// Or read a large test input from the `src/Day01_test.txt` file:
	val testInput = readInput("Day01.test")
	check(part1(testInput) == 186276)
	check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
	val input = readInput("Day01")
	part1(input).println()
	part2(input).println()
}
