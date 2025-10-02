package stream;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamDemo3 {
    public static void main(String[] args) {
        //掌握stream流常用的中间方法，对流上的数据进行处理（返回新流，支持链式编程）
        List<String> list = new ArrayList<>();
        list.add("张三");
        list.add("张四");
        list.add("张五");
        list.add("张六七");
        //过滤方法
        list.stream().filter(s -> s.startsWith("张")).forEach(System.out::println);
        //排序方法
        List<Double> list1 = new ArrayList<>();
        list1.add(10.0);
        list1.add(20.0);
        list1.add(30.0);
        list1.stream().sorted().forEach(System.out::println);
        //降序
        list1.stream().sorted((s1,s2)->Double.compare(s2,s1)).forEach(System.out::println);
        //映射方法,加工方法，把流上原来的数据拿下来，再放上去
        list.stream().map(s ->"加十分后"+ (s+10)).forEach(System.out::println);
        //合并流
        Stream<String> s1 = Stream.of("张三","张四","张五");
        Stream<Integer> s2 = Stream.of(1,10,20);
        Stream<Object> s3 = Stream.concat(s1,s2);
        s3.forEach(System.out::println);

    }
}
