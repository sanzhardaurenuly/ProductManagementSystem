public class Main {
    public static void main(String[] args){
        Product[] products=new Product[5];
        products[0]=new Product();
        products[0].setName("Smartphone");
        products[0].setCategory("Electronics");
        products[0].setPrice(1200);
        products[1]=new Product("Table","Furniture",500);
        products[2]=new Product();
        products[2].setName("PC");
        products[2].setCategory("Electronics");
        products[2].setPrice(2000);
        products[3]=new Product("GPU","Components",850);
        products[4]=new Product("CPU","Components", 200);
        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        System.out.println();
        for(int i=0;i< products.length;i++){
            System.out.println(products[i]);
        }
    }
}