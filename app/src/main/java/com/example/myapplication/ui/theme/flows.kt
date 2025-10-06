package com.example.myapplication.ui.theme

import androidx.activity.result.contract.ActivityResultContracts.PickVisualMedia.DefaultTab.AlbumsTab.value
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flattenConcat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.fold
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.takeWhile
import kotlinx.coroutines.flow.zip

suspend fun main(){
    /*val res = compute2().map{it*3}
        .filter { it % 2 == 0 }
        .fold(0) { acc, value ->
            acc + value}

        println(res)
    val zippedFlow: Flow<Pair<Char, Int>> = compute1().combine(compute2()) { char, int ->
        Pair(char, int)
    }

    zippedFlow.collect { pair ->
        println("Lettre: ${pair.first}, Valeur: ${pair.second}")
    }
    val res= compute2().take(3).collect({
    println(it)})

    val res1= compute2().takeWhile { it <= 5 }
        .collect({
            println(it)})

    val res2= compute2()
        println(compute2().first{it>7})

    val res = compute2()
    res.buffer(3).collect(
        {
            delay(500L)
            println("collecte de $it")
        }
    )*/

    val f1 =(1..3).asFlow()
    val f2=(4..6).asFlow()
    val fall = f1.onCompletion { emitAll(f2) }

    val fallbis= flowOf(f1,f2).flatMapConcat { it }

    fallbis.collect{
        println(it)
    }
}
/*fun compute1(): Flow<Char> {
    return flow {
        emit('a')
        delay(200L)
        emit('b')
        delay(200L)
        emit('c')
    }
}*/

/*fun compute2(): Flow<Int> {
    return flow {
        emit(1)
        println("Emission de 1")
        delay(200L)
        emit(2)
        println("Emission de 2")
        delay(200L)
        emit(3)
        println("Emission de 3")
        delay(200L)
        emit(4)
        println("Emission de 4")
        delay(200L)
        emit(5)
        println("Emission de 5")
        delay(200L)
        emit(6)
        println("Emission de 6")
        delay(200L)
        emit(7)
        println("Emission de 7")
        delay(200L)
        emit(8)
        println("Emission de 8")
        delay(200L)
        emit(9)
        println("Emission de 9")
        delay(200L)
        emit(10)
        println("Emission de 10")
    }
}*/




