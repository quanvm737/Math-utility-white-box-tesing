# Math Ultility

A simple Java utility library for calculating factorial values using Maven and Java 17.

## Overview

`MathUltility` provides a single static method to compute the factorial of a non-negative integer. The implementation supports values from `0` through `20` and returns a `long` result.

## Features

- Computes `n!` for `0 <= n <= 20`
- Validates input and throws `IllegalArgumentException` for invalid values
- Built with Java 17 and Maven

## Usage

```java
import com.giaolang.utility.core.MathUltility;

public class Main {
    public static void main(String[] args) {
        long factorialOfFive = MathUltility.getFactorial(5);
        System.out.println(factorialOfFive); // 120
    }
}
```

## Build and Test

Use Maven to compile and test the project:

```bash
mvn clean test
```

## Project Structure

- `pom.xml` - Maven project configuration
- `src/main/java` - Java source code
- `src/test/java` - Unit tests

## License

This project is licensed under the MIT License. See `LICENSE` for details.
