// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        String str = sc.nextLine();
        String name[] = str.split(" ");
        
        ArrayList<String>list = new ArrayList<>();
        for(int i=0; i<name.length; i++ ){
            list.add(name[i]);
        }
        System.out.println("print 1 name " + list.get(0)+ " print 3 name " + list.get(2));
        list.remove(2);
        System.out.println("Affter removing " +list);
        list.set(1, "ram");
        System.out.println(list);
        
    }
}
