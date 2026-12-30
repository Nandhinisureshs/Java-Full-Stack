class genericList<T> {
 T[] items = (T[])new Object[10];
 int count;

 public void add(T item) {
    items[count] = item;
 }
 public T get(int index) { 
    return items[index];
 }
}
public class GenericList {
   public static void main(String args[]){
      genericList<Integer> g1 = new genericList<>();
      g1.add(10);
      g1.add(20);

      genericList<String> s1 = new genericList<>();
      s1.add("Mohan");
      s1.add("Suresh");


   }
}


