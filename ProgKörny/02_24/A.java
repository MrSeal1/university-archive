// első zh anyaga (03.03.)
class A {
    public static void main(String[] args) {

        String name = System.console().readLine("Add meg a neved: ");
        System.out.println("Hello Java" + " " + name);

        int sum = Integer.parseInt(args[0]) + Integer.parseInt(args[1]);
        System.out.println(sum);

        if(sum>10) {
            System.out.println("Yippeeeeee");
        }
        else {
            System.out.println(":(");
        }
    }
}