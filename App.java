import java.util.Scanner;

// Class induk (Superclass)
class BangunDatar {
    public double luas() {
        return 0;
    }
}

// Subclass buat Persegi Panjang
class PersegiPanjang extends BangunDatar {
    double panjang, lebar;
    
    // Constructor
    PersegiPanjang(double p, double l) {
        this.panjang = p;
        this.lebar = l;
    }
    
    // Numpuk (override) method luas dari induknya
    @Override
    public double luas() {
        return panjang * lebar;
    }
}

// Subclass buat Segitiga
class Segitiga extends BangunDatar {
    double alas, tinggi;
    
    Segitiga(double a, double t) {
        this.alas = a;
        this.tinggi = t;
    }
    
    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

// Tambahan kreasi sendiri (Jawaban 2.1.c) - Class Lingkaran
class Lingkaran extends BangunDatar {
    double r; // r itu buat nyimpen jari-jari
    
    Lingkaran(double r) {
        this.r = r;
    }
    
    @Override
    public double luas() {
        return Math.PI * r * r;
    }
}

// Class utama buat nge-run programnya
public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // --- Input Persegi Panjang ---
        System.out.println("Masukkan Panjang:");
        double p = input.nextDouble();
        System.out.println("Masukkan Lebar:");
        double l = input.nextDouble();
        
        BangunDatar pp = new PersegiPanjang(p, l);
        System.out.println("Luas Persegi panjang adalah " + pp.luas());
        
        // --- Input Segitiga ---
        System.out.println("Masukkan Panjang:"); // Di soal bilangnya gini, walau aslinya ini alas
        double a = input.nextDouble();
        System.out.println("Masukkan Tinggi:");
        double t = input.nextDouble();
        
        BangunDatar sgt = new Segitiga(a, t);
        System.out.println("Luas Segitiga siku-siku adalah " + sgt.luas());
        
        // --- Input Lingkaran (Ini tambahan subclass baru) ---
        System.out.println("Masukkan Jari-jari lingkaran:");
        double r = input.nextDouble();
        
        BangunDatar ling = new Lingkaran(r);
        System.out.println("Luas Lingkaran adalah " + ling.luas());
        
        input.close();
    }
}