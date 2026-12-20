package com.davidbronn.movietmdb.domain.mapper

interface Mapper<T, E> {
    fun map(t: T): E
}