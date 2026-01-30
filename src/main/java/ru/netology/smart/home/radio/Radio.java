package ru.netology.smart.home.radio;

public class Radio {
    private int currentStation; // номер текущей радиостанции
    private int volumeLevel;// громкость звука
    private int maxStations;

    public Radio() {
        this(10);
    }

    public Radio(int stationsCount) {
        if (stationsCount <= 0) {
            stationsCount = 10;
        }
        this.maxStations = stationsCount - 1;
    }

    public int getCurrentStation() {
        return currentStation;
    }

    public void setCurrentStation(int station) {
        if (station >= 0 && station <= maxStations) {
            this.currentStation = station;
        }
    }

    public void next() {
        if (currentStation == maxStations) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    public void prev() {
        if (currentStation == 0) {
            currentStation = maxStations;
        } else {
            currentStation--;
        }
    }

    public int getCurrentVolume() {
        return volumeLevel;
    }

    public void increaseVolume() {
        if (volumeLevel < 100) {
            volumeLevel++;
        }
    }

    public void decreaseVolume() {
        if (volumeLevel > 0) {
            volumeLevel--;
        }
    }

    public int getMaxStation() {
        return maxStations;
    }
}
