import java.util.*;

public class Bai_02 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String text = scanner.nextLine();

        if (text.isEmpty()){
            System.out.println("Loi: chuoi khogn duoc de trong");
            return;
        }

        // loai bo ky tu, chuyen ve ky tu viet thuong
        text = text.toLowerCase();
        text = text.replace(",", "").replace(".", "");

        String[] words = text.split("\\s+");

        Map<Integer, List<String>> map = new HashMap<>();

        // for each duyet cac word
        for (String word : words){
            if (word.isEmpty()) continue;
            int length = word.length();
            if (!map.containsKey(length)){
                map.put(length, new ArrayList<>());
            }
            if (!map.get(length).contains(word)){
                map .get(length).add(word);
            }
        }

        List<Integer> lengths = new ArrayList<>(map.keySet());

        // bubble sort sap xep cac ky tu co do dai tang dan
        for (int i = 0; i < lengths.size() - 1; i++){
            for (int j = i + 1; j < lengths.size(); j++){
                if (lengths.get(i) > lengths.get(j)){
                    int temp = lengths.get(i);
                    lengths.set(i, lengths.get(j));
                    lengths.set(j, temp);
                }
            }
        }

        System.out.println(lengths);

        System.out.println("Phan loai theo do dai: ");
        for (int leng : lengths){
            System.out.println("- " + leng + " ky tu: " + map.get(leng));
        }
    }
}