package com.splash.livecodingtemplate.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.splash.livecodingtemplate.data.repository.PropRepository
import com.splash.livecodingtemplate.ui.model.PropsUiModel
import com.splash.livecodingtemplate.ui.model.toUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PropsViewModel @Inject constructor(
    private val propsRepository: PropRepository
) : ViewModel() {

    private val _state = MutableStateFlow<PropsUiModel>(PropsUiModel.Loading)
    val state = _state.asStateFlow()

    init {
//        loadData()
    }

    private fun loadData() {
        _state.value = PropsUiModel.Loading

        viewModelScope.launch {
            val response = propsRepository.listProps()

            if (response.isSuccessful) {
                _state.value = PropsUiModel.Content(
                    props = response.body()?.data?.map { it.toUiModel() } ?: emptyList()
                )
            } else {
                _state.value = PropsUiModel.Error
            }
        }
    }
}
