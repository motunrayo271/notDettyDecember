public class CountWords{

    public static void main(String[] args){
        System.out.println(countFiveLetters("I came from spain and going to Ijebu"));

    }


    public static int countFiveLetters(String sentence) {
      int counter = 0;
      int index = 0;

        for (int count = 0; count < sentence.length(); count++) {

            if (sentence.charAt(count) != ' ') {
                index++;
            } 

            if (sentence.charAt(count) == ' ' || count == sentence.length() - 1){
                if (index == 5) {
                  counter++;
                }
                index = 0;
            }
        }

          return counter;

    }

}
