import java.util.ArrayList;

public class ArrayListEx {

    public static void main(String args[]) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("ABC"); // 0
//        list.add(new Person()); // 1
//        list.add( 10 ); // 2
//        list.add( new 뷁() );

        list.get(3);
        list.remove(3);
        // 제네릭

        System.out.println( list.get(0) );




    }
}
