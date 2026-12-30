class List {
    Object[] array = new Object[5];
    int count;

    public void add(Object item) {
        array[0] = item;
        count++;
    }
    public Object get(int index) {
        return array[index];
    }
}
public class ListMain {
    public static void main(String args[]){
        List list = new List();
        list.add(10);
        list.add("mohan");
        list.add(5.5);

        int number = (int)list.get(0);
    }
}
