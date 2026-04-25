package StructuralPatterns.ProxyPattern.Problem;

public class Client {
    public static void main(String[] args) {
        Image img1 = new RealImage("dog.png");
        Image img2 = new RealImage("dog.png");

        img1.display();
        img1.display();
    }
}
