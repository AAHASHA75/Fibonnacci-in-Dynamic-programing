import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter number :");
        int num = scan.nextInt();
        int[] mem = new int[num+1];
        
        System.out.println(tdfibonacci(num, mem));
    }

    //Top to Bottom DP
    public static int tdfibonacci(int n, int[] mem) {
        if(n == 1 || n == 0) return n;
        if(mem[n] != 0) return mem[n];
        
        int num1 = tdfibonacci(n-1, mem);
        int num2 = tdfibonacci(n-2, mem);
        mem[n] = num1 + num2;

        return num1 + num2;
    }
}