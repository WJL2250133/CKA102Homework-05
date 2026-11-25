package hw5;

public class question3 {
	public static void main(String[] args){
		int[][] intArray = {{1,6,3},{9,5,2}};
		double[][] doubleArray = {{1.2, 3.5 ,2.2},{7.4, 2.1 ,8.2}};
		System.out.println("max is " + MaxElement(intArray));
		System.out.println("max is " + MaxElement(doubleArray));
	}
	public static int MaxElement(int[][] iml) {
		int max = 0;
		for(int i = 0 ; i < iml.length; i++ ) {
			for(int j = 0; j <iml[i].length; j++ ) {
				if(iml[i][j] >= max) {
					max = iml[i][j];
				}
			}
		}
		return max;
	}
	public static double MaxElement(double[][] iml) {
		double max = 0;
		for(int i = 0 ; i < iml.length; i++ ) {
			for(int j = 0; j <iml[i].length; j++ ) {
				if(iml[i][j] >= max) {
					max = iml[i][j];
				}
			}
		}
		return max;
	}
}
