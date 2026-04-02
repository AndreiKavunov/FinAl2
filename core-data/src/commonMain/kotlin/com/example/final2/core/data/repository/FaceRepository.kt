package com.example.final2.core.data.repository

interface FaceRepository {
    suspend fun getCount(): Int
    suspend fun incrementCount(): Int
    suspend fun decrementCount(): Int
}