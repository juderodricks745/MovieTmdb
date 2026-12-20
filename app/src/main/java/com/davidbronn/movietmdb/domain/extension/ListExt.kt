package com.davidbronn.movietmdb.domain.extension

import com.davidbronn.movietmdb.domain.mapper.Mapper

fun <A, B> List<A>.mapItems(mapper: Mapper<A, B>, predicate: (A) -> Boolean): List<B> {
    return this.filter(predicate).map { mapper.map(it) }.toList()
}