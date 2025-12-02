//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Animal a= new Animal(){
           public void show(){
               System.out.println("Hello World");
           }
       };
      a.show();

      Animal b=()->System.out.println("Hello World");
      b.show();

      Bird c=new Bird(){
          public void eat(){
              System.out.println("Hello bird");
          }

          @Override
          public void sleep() {
              System.out.println("Hello sleep");
          }

      };
      c.eat();
      c.sleep();


    }
}