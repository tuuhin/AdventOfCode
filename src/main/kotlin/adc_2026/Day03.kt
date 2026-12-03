package adc_2026

import adc_2025.println
import adc_2025.readInput
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {

	val chr = '#'

	suspend fun part1(input: List<String>): Int = coroutineScope {
		val maxHeight = input.size

		val positions = buildList {
			for ((yIdx, string) in input.withIndex()) {
				currentCoroutineContext().ensureActive()
				for ((xIdx, ch) in string.withIndex()) {
					currentCoroutineContext().ensureActive()
					if (ch == '#') add(xIdx to yIdx)
				}
			}
		}

		val operations = buildList {
			positions.forEach { (xIdx, yIdx) ->
				val a = async {
					var counter = 0
					var nextX = xIdx
					while (true) {
						currentCoroutineContext().ensureActive()
						val nextIdx = input[yIdx].indexOf(chr, nextX + 1)
						if (nextIdx == -1) break

						nextX = nextIdx
						val distance = nextIdx - xIdx
						if (yIdx + distance >= maxHeight) continue

						val sqaure = arrayOf(
							input[yIdx + distance][nextIdx],
							input[yIdx + distance][xIdx]
						).all { it == chr }

						if (sqaure) counter++
					}
					counter
				}
				add(a)
			}
		}
		return@coroutineScope operations.awaitAll().sum()
	}

	suspend fun part2(input: List<String>): Int = coroutineScope {
		val maxHeight = input.size
		val maxWidth = input.first().length

		val positions = buildList {
			for ((yIdx, string) in input.withIndex()) {
				currentCoroutineContext().ensureActive()
				for ((xIdx, ch) in string.withIndex()) {
					currentCoroutineContext().ensureActive()
					if (ch == '#') add(xIdx to yIdx)
				}
			}
		}


		val operations = buildList {
			positions.forEach { (xIdx, yIdx) ->
				val a = async {
					var straightCounter = 0

					// phase 1
					var nextX = xIdx
					while (true) {
						currentCoroutineContext().ensureActive()
						val nextIdx = input[yIdx].indexOf(chr, nextX + 1)
						if (nextIdx == -1) break

						nextX = nextIdx
						val distance = nextIdx - xIdx
						if (yIdx + distance >= maxHeight) continue

						// case 1
						val square = arrayOf(
							input[yIdx + distance][nextIdx],
							input[yIdx + distance][xIdx]
						).all { it == chr }

						if (square) straightCounter++
					}

					// phase 2
					val probableNeighbours =
						positions.filter { (xNidx, yNidx) -> xNidx > xIdx && yNidx > yIdx }
					if (probableNeighbours.isEmpty()) return@async straightCounter

					var sideCounter = 0
					for ((xNidx, yNidx) in probableNeighbours) {
						currentCoroutineContext().ensureActive()

						val distanceX = xNidx - xIdx
						val distanceY = yNidx - yIdx

						if (yNidx + distanceX !in 0..<maxHeight || xNidx - distanceY !in 0..<maxWidth) continue
						if (yIdx + distanceX !in 0..<maxHeight || xIdx - distanceY !in 0..<maxWidth) continue


						val rotatedSquare = arrayOf(
							input[yNidx + distanceX][xNidx - distanceY],
							input[yIdx + distanceX][xIdx - distanceY]
						)
							.all { it == chr }
						if (rotatedSquare) sideCounter++
					}
					straightCounter + sideCounter
				}
				add(a)
			}
		}
		val result = operations.awaitAll()
		return@coroutineScope result.sum()
	}

	// Or read a large test input from the `src/Day01_test.txt` file:
	val testInput = readInput("Day03.test")
//	check(part1(testInput) == 2)
//	check(part2(testInput) == 196)

	// Read the input from the `src/Day01.txt` file.
	val input = readInput("Day03")
	part1(input).println()
	part2(input).println()
}
