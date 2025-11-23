import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Seller {

    static Scanner input = new Scanner(System.in);
    static List<String> product = new ArrayList<String>();
    static List<Integer> price = new ArrayList<Integer>();

    public static void main(String[] args) {
        int menu;

        do{
            System.out.println("==== MARKETPLACE SELLER ====");
            System.out.println("1. Lihat Produk");
            System.out.println("2. Tambah Produk");
            System.out.println("3. Hapus Produk");
            System.out.println("4. Perbarui Produk");
            System.out.println("5. Keluar");
            System.out.print("\n Pilihan: ");
            menu = Integer.parseInt(input.nextLine());

            switch (menu) {
                case 1 -> showProducts();
                case 2 -> addProduct();
                case 3 -> deleteProduct();
                case 4 -> updateProduct();
                case 5 -> System.out.println("Keluar...");
                default -> System.out.println("Pilihan tidak tersedia\n");
            }

        } while(menu != 5);

        System.out.println("\n" + "\n" + "\n");
        System.out.println("======================");
        System.out.println("Terima Kasih~");
        System.out.println("======================");
    }

    public static void showProducts() {
        System.out.println("\n\n\n===== DAFTAR MENU ====");
        for (int i = 0; i < product.size(); i++) {
            System.out.println(product.get(i) + " - Rp" + price.get(i));
        }
        System.out.println("======================\n\n\n");
    }

    public static void addProduct() {
        System.out.print("\nMasukkan Nama Produk: ");
        String inputProduct = input.nextLine();
        product.add(inputProduct);

        System.out.print("Masukkan Harga Produk: ");
        int inputPrice = Integer.parseInt(input.nextLine());
        if (inputPrice <= 0) {
            System.out.println("Harga tidak boleh kurang dari 1!\n\n\n");
            return;
        }
        price.add(inputPrice);
        System.out.println("\n\n\n");
    }

    public static void deleteProduct() {
        System.out.print("\nMasukkan Produk yang ingin dihapus: ");
        String inputProduct = input.nextLine();
                
        System.out.print("Apakah anda yakin ingin menghapus produk " + inputProduct + "? (Y/N) ");
        String confirm = input.nextLine();

        int index = -1;
        for (int i = 0; i < product.size(); i++) {
            if (product.get(i).equalsIgnoreCase(inputProduct)) {
                index = i;
                break;
            }
        }

        if (confirm.equalsIgnoreCase("Y")) {
            if (index != -1) {
                product.remove(index);
                price.remove(index);
            }
            System.out.println("Produk " + inputProduct + " berhasil dihapus!");
        }
        System.out.println("\n\n\n");
    }

    public static void updateProduct() {
        System.out.print("\nMasukkan nama produk yang ingin diupdate: ");
        String target = input.nextLine();

        int index = -1;
        for (int i = 0; i < product.size(); i++) {
            if (product.get(i).equalsIgnoreCase(target)) {
                index = i;
                break;
            }
        }

        if (index != -1) {
            System.out.print("Masukkan nama produk baru: ");
            String newName = input.nextLine();
            System.out.print("Masukkan harga produk baru: ");
            int newPrice = Integer.parseInt(input.nextLine());

            product.set(index, newName);
            price.set(index, newPrice);

            System.out.println("\nProduk berhasil diperbarui!");
        } else {
            System.out.println("\nProduk tidak ditemukan.");
        }

        System.out.println("\n\n\n");
    }
}
