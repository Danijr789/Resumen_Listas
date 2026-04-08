import java.util.TreeSet;

public class Prueba {

    static void main(String[] args) {
        TreeSet<String> set=new TreeSet<>();
        set.add("A");
        set.add("");
        set.add("C");
        set.add("D");

        System.out.println(set.ceiling("B"));
    }

}
