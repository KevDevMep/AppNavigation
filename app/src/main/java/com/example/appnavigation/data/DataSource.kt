package com.example.appnavigation.data

import com.example.appnavigation.model.Map
import com.example.appnavigation.R

class DataSource {
    fun loadMaps(): List<Map> {
        return listOf<Map>(
            Map(R.string.map1, R.drawable.ak_house),
            Map(R.string.map2, R.drawable.ak_sen),
            Map(R.string.map3, R.drawable.nc_house),
            Map(R.string.map4, R.drawable.nc_sen),
            Map(R.string.map5, R.drawable.ny_house),
            Map(R.string.map6, R.drawable.ny_sen),
            Map(R.string.map7, R.drawable.or_house),
            Map(R.string.map8, R.drawable.or_sen),
            Map(R.string.map9, R.drawable.mi_house),
            Map(R.string.map10, R.drawable.mi_sen),
            Map(R.string.map11, R.drawable.va_house),
            Map(R.string.map12, R.drawable.va_sen)
        )
    }
}