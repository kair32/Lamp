package su.aks.lamp.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import su.aks.lamp.db.LampDatabaseHolder

@HiltViewModel
internal class HomeViewModel @Inject constructor(
    private val lampDatabase: LampDatabaseHolder
) : ViewModel() {
    val rooms = Pager(
        config = PagingConfig(
            pageSize = 15,
            maxSize = 45
        )
    ) {
        lampDatabase.loadRoomsWithCounterLamp()
    }.flow.cachedIn(viewModelScope)

}