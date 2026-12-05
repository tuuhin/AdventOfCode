package adc_2026

import adc_2025.println
import adc_2025.readInput

private val switcherRegex = Regex("\\[(\\d+)->(\\d+)]")
private val dividePattern = Regex("\\[/(\\d+)]")
private val multiplyPattern = Regex("\\[\\*(\\d+)]")
private val appendPatten = Regex("\\[(\\d+)]")

private sealed interface Operation {
	data class Append(val number: Int) : Operation
	data class Multiply(val number: Int) : Operation
	data class Divide(val number: Int) : Operation
	data class ChangeUp(val fromNumber: Int, val toNumber: Int) : Operation
	data object Octal : Operation
	data object BckSpace : Operation

	companion object {
		fun operate(display: Int, operation: Operation): Int {
			return when (operation) {
				is Append -> display * 10 + operation.number
				BckSpace -> if (display == 0) 0 else display / 10
				is ChangeUp -> display.toString()
					.replace(operation.fromNumber.digitToChar(), operation.toNumber.digitToChar())
					.toInt()

				is Divide -> display / operation.number
				is Multiply -> display * operation.number
				Octal -> display.toString(8).toInt()
			}
		}
	}
}


fun main() {

	fun buildResultsPart1(
		operations: List<Operation>,
		maxDepth: Int,
		currentDepth: Int = 0,
		currentValue: Int = 0,
		results: MutableSet<Int> = mutableSetOf(),
	): Set<Int> {
		if (currentDepth >= maxDepth) return results

		for (op in operations) {
			val next = Operation.operate(currentValue, op)
			if (next != 0) results.add(next)

			buildResultsPart1(
				operations = operations,
				currentDepth = currentDepth + 1,
				currentValue = next,
				maxDepth = maxDepth,
				results = results
			)
		}
		return results
	}


	fun part1(input: List<String>): Int {
		val operations = input.first()
			.split(" ")
			.map { op ->
				when (op) {
					"[bksp]" -> Operation.BckSpace
					"[oct]" -> Operation.Octal
					else -> {
						switcherRegex.find(op)?.let { match ->
							Operation.ChangeUp(
								match.groupValues[1].toInt(),
								match.groupValues[2].toInt()
							)
						} ?: dividePattern.find(op)?.let { match ->
							Operation.Divide(match.groupValues[1].toInt())
						} ?: multiplyPattern.find(op)?.let { match ->
							Operation.Multiply(match.groupValues[1].toInt())
						} ?: appendPatten.find(op)?.let { match ->
							Operation.Append(match.groupValues[1].toInt())
						} ?: throw IllegalStateException("Invalid operations: $op")
					}
				}
			}

		val uniqueResults = buildResultsPart1(operations, maxDepth = 3)
		return uniqueResults.sum()
	}

	fun buildResultsPart2(
		operations: List<Operation>,
		startValue: Int = 0,
		matcher: (Int) -> Boolean = { it != 0 },
		displayCorrect: (Int) -> Boolean = { it / 10_000 > 0 }
	): Set<Int> {
		val results = mutableSetOf<Int>()

		val visited = mutableSetOf<Int>()
		val queue = mutableListOf<Int>()

		visited.add(startValue)
		queue.add(startValue)

		while (queue.isNotEmpty()) {
			val current = queue.removeAt(0)
			if (!displayCorrect(current)) continue

			for (op in operations) {
				val next = Operation.operate(current, op)
				if (next in visited) continue

				visited.add(next)
				queue.add(next)
				if (displayCorrect(next) && matcher(next)) results.add(next)
			}
		}

		return results
	}

	fun part2(input: List<String>): Int {
		val operations = input.first()
			.split(" ")
			.map { op ->
				when (op) {
					"[bksp]" -> Operation.BckSpace
					"[oct]" -> Operation.Octal
					else -> {
						switcherRegex.find(op)?.let { match ->
							Operation.ChangeUp(
								match.groupValues[1].toInt(),
								match.groupValues[2].toInt()
							)
						} ?: dividePattern.find(op)?.let { match ->
							Operation.Divide(match.groupValues[1].toInt())
						} ?: multiplyPattern.find(op)?.let { match ->
							Operation.Multiply(match.groupValues[1].toInt())
						} ?: appendPatten.find(op)?.let { match ->
							Operation.Append(match.groupValues[1].toInt())
						} ?: throw IllegalStateException("Invalid operations: $op")
					}
				}
			}
		val uniqueResults = buildResultsPart2(
			operations = operations,
			displayCorrect = { it / 10_000 == 0 },
		)
		return uniqueResults.sum()
	}

	// Or read a large test input from the `src/Day01_test.txt` file:
	val testInput = readInput("Day05.test")

	check(part1(testInput) == 4268)
	check(part2(testInput) == 35332647)

	// Read the input from the `src/Day01.txt` file.
	val input = readInput("Day05")
	part1(input).println()
	part2(input).println()
}
