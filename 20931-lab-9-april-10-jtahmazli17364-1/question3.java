public class Question3 {

    public static void main(String[] args) {

        
        Pair<Integer, String> pair1 = new Pair<>(10, "Java");
        System.out.println("Pair1: " + pair1);

        
        Pair<String, Double> pair2 = new Pair<>("Price", 25.75);
        System.out.println("Pair2: " + pair2);

        
        Pair<Double, Float> pair3 = new Pair<>(3.14, 2.5f);
        System.out.println("Pair3: " + pair3);

        
        pair1.setValue("Updated Java");
        pair2.setKey("New Price");

        System.out.println("\nAfter updates:");
        System.out.println("Pair1: " + pair1);
        System.out.println("Pair2: " + pair2);

        
        System.out.println("\nAccessing values:");
        System.out.println("pair1 key = " + pair1.getKey());
        System.out.println("pair1 value = " + pair1.getValue());
    }
}