package ru.netology.stats;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceTest {
    StatsService service = new StatsService();
    int[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    void shouldCalculateSum() {
        Assertions.assertEquals(180, service.calculateSum(sales));
    }

    @Test
    void shouldCalculateAverage() {
        Assertions.assertEquals(15.0, service.calculateAverage(sales));
    }

    @Test
    void shouldCalculateMaxMonth() {
        Assertions.assertEquals(8, service.calculateMaxMonth(sales));
    }

    @Test
    void shouldCalculateMinMonth() {
        Assertions.assertEquals(9, service.calculateMinMonth(sales));
    }

    @Test
    void shouldCalculateMonthsBelowAverage() {
        Assertions.assertEquals(5, service.calculateMonthsBelowAverage(sales));
    }

    @Test
    void shouldCalculateMonthsAboveAverage() {
        Assertions.assertEquals(5, service.calculateMonthsAboveAverage(sales));
    }
}