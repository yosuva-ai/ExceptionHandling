class Defined extends Exception{
    Defined(String msg){
        super(msg);
    }
}

class Main{

    public static void main(String[] args) throws Defined{
        int num=0;
        try{
            int b = 6/num;
            System.out.println(b);
        } catch (Exception e) {
            throw new Defined("Error Occurs");
        }
    }
}