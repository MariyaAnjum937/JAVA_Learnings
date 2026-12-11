class Mobile{
    String model;
    double price;
    int storage;
    Mobile(String model, double price, int storage){
        this.model = model;
        this.price = price;
        this.storage = storage;
    }
}

class Program1 {
    public static void main(String[] args) {
        

        Mobile mb1 = new Mobile("samsung", 7654.23, 5000);
        Mobile mb2 = new Mobile("samsung", 7654.23, 5000);
        Mobile mb3 = new Mobile("samsung", 7654.23, 5000);
        Mobile mb4 = new Mobile("samsung", 7654.23, 5000);

        Mobile[] mobiles = {mb1, mb2, mb3, mb4};
        for(Mobile mobile : mobiles){
            System.out.println("Model: " + mobile.model);
            System.out.println("Price: " + mobile.price);
            System.out.println("Storage: " + mobile.storage);
            System.out.println("----------------");
        }

    }
}