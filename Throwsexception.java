
public class Throwsexception {
	public static int divideNum(int m,int n)throws ArithmeticException{
		int div=m/n;
		return div;
	}
public static void main(String args[]) {
	 Throwsexception obj=new  Throwsexception();
	 try {
		 System.out.println(obj.divideNum(45, 45));
	 }
	 catch(ArithmeticException e){
		 System.out.println("Number cannot be divide by zero");
	 }
	 System.out.println("Rest of code");
}
}
