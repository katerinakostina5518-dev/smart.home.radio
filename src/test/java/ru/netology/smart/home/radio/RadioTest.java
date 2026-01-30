package ru.netology.smart.home.radio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RadioTest {

    @Test
    void shouldCreateDefaultStations() {
        Radio radio = new Radio();

        assertEquals(9, radio.getMaxStation());
    }

    @Test
    void shouldCreateCustomStations() {
        Radio radio = new Radio(5);

        assertEquals(4, radio.getMaxStation());
    }

    @Test
    void shouldCreateMinStationsFallback() {
        Radio radio = new Radio(0);

        assertEquals(9, radio.getMaxStation());
    }

    @Test
    void shouldSetStationValidCustom() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(3);

        assertEquals(3, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationBelowMin() {
        Radio radio = new Radio();
        radio.setCurrentStation(-1);

        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationAboveMaxCustom() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(5);

        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldNextFromMiddleCustom() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(2);
        radio.next();

        assertEquals(3, radio.getCurrentStation());
    }

    @Test
    void shouldNextFromMaxCustom() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(4);
        radio.next();

        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldPrevFromMiddleCustom() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(2);
        radio.prev();

        assertEquals(1, radio.getCurrentStation());
    }

    @Test
    void shouldPrevFromMinCustom() {
        Radio radio = new Radio(5);
        radio.setCurrentStation(0);
        radio.prev();

        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void shouldIncreaseVolumeMiddle() {
        Radio radio = new Radio();
        radio.increaseVolume();

        assertEquals(1, radio.getCurrentVolume());
    }

    @Test
    void shouldNotIncreaseVolumeMax() {
        Radio radio = new Radio();
        for (int i = 0; i < 100; i++) {
            radio.increaseVolume();
        }
        radio.increaseVolume();
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void shouldDecreaseVolumeMiddle() {
        Radio radio = new Radio();
        radio.increaseVolume();
        radio.decreaseVolume();

        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldNotDecreaseVolumeMin() {
        Radio radio = new Radio();
        radio.decreaseVolume();

        assertEquals(0, radio.getCurrentVolume());
    }
}