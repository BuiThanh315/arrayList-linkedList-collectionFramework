//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ProductManager productManager = new ProductManager();

    productManager.add(new Product("P001", "iPhone 15", 1000.0));
    productManager.add(new Product("P002", "Samsung S24", 900.0));
    productManager.add(new Product("P003", "Xiaomi 14", 700.0));

    System.out.println("---- Danh sách ban đầu ----");
    productManager.display();
    System.out.println();

    System.out.println("---- Sau khi sửa P002 ----");
    productManager.edit("P002", "Samsung S24 Ultra", 1200.0);
    productManager.display();
    System.out.println();

    System.out.println("---- Sắp xếp theo giá tăng dần ----");
    productManager.sortAscendingPrice();
    productManager.display();
    System.out.println();

    System.out.println("---- Sau khi xóa P001 ----");
    productManager.delete("P001");
    productManager.display();
    System.out.println();

    System.out.println("---- Tìm kiếm sản phẩm Xiaomi ----");
    productManager.search("Xiaomi");
}
