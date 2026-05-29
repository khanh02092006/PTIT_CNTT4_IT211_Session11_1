package org.example.bai1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    @DisplayName("Cân nặng 1kg, khoảng cách 5km")
    void testWeight1kg_Distance5km() {
        assertThat(calculator.calculateFee(1.0, 5.0)).isEqualTo(50000.0);
    }

    @Test
    @DisplayName("Cân nặng 3kg, khoảng cách 30km")
    void testWeight3kg_Distance30km() {
        assertThat(calculator.calculateFee(3.0, 30.0)).isEqualTo(170000.0);
    }

    @Test
    @DisplayName("Cân nặng 1.5kg, khoảng cách 60km")
    void testWeight1_5kg_Distance60km() {
        assertThat(calculator.calculateFee(1.5, 60.0)).isEqualTo(260000.0);
    }

    @Test
    @DisplayName("Cân nặng 2.3kg, khoảng cách 100km")
    void testWeight2_3kg_Distance100km() {
        assertThat(calculator.calculateFee(2.3, 100.0)).isEqualTo(430000.0);
    }

    @Test
    @DisplayName("Khoảng cách đúng 10km")
    void testDistanceExactly10km() {
        assertThat(calculator.calculateFee(1.0, 10.0)).isEqualTo(50000.0);
    }

    @Test
    @DisplayName("Khoảng cách đúng 50km")
    void testDistanceExactly50km() {
        assertThat(calculator.calculateFee(1.0, 50.0)).isEqualTo(210000.0);
    }

    @Test
    @DisplayName("Cân nặng <= 0 ném exception")
    void testInvalidWeight() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10.0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    @DisplayName("Khoảng cách <= 0 ném exception")
    void testInvalidDistance() {
        assertThatThrownBy(() -> calculator.calculateFee(1.0, -5.0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}
