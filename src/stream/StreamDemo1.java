package stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamDemo1 {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("张四");
        list.add("张五");
        list.add("张六七");
        List<String> newlist=new ArrayList<>();
        for(String name:list){
            if(name.startsWith("张")&&name.length()==3){
                newlist.add(name);
            }
        }
        System.out.println(newlist);
        //使用stream流解决
        List<String> newList2 = list.stream().filter(s->s.startsWith("张")&&s.length()==3).collect(Collectors.toList());
        System.out.println(newList2);
    }
}
