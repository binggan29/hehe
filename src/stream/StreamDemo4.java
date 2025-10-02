package stream;

import java.util.ArrayList;
import java.util.List;

public class StreamDemo4 {
    public static void main(String[] args) {
        //掌握stream流的统计，终结方法
        List<Teacher> teachers= new ArrayList<>();
        teachers.add(new Teacher("张三",18,5000));
        teachers.add(new Teacher("张四",19,6000));
        teachers.add(new Teacher("张五",20,7000));
        teachers.stream().filter(t -> t.salary > 5000).forEach(System.out::println);

    }
}
