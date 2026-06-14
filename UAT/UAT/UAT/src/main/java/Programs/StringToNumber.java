package Programs;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringToNumber {

	public static void main(String[] args) {
		
		/*String s = "AETNA_CP-01_Original Claims Processed_MONTHLY_20210514.xlsx";
		
		String num = s.replaceAll("[^0-9]", "");
		
		System.out.println("Numbers are : " + num);*/
		
		Pattern p = Pattern.compile("[^\\d]*[\\d]+[^\\d]+([\\d]+)");
		
		//Matcher m = p.matcher("AE_CP-01_Original Claims Processed_Monthly_202112_20220115.xlsx");
		
		Matcher m = p.matcher("AETNA_CP-01_Original Claims Processed_MONTHLY_20210214.xlsx");
		
		String s = m.toString();
		int len = s.length();
	
		int index = s.indexOf('2');
		
		System.out.println(len);
		System.out.println(index);
		

		 
		 if (m.find()) 
		 {
	            System.out.println(m.group(1));
		 }
		
		
		
	}//AE_CP-01_Original Claims Processed_Monthly_202112_20220115.xlsx
	//AETNA_CP-01_Original Claims Processed_MONTHLY_20210514.xlsx

}
