import java.util.*;

public class SortedList {
    ArrayList<String> stringList = new ArrayList<>();
    public void Add(String newString){
        if(!stringList.isEmpty()){
            int index = BinarySearch(newString);
            if(index < 0)index = -(index + 1);
            stringList.add(index, newString);
        }
        else{
            stringList.add(newString);
        }
    }
    public int BinarySearch(String searchString){
        int low = 0;
        int high = stringList.size() - 1;

        while(low <= high){
            int mid = (low + high) / 2;
            int compare = stringList.get(mid).compareTo(searchString);
            if(compare < 0)low = mid + 1;//searchString is greater than mid
            else if(compare > 0)high = mid - 1;//searchString is less than mid
            else return mid;//searchString is equal to mid
        }
        return -(low + 1);//searchString is not in the list
    }
    public String Get(int index){
        return stringList.get(index);
    }
    public String StringSearch(String searchString){
        int index = BinarySearch(searchString);
        if(index < 0)return "Not Found, would be at index: " + -(index + 1) + "";
        return stringList.get(index);
    }
    public String toString(){
        String output = "";
        for(String item : stringList){
            output += item + "\n";
        }
        return output;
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
