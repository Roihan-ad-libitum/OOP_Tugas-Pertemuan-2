public class Matematika {
    int a, b;
    int pertambahan(){
        int hasil = a + b;
        return hasil;
    }
    
    int pengurangan(){
        int hasil = a - b;
        return hasil;
    }
    
    int perkalian(){
        int hasil = a * b;
        return hasil;
    }
    
    int pembagian(){
        int hasil = a / b;
        return hasil;
    }
    
    void info(){
        System.out.println("Pertambahan: "+a+" + "+b+" = "+pertambahan());
        System.out.println("Pengurangan: "+a+" - "+b+" = "+pengurangan());
        System.out.println("Perkalian: "+a+" * "+b+" = "+perkalian());
        System.out.println("Pembagian: "+a+" / "+b+" = "+pembagian());
    }
}
