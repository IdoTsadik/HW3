package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] pol;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		pol = new double[1];
		pol[0] = 0;
		
		
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		pol = new double[coefficients.length];
		for (int i=0; i < coefficients.length; i++)
		{
			pol[i] = coefficients[i];
		}


	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		
		for (int i = pol.length -1; i>=0; i--)
		{
			if (pol[i] != 0)
			{
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {

		if (n >= pol.length)
		{
			return 0.0;
		}

		return pol[n];


	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {

		if (n >= pol.length)
		{
			double[] new_arr =  new double[n + 1];

			for (int i=0; i < pol.length; i++)
			{
				new_arr[i] = pol[i];
			}
			new_arr[n] = c;
			pol = new_arr;
		}

		else
		{
			pol[n] = c;

		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int max = Math.max(getDegree(), polynomial.getDegree()) + 1;
		double[] new_pol = new double[max];


		for (int i=0; i < max; i++)
		{
			new_pol[i] = getCoefficient(i) + polynomial.getCoefficient(i);
		}
		Polynomial return_pol =  new Polynomial(new_pol);
		return return_pol;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] new_arr = new double[pol.length];
		for (int i=0; i< pol.length; i++)
		{
			new_arr[i] = a * pol[i];
		}
		Polynomial new_pol = new Polynomial(new_arr);
		return new_pol;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0;
		for (int i=0; i < pol.length; i++)
		{
			sum += pol[i] * Math.pow(x, i);
		}
		return sum;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (pol.length ==1)
		{
			return new Polynomial();
		}
		double[] der_arr = new double[pol.length -1];

		for (int i=0; i < der_arr.length; i++)
		{
			der_arr[i] = pol[i+1] * (i+1);
		}
		Polynomial der = new Polynomial(der_arr);
		return der;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first_der = getFirstDerivation();
		if (first_der.computePolynomial(x)==0)
		{
			Polynomial second_der = first_der.getFirstDerivation();
			if (second_der.computePolynomial(x) != 0 )
			{
				return  true;
			}
		}
			return false;
	}
}
