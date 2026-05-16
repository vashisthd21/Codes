import java.util.ArrayList;
import java.util.Scanner;

public class exp1ques4 {
    static void count(ArrayList<Integer> count) {
        for(int i=0;i<count.size();i++){
            int count1=0;
            int arbitary=count.get(i);
            for(int j=0;j<count.size();j++){
                //int arbitary=count.get(i);
                if(count.get(j)==arbitary){
                    count1++;
                }
                else{
                    continue;

                }

            }
            System.out.println(count.get(i)+":"+count1);
        }

    }
    public static void print(ArrayList<Integer> arr){
        for (Integer integer : arr) {
            System.out.print(integer + " ");
        }
        System.out.println(" ");
    }
    public static void main(String[] args) {
        ArrayList<Integer> frequencies = new ArrayList<>(100);
        Scanner input= new Scanner(System.in);
        int data = input.nextInt();
        while(data != -1){

            frequencies.add(data);
            data = input.nextInt();

        };
        print(frequencies);
        count(frequencies);

    }


}