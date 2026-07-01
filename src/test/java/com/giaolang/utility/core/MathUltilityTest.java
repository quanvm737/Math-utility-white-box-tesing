package com.giaolang.utility.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MathUltilityTest {

    //class này sinh ra chỉ để chứa đoạn code đi kiểm thử các
    //hàm, các class code chính ủa chúng ta
    //code này ko phải là code app, ko phải làm app
    //mà là code để test code khác
    //code này được gọi là test script
    //thường ta sài cái thư viện bên ngoài trợ giúp test code chihs
    //java: JUnit, TestNG
    //JS: Mocha, Jest
    //C#: NUnit, xUnit

    //xài JUNIT
    @Test
    public void verifyFactorialGivenRightArg5ReturnWell120(){
        assertEquals(120, MathUltility.getFactorial(5));
    }
    @Test
    public void verifyFactorialGivenRightArg5ReturnWell720(){
        assertEquals(720, MathUltility.getFactorial(6));
    }
    @Test
    public void verifyFactorialGivenRightArg5ReturnWell1(){
        assertEquals(1, MathUltility.getFactorial(0));
    }

    @Test
    public void verifyFactorialGivenRightArg5ReturnWell5040(){
        assertEquals(5040, MathUltility.getFactorial(7));
    }
    //TDD: TEST-DRIVEN DEVELOPMENT
}