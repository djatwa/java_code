package learning;

public class Persistnace2 {
    public static void main(String[] args) {
        int num=1;
        fibnoSeries(num);
    }

    private static void fibnoSeries(int num) {
        if(num<=0){
            return;
        }
        int first =0,second=1;
        System.out.print(first);
        if(num>1){
            System.out.print("," + second);
        }
        for(int i=2;i<num;i++){
            int next = first+second;
            System.out.print("," + next);
            first = second;
            second = next;
        }
    }
}
//select dept_name , count(*) from employee group by dept_name
// having by count>100;