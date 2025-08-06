public class PassBy {
    int value;

    public PassBy(int value) {
        this.value = value;
    }
}

class MainRef{

    public static void main(String[] args) {
        PassBy p = new PassBy(10);
        modify(p);
        System.out.println(p.value);

    }

    public static void modify(PassBy n) {
        n.value =100;

    }
}
