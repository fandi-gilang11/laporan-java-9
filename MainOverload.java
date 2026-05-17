public class MainOverload {
    // Ini main method standar yang bakal dijalanin pertama kali sama program
    public static void main(String[] args) {
        System.out.println("Ini main method utama yang jalan duluan.");
        
        // Kita manggil main method lain yang udah di-overload di bawah
        main("Praktikum PBO 2024");
        main(99);
    }

    // Ini contoh main method hasil overload (pakai parameter String biasa) 
    public static void main(String kata) {
        System.out.println("Main method overload kepanggil, inputannya: " + kata);
    }

    // Ini contoh main method hasil overload lagi (pakai parameter int)
    public static void main(int angka) {
        System.out.println("Main method overload (int) kepanggil dengan nilai: " + angka);
    }
}