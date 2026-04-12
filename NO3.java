import java.util.Scanner;

public class NO3 {
  public static void main(String[] args) {
    int a;
    Scanner masukan=new Scanner(System.in);
    System.out.print ("Contoh IF satu kasus \n");
    System.out.print ("Ketikkan suatu nilai integer : ");
    a = masukan.nextInt();
    if (a >= 0){
        System.out.print ("\nNilai a positif "+ a);
    }else{
        System.out.print("Nilai a negatif" + a);
    }
  }  
}