package datadriventesting;

public class RandomAlphaNumericNumber {

	public static void main(String[] args) {
		int n=20;
		//Choose a character random from this string
		String AlNumStr="ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
		
		//Create StringBuffer size of Alphanumricstring
		StringBuilder sb=new StringBuilder();
		for(int i=0;i<n;i++) {
			//generate a random number between 0 to Alphanumristring variable length
			int index=(int)(AlNumStr.length()* Math.random());
			
			//add character one by one in end of the sb
			sb.append(AlNumStr.charAt(index));
		}

         System.out.println(sb);
	}

}
