package com.giaolang.utility;

import com.giaolang.utility.core.MathUltility;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //test trâu bò bằng tay, dùng sức - manual test
        //xem xem 5! có bằng 120 hay ko ==> testcase
        //expected

        int n = 5;
        long expected = 120;
        long actual = MathUltility.getFactorial(n);
        System.out.println("Expected: " + expected + " vs Actual: " + actual);
        //dùng mắt tự kết luận xem có pass hay chưa
    }
}