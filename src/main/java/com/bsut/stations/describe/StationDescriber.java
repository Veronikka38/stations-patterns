package com.bsut.stations.describe;

import com.bsut.stations.model.Station;
import com.bsut.stations.model.StationType;

/**
 * Краткое описание станции по её типу.
 * Сейчас — цепочка if. На этапе 4 заменим на Map.
 */
public class StationDescriber {

    public String describe(Station station) {
        if (station.getType() == StationType.PASSENGER) {
            return "Пассажирская станция: " + station.getName();
        } else if (station.getType() == StationType.FREIGHT) {
            return "Грузовая станция: " + station.getName();
        }
        return "Станция: " + station.getName();
    }
}