import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = 1000;
        int[] num = new int[n];
        Random r = new Random();
        int min = 10000;
        for(int i = 0; i < num.length; i++){
            num[i] = r.nextInt(1,10000);
            if (num[i] < min) min = num[i];
        }
        int c = 0;
        int maxSum = 0;
        for(int i =0; i < n-1; i++){
            if(num[i] % 16 == min || num[i+1] % 16 == min){
                c++;
                if(num[i] + num[i+1] > maxSum){
                    maxSum = num[i] + num[i+1];
                }
            }
        }
        System.out.println("Количество пар: "+c);
        System.out.println("Максимальная сумма: "+maxSum);
    }
}