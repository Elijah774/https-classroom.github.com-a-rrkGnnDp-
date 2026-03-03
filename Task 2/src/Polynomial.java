public class Polynomial
{

    //My coding style: I try to add a comment for every line to show that I do understand.
    //I EXPLAIN WHILE I AM CODING....
    double[] coefficientDegree;
    Polynomial(double[] doubles)
    {
        coefficientDegree =new double[doubles.length];
        for (int i = 0; i < doubles.length; i++) {
            coefficientDegree[i] = doubles[i];
        }
    }


    public void setCoefficientDegree(int position, double value)
    {
        if(position > coefficientDegree.length -1)
        {
            //Now if the degree entered by the user is greater than the Length -1 of the array, increase the length of the array.
            double temporaryArray[] = coefficientDegree;//I am temporarily storing the OG array to temporaryArray, so I do not lose track of it.
            coefficientDegree = new double[position+1];//I then increase the size of coefficientDegree,the value of "position + 1".

            //After doing all oof this, I have to copy the value from original array(coefficientDegree) to the "new" coefficientDegree. So that is why I temporarily stored it in the temporaryArray[].
            for (int i = 0; i < temporaryArray.length; i++) {//I have to use the temporaryArrayLength since it holds the original length. Note that now coefficientDegree is a "new" Array
               coefficientDegree[i] = temporaryArray[i];
            }
        }
        coefficientDegree[position] = value;//I still haev to put in the coefficient.
    }
    public double getCoefficientDegree(int position)
    {
        while( position < 0 || position >= coefficientDegree.length)//If the entered position is negative & greater than the number of degrees.
        {
            System.out.println("The coefficient at " +position+" is not available");

            return -1;
        }

        return coefficientDegree[position];//This return the coefficient the user is requesting.
    }

    public Polynomial add(Polynomial polynomial)//The method must return a polynomial since I am adding two polynomials.
    {
        Polynomial result = new Polynomial(new double[]{0});//Create an instance of the polynomial to store result.
        int first = this.coefficientDegree.length;//This finds will find the length of the current polynomial.
        int second = polynomial.coefficientDegree.length;//Which finds the lenght of the "polynomial"
        int length = Math.min(first,second);// W are adding matching powers that exist in both polynomials, now the smaller length prevents array index errors.
        int i;//This value has to be reused in the follwing sections of the method,

        for (i = 0; i< length; i++) {
            result.setCoefficientDegree(i,coefficientDegree[i] + polynomial.coefficientDegree[i]);
        }

        while(i < first)//I fhte current polynomial is longer than 'polynomial', then this method will copy the remaining 'leftover' coefficients directly into result
        {
            result.setCoefficientDegree(i,this.coefficientDegree[i]);
            i++;
        }
        while(i < second)//Same thing here...
        {
            result.setCoefficientDegree(i,polynomial.coefficientDegree[i]);
            i++;
        }

        return result;
    }
    public double evaluate(double value)
    {
        double sum = 0;

        for (int i = 0; i < coefficientDegree.length; i++) {
            sum += coefficientDegree[i] * Math.pow(value,i);
        }
        return sum;
    }
    public Polynomial derivative()
    {
        int degreeCoeff = coefficientDegree.length;
        //If hte polynomial is constant, derivative is 0

        if(degreeCoeff==1)
        {
            return new Polynomial(new double[]{0});
        }
        //create array for derivative coefficients (length-1)
        double[] derivCoeffs = new double[degreeCoeff-1];

        //Compute derivative
        for (int i = 1; i < degreeCoeff; i++) {
            derivCoeffs[i-1] = coefficientDegree[i] * i;
        }


        return new Polynomial(derivCoeffs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int degree = coefficientDegree.length - 1;

        for (int i = degree; i >= 0; i--) {
            double coeff = coefficientDegree[i];

            // Skip zero coefficients
            if (coeff == 0) continue;

            // Add + or - sign
            if (sb.length() > 0) {
                sb.append(coeff > 0 ? " + " : " - ");
            } else if (coeff < 0) {
                sb.append("-");
            }

            // Add coefficient (absolute value)
            double absCoeff = Math.abs(coeff);
            if (!(absCoeff == 1 && i != 0)) { // skip 1 for non-constant terms
                sb.append(absCoeff);
            }

            // Add variable and exponent
            if (i >= 1) sb.append("x");
            if (i > 1) sb.append("^").append(i);
        }

        // If all coefficients were zero
        if (sb.length() == 0) return "0";

        return sb.toString();
    }
}
