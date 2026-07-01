package com.giaolang.utility.core;

public class MathUltility {
    //hàm tính n! = 1.2.3.4.5....n
    //ko có giai thừa âm
    //0! = 1; 1!=1; ......
    //20! = 18 con số 0 ` vừa đủ long
    //21! mình thua vì long ko chứa nổi ?
    public static long getFactorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Invalid age");
        }
        if (n == 0) {
            return 1;
        }
        long result = 1;// biến nhân dần, tích luỹ, heo đất
        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }
}
