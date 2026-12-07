package com.example.reportaciudad.viewmodel

const val REPORTES_POR_PAGINA = 10

fun <T> List<T>.primerasPaginas(paginas: Int): List<T> = take(paginas * REPORTES_POR_PAGINA)
