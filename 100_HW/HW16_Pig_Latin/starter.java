/*
   * Author: Angeline Peng
   * Date:
   * Collaborator(s):
*/

class starter {
	public static void main(String args[]) {
		
	}
   public static String start(String word){
      if(word.substring(0, 1).equalsIgnoreCase("a") || word.substring(0, 1).equalsIgnoreCase("e") || word.substring(0, 1).equalsIgnoreCase("i") || word.substring(0, 1).equalsIgnoreCase("o") || word.substring(0, 1).equalsIgnoreCase("u")){
         return "vowel";
      }
      else if((!word.substring(0, 1).equalsIgnoreCase("a") || !word.substring(0, 1).equalsIgnoreCase("e") || !word.substring(0, 1).equalsIgnoreCase("i") || !word.substring(0, 1).equalsIgnoreCase("o") || !word.substring(0, 1).equalsIgnoreCase("u")) && (word.substring(1, 2).equalsIgnoreCase("a") || word.substring(1, 2).equalsIgnoreCase("e") || word.substring(1, 2).equalsIgnoreCase("i") || word.substring(1, 2).equalsIgnoreCase("o") || word.substring(1, 2).equalsIgnoreCase("u"))){
         return "conVowel";
      }
      else if((!word.substring(0, 1).equalsIgnoreCase("a") || !word.substring(0, 1).equalsIgnoreCase("e") || !word.substring(0, 1).equalsIgnoreCase("i") || !word.substring(0, 1).equalsIgnoreCase("o") || !word.substring(0, 1).equalsIgnoreCase("u")) && (!word.substring(1, 2).equalsIgnoreCase("a") || !word.substring(1, 2).equalsIgnoreCase("e") || !word.substring(1, 2).equalsIgnoreCase("i") || !word.substring(1, 2).equalsIgnoreCase("o") || !word.substring(1, 2).equalsIgnoreCase("u"))){
         return "doubleCon";
      }
   }
   public static void vowel(String word){

   }
   public static void conVowel(String word){

   }
   public static void doubleCon(String word){

   }
}
