package stream;

import java.util.*;
import java.util.stream.Stream;

public class StreamDemo2 {
    public static void main(String[] args) {
        //获取Stream流
        //获取集合的Stream流,调取集合的stream()方法
        Collection<String> list = new ArrayList<>();
        Stream<String> s1 = list.stream();
        //map集合获取Stream流
        Map<String, Integer> map = new HashMap<>();
        //获取键流
        Stream<String> s2 = map.keySet().stream();
        //获取值流
        Stream<Integer> s3 = map.values().stream();
        //获取键值对流
        Stream<Map.Entry<String, Integer>> s4 = map.entrySet().stream();
        //获取数组的Stream流
        String[] names = {"张三", "李四", "王五"};
        Stream<String> s5 = Arrays.stream(names);
        Stream<String> s6 = Stream.of(names);//of 方法可以有多个参数，也可以没有参数，可变参数
    }
}
