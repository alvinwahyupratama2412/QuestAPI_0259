package com.au.pertemuan11.uicontroller.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.au.pertemuan11.repositori.RepositoryDataSiswa

class EditViewModel(savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa): ViewModel() {

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set


}