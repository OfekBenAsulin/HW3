package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;
	private int degree;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[]{0.0};
		degree = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		for(int i = coefficients.length - 1; i >= 0; i--) {
			if(coefficients[i] != 0) {
				degree = i;
				this.coefficients = new double[i+1];
				System.arraycopy(coefficients, 0, this.coefficients, 0, i+1);
				break;
			}
		}
		if(this.coefficients == null) {
			this.coefficients = new double[]{0.0};
			degree = 0;
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if(n <= degree) {
			return coefficients[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if(n > degree) {
			if(c == 0.0) {
				return;
			}
			double[] newCoefficients = new double[n+1];
			System.arraycopy(coefficients, 0, newCoefficients, 0, coefficients.length);
			coefficients = newCoefficients;
			coefficients[n] = c;
			degree = n;
		}
		else{
			coefficients[n] = c;
			if(n == degree && c == 0.0) {
				while(degree > 0 && coefficients[degree] == 0.0) {
					degree--;
				}
				double[] newCoefficients = new double[degree+1];
				System.arraycopy(coefficients, 0, newCoefficients, 0, degree+1);
				coefficients = newCoefficients;
			}
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxdeg = Math.max(this.getDegree(), polynomial.getDegree());
		double[] newCoefficients = new double[maxdeg + 1];
		for(int i = 0; i <= maxdeg; i++) {// while max deg < this and poly deg sum, when it exceeds maxdeg it return 0 so sum works
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(newCoefficients);// constructor trims 0s anyways so no need to handle again
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] newCoefficients = new double[degree + 1];
		for(int i = 0; i <= degree; i++) {
			newCoefficients[i] = coefficients[i] * a;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for(int i = degree; i >= 0; i--) {
			result = result * x + coefficients[i];// for each iter, load the coefficient and multiply the result by x, so it builds the polynomial in reverse order
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (degree == 0) {
			return new Polynomial();
		}
		double[] newCoefficients = new double[degree];
		for(int i = 1; i <= degree; i++) {
			newCoefficients[i-1] = coefficients[i] * i;
		}
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivation = this.getFirstDerivation();
		Polynomial secondDerivation = firstDerivation.getFirstDerivation();
		return firstDerivation.computePolynomial(x) == 0 && secondDerivation.computePolynomial(x) != 0;
	}
}
