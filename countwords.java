//write a java program to count the words from the gives string

package kse_package;


public class countwords {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String s="I am a java trainer.";
		
	        int wordcount = 0;
	       
	        for(int i=0;i<s.length()-1;i++) {
	        	if(s.charAt(i)==' '&& s.charAt(i+1)!=' ') {
	        		wordcount++;
	        	}
	        }
          System.out.println(wordcount);   
	}
}


//to count word ,line, char


//public class FileCounterNoException {
//
//    public static void main(String[] args) throws IOException {
//        // Set your file path here
//        String filePath = "sample.txt";
//
//        BufferedReader reader = new BufferedReader(new FileReader(filePath));
//        String line;
//        int lineCount = 0;
//        int wordCount = 0;
//        int charCount = 0;
//
//        while ((line = reader.readLine()) != null) {
//            lineCount++;
//            charCount += line.length();
//
//            String[] words = line.trim().split("\\s+");
//            if (!line.trim().isEmpty()) {
//                wordCount += words.length;
//            }
//        }
//
//        reader.close();
//
//        System.out.println("Lines: " + lineCount);
//        System.out.println("Words: " + wordCount);
//        System.out.println("Characters: " + charCount);
//    }
//}
