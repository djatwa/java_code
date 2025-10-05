package learning.binarysearch;

//find smallest Letter Grater that target
public class Ceiling2 {
    public static void main(String[] args) {
        char[] str = {'c','f','j'};
        char target = 'g';
        char ans = findCeilingLetter(str,target);
        System.out.println(ans);
    }

    private static char findCeilingLetter(char[] ch, char target) {
        int start = 0;
        int end = ch.length-1;
        while (start<=end){
            int mid = start + (end-start)/2;
            if(target>ch[mid]){
                start = mid+1;
            } else if (target<ch[mid]) {
                end = mid-1;
            }
        }
        return ch[start % ch.length];
    }
}
