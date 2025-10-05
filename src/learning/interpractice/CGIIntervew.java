package learning.interpractice;

public class CGIIntervew {
    public static void main(String[] args) {
        //Welcome Java Program
       // output: Program avaJ Welcome
        String str = "Welcome Java Program";
        String output = reverseString(str);
        System.out.println(output);
    }
    public static String reverseString(String str){
        String[] words = str.split(" ");
        StringBuilder reveresed = new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
            reveresed.append(words[i]).append(" ");
        }
        /*for(String word:words){
            StringBuilder tem = new StringBuilder(word);
            reveresed.append(tem.reverse()).append(" ");
        }*/
        return reveresed.toString().trim();
        /*return Arrays.stream(str.split("\\s"))
                .map(word->new StringBuilder(word).reverse())
                .collect(Collectors.joining(" "));*/
    }
}
