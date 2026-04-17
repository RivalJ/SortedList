import java.util.*;

public class SortedList {
    ArrayList<String> stringList = new ArrayList<>();
    public void Add(String newString){
        if(!stringList.isEmpty()){
            int index = Collections.binarySearch(stringList, newString);
            if(index < 0)index = -(index + 1);
            stringList.add(index, newString);
        }
        else{
            stringList.add(newString);
        }
    }
    public void DEBUG_TEST(){
        Add("a");
        Add("cdef");
        Add("b");
        Add("bcde");
        Add("c");
        Add("bc");
        Add("ab");
        Add("cd");
        Add("abc");
        Add("abcd");
        Add("bcd");
        Add("cde");

        for(String item : stringList){
            System.out.println(item);
        }
    }

}
