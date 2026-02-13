public class infopoxx {

    public static void main(String[] args) {
        person p1;
        person p2;
        person p3;

        p1 = new person("nid", "kubola", 25);
        p2 = new person("john", "peterson", 37);
        p3 = new person();

        p1.show();
        p2.show();
        p3.show();
    }
}
