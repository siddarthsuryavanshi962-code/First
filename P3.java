import java.util.*;
class My extends Exception{
    My(String msg){
        super(msg);
    }
}


class P3 {
     static void withdrw(int amt,int with) throws My{
            if(amt>with){
                throw new My("Balance sampala");
            }else{
                System.out.println("ok");
            }
        }
    public static void main(String[] args){
        int amt = 1000;
        int with = 200;
        try{
        withdrw(amt, with);
        }catch(Exception e){
            System.out.println(e.getMessage());

        
        }
       
    }
}
