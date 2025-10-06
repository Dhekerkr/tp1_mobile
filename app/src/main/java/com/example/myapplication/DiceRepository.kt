package com.example.myapplication

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlin.random.Random

class DiceRepository {
    fun generate(n: Int): Flow<Int> = flow {
        repeat(n) {
            emit(Random.nextInt(1, 7)) // 1..6
            delay(200)
        }
    }
}
