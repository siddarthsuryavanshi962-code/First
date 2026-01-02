import java.util.Scanner;

//USER DEFINR EXC

// class Mythread implements Runnable{
//     public void run(){
//         for(int i =0;i<=10;i++){
//         System.out.println(Thread.currentThread().getName());
//         try{
//             Thread.sleep(2000);
//         }catch(Exception e){

//         }
//     }
// }
// }
class Demo{
    public static void main(String[] args)  {
        System.out.println(Thread.currentThread().getName());
        Runnable t1 = new Runnable() {
            public void run(){
                System.out.print("h1");
            }
        };
        Thread tt1 = new Thread(t1);
        tt1.start();
        // Thread tt1 = new Thread(t1);
        // tt1.setName("Siddharth");
        // tt1.start();
        
    

}
}