package ru.netology.smart.home.radio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RadioTest {

    private Radio radio;

    @BeforeEach
    void setup() {
        radio = new Radio();
    }

    // Тест на переключение на следующую станцию
    @Test
    void shouldSwitchToNextStation() {
        radio.setCurrentStation(5);
        radio.nextStation();
        assertEquals(6, radio.getCurrentStation());
    }

    // Тест на смену на последнюю станцию при переходе с 9-й
    @Test
    void shouldLoopBackFromLastStation() {
        radio.setCurrentStation(9);
        radio.nextStation();
        assertEquals(0, radio.getCurrentStation());
    }

    // Тест на возврат к началу при нажатии prev на первой станции
    @Test
    void shouldLoopBackFromFirstStation() {
        radio.setCurrentStation(0);
        radio.prevStation();
        assertEquals(9, radio.getCurrentStation());
    }

    // Тест на нормальное переключение назад
    @Test
    void shouldSwitchToPreviousStation() {
        radio.setCurrentStation(5);
        radio.prevStation();
        assertEquals(4, radio.getCurrentStation());
    }

    // Тест на увеличение громкости
    @Test
    void shouldIncreaseVolume() {
        radio.setVolume(50);
        radio.increaseVolume();
        assertEquals(51, radio.getVolume());
    }

    // Тест на невозможность увеличить громкость свыше 100%
    @Test
    void shouldNotExceedMaxVolume() {
        radio.setVolume(100);
        radio.increaseVolume();
        assertEquals(100, radio.getVolume());
    }

    // Тест на уменьшение громкости
    @Test
    void shouldDecreaseVolume() {
        radio.setVolume(50);
        radio.decreaseVolume();
        assertEquals(49, radio.getVolume());
    }

    // Тест на невозможность уменьшить громкость ниже 0%
    @Test
    void shouldNotGoBelowMinVolume() {
        radio.setVolume(0);
        radio.decreaseVolume();
        assertEquals(0, radio.getVolume());
    }

    // Тест установки станции напрямую
    @Test
    void shouldSetStationDirectly() {
        radio.setCurrentStation(7);
        assertEquals(7, radio.getCurrentStation());
    }

    // Тест невозможности установки недопустимой станции
    @Test
    void shouldRejectInvalidStations() {
        radio.setCurrentStation(-1);
        assertEquals(0, radio.getCurrentStation()); // станция осталась та же
        radio.setCurrentStation(10);
        assertEquals(0, radio.getCurrentStation()); // станция осталась та же
    }

    // Тест прямой установки громкости
    @Test
    void shouldSetVolumeDirectly() {
        radio.setVolume(75);
        assertEquals(75, radio.getVolume());
    }

    // Тест блокировки установки недопустимой громкости
    @Test
    void shouldBlockInvalidVolumes() {
        radio.setVolume(-1);
        assertEquals(0, radio.getVolume()); // громкость осталась та же
        radio.setVolume(101);
        assertEquals(0, radio.getVolume()); // громкость осталась та же
    }
}