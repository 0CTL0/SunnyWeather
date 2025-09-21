package com.sunnyweather.android.ui.place

import androidx.lifecycle.*
import com.sunnyweather.android.logic.Repository
import com.sunnyweather.android.logic.model.Place
import androidx.lifecycle.Transformations


class PlaceViewModel : ViewModel() {

    private val searchLiveData = MutableLiveData<String>()

    val placeList = ArrayList<Place>()

    val placeLiveData = Transformations.switchMap(searchLiveData) {
        query -> Repository.searchPlaces(query)
    }

    //  新写法，直接对 LiveData 调用扩展函数
//    val placeLiveData = searchLiveData.map {
//        query -> Repository.searchPlaces(query)
//    }

    fun searchPlaces(query: String) {
        searchLiveData.value = query
    }

}