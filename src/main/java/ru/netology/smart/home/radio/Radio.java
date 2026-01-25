package ru.netology.smart.home.radio;

public class Radio {

    private int currentStation; // номер текущей радиостанции
    private int volumeLevel;    // громкость звука

    // Конструктор по умолчанию
    public Radio() {
        this.currentStation = 0;
        this.volumeLevel = 0;
    }

    // Переход на следующую станцию
    public void nextStation() {
        if (currentStation == 9) {
            currentStation = 0;
        } else {
            currentStation++;
        }
    }

    // Переход на предыдущую станцию
    public void prevStation() {
        if (currentStation == 0) {
            currentStation = 9;
        } else {
            currentStation--;
        }
    }

    // Установка станции напрямую
    public void setCurrentStation(int station) {
        if (station >= 0 && station <= 9) {
            currentStation = station;
        }
    }

    // Получить текущую станцию
    public int getCurrentStation() {
        return currentStation;
    }

    // Увеличить звук на 1
    public void increaseVolume() {
        if (volumeLevel < 100) {
            volumeLevel++;
        }
    }

    // Уменьшить звук на 1
    public void decreaseVolume() {
        if (volumeLevel > 0) {
            volumeLevel--;
        }
    }

    // Установить громкость напрямую
    public void setVolume(int level) {
        if (level >= 0 && level <= 100) {
            volumeLevel = level;
        }
    }

    // Получить текущую громкость
    public int getVolume() {
        return volumeLevel;
    }
}
