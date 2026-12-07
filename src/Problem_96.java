import java.util.*;

public class Problem_96 {

    private String customProperty;

    public Problem_96(String property) {
        this.customProperty = property;
    }

    public String getCustomProperty() {
        return this.customProperty;
    }

    public static void main(String[] args) {

        ArrayList<Problem_96> list = new ArrayList<>();
        list.add(new Problem_96("Z"));
        list.add(new Problem_96("A"));
        list.add(new Problem_96("B"));
        list.add(new Problem_96("X"));
        list.add(new Problem_96("Aa"));

        list.sort((o1, o2) -> o1.getCustomProperty().compareTo(o2.getCustomProperty()));

        for (Problem_96 obj : list) {
            System.out.println(obj.getCustomProperty());
        }
    }
}