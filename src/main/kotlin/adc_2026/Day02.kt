package adc_2026

import adc_2025.println
import adc_2025.readInput

fun main() {

	val robotWalkPattern = "roygbv"

	fun part1(input: List<String>): Int {
		val program = input.first()
			.split("").filter { it.isNotBlank() }

		var acc = 0
		var pointer = 0

		for (position in program) {
			val idx = robotWalkPattern.indexOf(position)
			val amountToMove = if (pointer >= idx) robotWalkPattern.length + idx - pointer
			else idx - pointer
			acc += amountToMove
			pointer = idx
		}
		return acc
	}

	fun part2(input: List<String>): Int {

		val program = input.first().split("")
			.filterNot(String::isBlank)
			.map { it[0] }

		val walMap = program
			.associateWith { chr ->
				val count = program.count { it == chr }
				val idx = robotWalkPattern.indexOf(chr)
				if (idx == 0) (robotWalkPattern.length to count)
				else (idx to count)
			}.toList()
			.sortedByDescending { it.second.first }
			.joinToString { (chr, num) -> chr.toString().repeat(num.second) }

		return part1(listOf(walMap))
	}

	// Or read a large test input from the `src/Day01_test.txt` file:
	val testInput = readInput("Day02.test")
//	check(part1(testInput) == 35)
//	check(part2(testInput) == 33)

	// Read the input from the `src/Day01.txt` file.
	val input = readInput("Day02")
	part1(input).println()
	part2(input).println()
}
