package com.au.pertemuan11.uicontroller.viewmodel

sealed interface StatusUIDetail{
    data class Success(val satuSiswa: DetailSiswa) : StatusUIDetail

    object  Error : StatusUIDetail

    object Loading : StatusUIDetail
}