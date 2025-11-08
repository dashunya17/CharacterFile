import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try{
            File file = new File("C:\\Users\\d5ysu\\Downloads\\24_demo.txt");
            Scanner scanner = new Scanner(file);
            String text = scanner.nextLine();
            if(text.isEmpty()){
                System.out.println(0);
                return;
            }

            int maxLength = 1;
            int currentLength =1;
            for(int i = 1 ;  i< text.length(); i++){
            if(text.charAt(i)!= text.charAt(i-1)){
                currentLength ++;
                if(currentLength> maxLength){
                    maxLength = currentLength;
                }
            }else {
                currentLength =1 ;
            }
            }
            System.out.println("Максимальное кол-во одинаковых символов подряд "+ maxLength);
        }catch (FileNotFoundException e){
            System.out.println("Файл не найден "+e.getMessage());
        }
    }
}