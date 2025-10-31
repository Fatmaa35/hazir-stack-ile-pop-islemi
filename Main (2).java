import java.util.*;

public class Main {
    public static void main(String[] args) {
        String str[] = {"Bilgisayar", "Dolap", "Masa", "Sandalye", "Sıra"};
        Stack<String> s = new Stack<>();

        // Elemanları yığına ekle
        for (int i = 0; i < str.length; i++) {
            s.push(str[i]);
        }

        // Yığındaki elemanları çıkar ve yazdır
        while (!s.empty()) {
            System.out.println(s.pop());
        }
    }
}
