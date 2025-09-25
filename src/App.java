public class App {
    public static void main(String[] args) {
        iphone iphone1 = new iphone();
        iphone iphone2 = new iphone();

        iphone1.color = "Gold";
        iphone1.nyala();
        iphone1.berdering();

        iphone2.color = "Merah";
        iphone2.berdering();
        iphone2.nyala();
    }
}
