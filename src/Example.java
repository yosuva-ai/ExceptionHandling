class UserDefined extends Exception{
    UserDefined (String str){
        super(str);
    }

}

class Example {
    static void check(int age) throws UserDefined{
        if (age<18){
            throw new UserDefined("Age invalid");
        }
    }
    public static void main(String[] args) {

        try {
            check(17);
        }
       catch (UserDefined e){
           System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Easy");
        }
        System.out.println("Hello");
    }
}
