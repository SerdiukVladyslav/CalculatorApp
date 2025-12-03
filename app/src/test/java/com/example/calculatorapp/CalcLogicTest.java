package com.example.calculatorapp;

import static org.junit.Assert.*;
import org.junit.Test;

public class CalcLogicTest {

    @Test
    public void testAddition() {
        assertEquals(7.0, CalcLogic.calculate(3, 4, "+"), 0.0001);
    }

    @Test
    public void testSubtraction() {
        assertEquals(1.0, CalcLogic.calculate(5, 4, "-"), 0.0001);
    }

    @Test
    public void testMultiplication() {
        assertEquals(20.0, CalcLogic.calculate(5, 4, "*"), 0.0001);
    }

    @Test
    public void testDivision() {
        assertEquals(2.5, CalcLogic.calculate(5, 2, "/"), 0.0001);
    }

    @Test
    public void testDivisionByZero() {
        assertEquals(0, CalcLogic.calculate(5, 0, "/"), 0.0001);
    }

    @Test
    public void testSqrt() {
        assertEquals(5.0, CalcLogic.sqrt(25), 0.0001);
    }

    @Test
    public void testToggleSign() {
        assertEquals("-5", CalcLogic.toggleSign("5"));
        assertEquals("7", CalcLogic.toggleSign("-7"));
    }

    @Test
    public void testBackspace() {
        assertEquals("12", CalcLogic.backspace("123"));
        assertEquals("", CalcLogic.backspace("1"));
    }
}
