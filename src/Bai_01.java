import java.util.*;

public class Bai_01 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("So luong khong hop le");
            return;
        }

        List<Integer> inputList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            inputList.add(scanner.nextInt());
        }

        // Hashet param inputList khong trung lap ma hoc sinh
        Set<Integer> uniqueStudents = new HashSet<>(inputList);
        // sau khi Hash thi dua vao list sortedStudents de sap xep list truyen vao mot uniqueStudents ko bi trung lap ma sinh vien
        List<Integer> sortedStudents = new ArrayList<>(uniqueStudents);

        // bubble sort sap xep ma so hoc sinh theo thu tu tang dan
        for (int i = 0; i < sortedStudents.size() - 1; i++) {
            for (int j = i + 1; j < sortedStudents.size(); j++){
                if (sortedStudents.get(i) > sortedStudents.get(j)){
                    int temp = sortedStudents.get(i);
                    sortedStudents.set(i, sortedStudents.get(j));
                    sortedStudents.set(j, temp);
                }
            }
        }

//        System.out.println(sortedStudents);

        System.out.println("So hoc sinh nhan hoc bong: " + sortedStudents.size());
        System.out.print("Danh sach da sawp xep: ");
        for (int i = 0; i < sortedStudents.size(); i++) {
            System.out.print(sortedStudents.get(i) + (i < sortedStudents.size() - 1 ? " " : ""));
        }
    }
}