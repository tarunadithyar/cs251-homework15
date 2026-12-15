package edu.uwm.cs251;

import java.math.BigInteger;

/**
 * An immutable class representing rational numbers.
 * It can only represent rationals in which both the numerator and denominator
 * are 32 bit integers, and the denominator is positive.
 */
public final class Rational implements Comparable<Rational> {

    private final int den, num;

    // Data Structure invariant:
    // den must be positive and if num is zero, den must be 1.
    // If num is not zero, the gcd of |num| and den must be one.

    /**
     * Create the rational number n/1.
     * @param n integer value
     */
    public Rational(int n) {
        num = n;
        den = 1;
    }

    /**
     * Return the positive greatest common divisor of two integers.
     * If one or both arguments are zero, the result is the absolute value
     * of the nonzero argument. Since the positive value 2^63 cannot be
     * represented by a long, Long.MIN_VALUE is returned for that special case.
     * @param a first number
     * @param b second number
     * @return greatest common divisor
     */
    public static long gcd(long a, long b) {
        BigInteger x = BigInteger.valueOf(a).abs();
        BigInteger y = BigInteger.valueOf(b).abs();
        BigInteger result = x.gcd(y);
        return result.longValue();
    }

    /**
     * Create the representation of m/n as a rational number.
     * @param m numerator
     * @param n denominator, must not be zero
     * @throws ArithmeticException if m/n cannot be represented with int fields
     * and a positive denominator
     */
    public Rational(int m, int n) {
        this((long) m, (long) n);
    }

    /**
     * Internal constructor that reduces a fraction and checks its range.
     * @param m numerator
     * @param n denominator
     * @throws ArithmeticException if the rational cannot be represented
     */
    private Rational(long m, long n) {
        if (n == 0) {
            throw new ArithmeticException("Denominator cannot be zero");
        }

        BigInteger numerator = BigInteger.valueOf(m);
        BigInteger denominator = BigInteger.valueOf(n);

        if (denominator.signum() < 0) {
            numerator = numerator.negate();
            denominator = denominator.negate();
        }

        BigInteger divisor = numerator.abs().gcd(denominator);
        numerator = numerator.divide(divisor);
        denominator = denominator.divide(divisor);

        if (numerator.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) < 0
                || numerator.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) > 0
                || denominator.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) > 0) {
            throw new ArithmeticException("Rational cannot be represented by ints");
        }

        num = numerator.intValue();
        den = denominator.intValue();
    }

    /** The rational number zero. */
    public static final Rational ZERO = new Rational(0, 1);
    /** The rational number one. */
    public static final Rational ONE = new Rational(1, 1);
    /** The rational number two. */
    public static final Rational TWO = new Rational(2, 1);
    /** The rational number one-half. */
    public static final Rational HALF = new Rational(1, 2);

    /**
     * Return the rational as a string in numerator/denominator form.
     * @return fraction string
     */
    @Override
    public String toString() {
        return num + "/" + den;
    }

    /**
     * Return the rational represented by a string of the form m/n.
     * @param s string to parse, must not be null
     * @return rational described by the string
     * @throws IllegalArgumentException if there is no slash or the denominator is zero
     * @throws NumberFormatException if either part is not a valid integer
     * @throws ArithmeticException if the rational cannot be represented
     */
    public static Rational fromString(String s) {
        int slash = s.indexOf('/');
        if (slash < 0) {
            throw new IllegalArgumentException("Missing slash");
        }

        int m = Integer.parseInt(s.substring(0, slash));
        int n = Integer.parseInt(s.substring(slash + 1));
        if (n == 0) {
        	throw new ArithmeticException("Denominator cannot be zero");
        }
        return new Rational(m, n);
    }

    /**
     * Convert this rational to its closest double approximation.
     * @return the closest double approximation
     */
    public double asDouble() {
        return (double) num / den;
    }

    /**
     * Determine whether another object represents the same rational number.
     * @param x object to compare
     * @return true if x is an equal rational number
     */
    @Override
    public boolean equals(Object x) {
        if (this == x) {
            return true;
        }
        if (!(x instanceof Rational)) {
            return false;
        }
        Rational other = (Rational) x;
        return num == other.num && den == other.den;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(asDouble());
    }

    /**
     * Compare this rational with another rational.
     * @param r rational to compare with
     * @return negative, zero, or positive according to the comparison
     */
    @Override
    public int compareTo(Rational r) {
        long left = (long) num * r.den;
        long right = (long) r.num * den;
        return Long.compare(left, right);
    }

    /**
     * Return the sum of this rational and the argument.
     * @param r rational to add, must not be null
     * @return the sum
     * @throws ArithmeticException if the result cannot be represented
     */
    public Rational add(Rational r) {
        long m = (long) num * r.den + (long) r.num * den;
        long n = (long) den * r.den;
        return new Rational(m, n);
    }

    /**
     * Return the arithmetic negation of this rational.
     * @return the negative of this rational
     * @throws ArithmeticException if the result cannot be represented
     */
    public Rational neg() {
        return new Rational(-(long) num, den);
    }

    /**
     * Return the product of this rational and the argument.
     * @param r rational to multiply, must not be null
     * @return the product
     * @throws ArithmeticException if the result cannot be represented
     */
    public Rational mul(Rational r) {
        long m = (long) num * r.num;
        long n = (long) den * r.den;
        return new Rational(m, n);
    }

    /**
     * Return the multiplicative inverse of this rational.
     * @return the inverse
     * @throws ArithmeticException if this rational is zero or the inverse
     * cannot be represented
     */
    public Rational inv() {
        return new Rational(den, num);
    }
}
