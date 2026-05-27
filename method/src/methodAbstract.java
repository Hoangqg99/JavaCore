abstract class methodAbstract {
    abstract void check(String name);

    public static class Geeks extends methodAbstract{
        @Override
        void check(String name){
            System.out.println(name);
        }
    }

    public static void main(String[] args){
        Geeks obj = new Geeks();
        obj.check("abc");
    }
}
