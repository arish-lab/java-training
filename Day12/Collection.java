import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
public class Collection{
    public static void main(String[] args) {
        List<Integer>list = new ArrayList<>();
        List<Integer>list = new LinkedList<>();
        Queue<Integer>list = new ArrayDeque<>();
        HashSet<Integer>list = new HashSet<>();
        HashMap<Integer,String>list = new HashMap<Integer,String>();

        for(int i=0;i<10;i++){
            list.add(i);
        }
        System.out.println(list);
         System.out.println(list.size());
          System.out.println(list.get(0));
          list.add(10);
          System.out.println(list.size());
    }
}