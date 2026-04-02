package com.example.final2.core.data.repository

class FaceRepositoryImpl : FaceRepository {
    private var count = 0

    override suspend fun getCount(): Int {
        kotlinx.coroutines.delay(500)
        return count
    }

    override suspend fun incrementCount(): Int {
        kotlinx.coroutines.delay(500)
        count++
        return count
    }

    override suspend fun decrementCount(): Int {
        kotlinx.coroutines.delay(500)
        count--
        return count
    }
}