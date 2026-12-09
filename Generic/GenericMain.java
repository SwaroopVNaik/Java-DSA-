package Generic;

import java.util.*;

public class GenericMain {

    public static void main(String[] args) {

        Box<Integer> myBox = new Box<>(10);
        myBox.set(20);
        System.out.println(myBox.get());

        Pair<String, Integer> myPair = new Pair<>("10", 777);
        myPair.swap();
        System.out.println(myPair.getKey());
        System.out.println(myPair.getValue());

        ArrayList<String> myListNames = new ArrayList<>();

        myListNames.add("algo");
        myListNames.add("algo");
        myListNames.add("algo");
        myListNames.add("algo");
        myListNames.add("algo");
        myListNames.add("algo");
        myListNames.remove("algo");

        System.out.println(myListNames.get(0));
        System.out.println(myListNames.getFirst());
        System.out.println(myListNames.getLast());
        System.out.println(myListNames.contains("algo"));
    }

}
