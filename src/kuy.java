public class kuy {

    public static void main(String[] args) {

        int r = tool.sub(7,2);

        System.out.println("r = " + r);

        int a = tool.add(r, 4);

        System.out.println("a = " + a);

        int b = tool.max(3,8);

        System.out.println("b = " + b);

        int c = tool.max(a,r);

        System.out.println("c = " + c);

        int d = tool.min(7, tool.mul(4,2), tool.sub(9, 4));

        System.out.println("d = " + d);

    }

}


