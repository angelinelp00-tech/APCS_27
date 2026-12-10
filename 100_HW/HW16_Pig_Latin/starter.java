/*
   * Author: Angeline Peng
   * Date:
   * Collaborator(s):
*/

import java.util.*;
class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
      System.out.print("Enter a word or phrase to translate into pig-latin (no numbers): ");
      String input = sc.nextLine();

      System.out.println("Your word/phrase translated into pig-latin is:");
      while(input.indexOf(" ") != -1){
         String word = input.substring(0, input.indexOf(" "));
         start(word);
         input.delete(input.substring(0, input.indexOf(" ") + 1));
      }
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
      System.out.print(word + "-way ");
   }
   public static void conVowel(String word){
      System.out.print(word.substring(1) + word.substring(0,1) + "-ay ");
   }
   public static void doubleCon(String word){
      System.out.print(word.substring(2) + word.substring(0,2) + "-ay ");
   }
}
