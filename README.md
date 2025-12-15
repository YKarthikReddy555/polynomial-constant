
# Polynomial Constant Finder

This project computes the **constant term (c)** of a polynomial using roots provided in **JSON format**.  
Each root’s value is encoded in a different number base and must be decoded before computation.

The solution uses **Lagrange Interpolation** and supports **very large numbers** using `BigInteger`.


## Problem Statement

- Roots of a polynomial are provided in a JSON file.
- Each root contains:
  - `x` → the key of the JSON object
  - `y` → an encoded value with a given base
- The constant term `c` of the polynomial is required.

### Constraints
- `n` → total roots given
- `k` → minimum roots needed  
  (`k = m + 1`, where `m` is the degree of the polynomial)
- Only the **first `k` roots** must be used.



## Approach

1. Read input from a JSON file
2. Decode `y` values using the given base
3. Select the first `k` roots
4. Apply **Lagrange Interpolation**
5. Evaluate the polynomial at `x = 0` to obtain the constant term `c`



## Technologies Used

- Java
- `json-simple` library for JSON parsing
- `BigInteger` and `BigDecimal` for large number handling

---

## Project Structure
polynomial-constant/
├── PolynomialConstant.java
├── input.json
├── json-simple-1.1.1.jar
└── README.md

## Compile

javac -cp .;json-simple-1.1.1.jar PolynomialConstant.java

What this means:
javac → Java compiler
-cp → classpath
. → current folder
json-simple-1.1.1.jar → JSON library
PolynomialConstant.java → source file


## Run
java -cp .;json-simple-1.1.1.jar PolynomialConstant
