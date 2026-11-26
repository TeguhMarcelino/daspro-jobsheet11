public class Kafe27 {
    public static String[] Menu() {
            String[] menuKafe = {"Kopi Hitam", "Cappuccino", "Latte", "Teh Tarik", "Roti Bakar", "Mie Goreng"};
            return menuKafe;
        }
    public static int[] Harga() {
        int[] harga = {15000, 20000, 22000, 12000, 10000, 18000};
        return harga;
    }
    public static void main(String[] args) {
        String[] menu = Menu();
        int[] harga = Harga();
        System.out.println("===== MENU RESTO KAFE =====");
        for (int i=0; i<menu.length; i++) {
            System.out.println((i+1) + ". " + menu[i] + " - Rp " + harga[i]);
        }
        System.out.println("=========================");
    }
}
