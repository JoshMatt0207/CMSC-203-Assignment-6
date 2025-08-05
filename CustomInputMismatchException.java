package cmsc203_Assignment6;

import java.util.InputMismatchException;

//Custom exception class for input mismatches
public class CustomInputMismatchException extends InputMismatchException{
	private static final long serialVersionUID=1L;
	public CustomInputMismatchException(){
		super("Invalid Input Type. Please enter a valid number");
	}
	public CustomInputMismatchException(String message){
		super(message);
	}
	
}
