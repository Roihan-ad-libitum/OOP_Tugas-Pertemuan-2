public class ImplementMatematika implements InterfaceMatematika {
    int a, b;
    public int pertambahan() {
        return a + b;
    }
    public int pengurangan(){
        return a - b;
    }
    public int perkalian(){
        return a * b;
    }
    public int pembagian(){
        return a / b;
    }
    public void info(){
        System.out.println("Pertambahan: " +a+ " + " +b+ " = " +pertambahan());
        System.out.println("Pengurangan: " +a+ " - " +b+ " = " +pengurangan());
        System.out.println("Perkalian: " +a+ " * " +b+ " = " +perkalian());
        System.out.println("Pembagian: " +a+ " / " +b+ " = " +pembagian());
    }
}