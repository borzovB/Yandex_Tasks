public class Main3 {
    public static void main(String[] args) {
        int N = 0;
        for(int i = 1; i < 2026; i++){
            if((i*(i+1))%10==0){
                System.out.println("Дые пары чисел: " + i + " " + (i+1) + " *");
                N++;
            }else {
                System.out.println("Дые пары чисел: " + i + " " + (i+1));
            }

        }

        System.out.println("Число чисел: " + N);
    }
}
