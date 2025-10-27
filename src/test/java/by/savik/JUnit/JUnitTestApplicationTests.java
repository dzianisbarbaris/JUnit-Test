package by.savik.JUnit;

import by.savik.JUnit.model.Calculator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class JUnitTestApplicationTests {
    private static Calculator calculator;

    @BeforeAll //чтобы запустился перед всеми методами @Test
    static void setUp() {
        calculator = new Calculator();
        System.out.println("Создан калькулятор");
    }

    //@BeforeEach - будет запускаться перед каждым тестом
    //@AfterEach - будет запускаться после каждого теста


    @Test
    @DisplayName("Проверка сложения")
    //@Disabled - отключает тест
    void testAdd() {
        Calculator calculator = new Calculator();
        int result = calculator.add(2, 3);
        assertEquals(5, result);
    }

    @Test
    @DisplayName("Проверка вычитания")
    void testSubtract() {
        Calculator calculator = new Calculator();
        int result = calculator.subtract(3, 2);
        assertEquals(1, result);
    }

    @Test
    @DisplayName("Проверка умножения")
    void testMultiply() {
        Calculator calculator = new Calculator();
        int result = calculator.multiply(2, 3);
        assertEquals(6, result);
    }


    @Test
    @DisplayName("Проверка деления")
    void testDivide() {
        Calculator calculator = new Calculator();
        int result = calculator.divide(6, 3);
        assertEquals(2, result);
        assertThrows(ArithmeticException.class, () -> calculator.divide(6, 0),
                "Деление на ноль должно вызвать исключение");
    }

    @Test
    @DisplayName("Проверка что число положительное")
    void testIsPositive() {
        Calculator calculator = new Calculator();
        assertTrue(calculator.isPositive(5));
        assertFalse(calculator.isPositive(-2));
        assertFalse(calculator.isPositive(0));
    }

    @Test
    @DisplayName("Проверяем что число чётное")
    void testOdd() {
        assertTrue(calculator.isOdd(6));
        assertFalse(calculator.isOdd(5));
        assertTrue(calculator.isOdd(0));
    }


}
