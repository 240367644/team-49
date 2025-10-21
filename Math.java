package Math;

public class Math {
	/*************************************
	 Developer: Kyle Lieu
	 University ID: 240367644
	 Function: This function takes two integer inputs,
	 the first being the base and the second being the coefficient,
	 then returns a number (the first input raised by the second)
	 *************************************/
	public static int Power(int a, int b) {
		int Result = a^b;
		
		return Result;
	}
	
	/*************************************
	 Developer: Kyle Lieu
	 University ID: 240367644
	 Function: This function takes two  integer inputs, 
	 divides the first by the second, 
	 then returns the remainder.
	 *************************************/
	
	public static int Mod(int a, int b){
        
		int Remainder = a%b;
		
		return Remainder;
	}	

	/*************************************
	 Developer: Ming Hay Wu
	 University ID: 240072047
	 Function: This function takes two  integer inputs, 
	 multiplies them against eachother, then returns
	 the result.
	 *************************************/

	public static int Mult (int num1, int numb2) {

		int result = num1 * num2;

		return result;

	}

		/*************************************
	 Developer: Ming Hay Wu
	 University ID: 240072047
	 Function: This function takes two  integer inputs, 
	 multiplies them against eachother, then returns
	 the result.
	 *************************************/

	public static int Max (int num1, int num2) {

		if (num1 > num2) {
			return num1;

			else {
				return num2;
			}
		}
		

	}
}

