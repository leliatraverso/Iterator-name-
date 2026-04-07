import java.util.ArrayList;
import java.util.Iterator;

public class IteratorName {
public static void main(String[] args) {
    
ArrayList<String> name = new ArrayList<>();

name.add("Marcelo");
name.add("Cucu");
name.add("Martina");
name.add("Tuti");
name.add("Kukuta");

Iterator <String> it = name.iterator();

while(it.hasNext()){
    String current = it.next();
    if(current.length() < 5){
 it.remove();
    }
   

};
System.out.println(name);
}
}