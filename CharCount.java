import java.util.*;
import java.util.stream.Collectors;
/*
Write a Java program to count the number of occurrences of each character in a given string.
For example, If “Java J2EE Java JSP J2EE” is the given string then occurrences of each character in this string is E=4, 2=2, v=2,  =4, P=1, S=1, a=4, J=5.

*/

public class CharCount {
    public static void main(String[] args) {
        String str="Java J2EE Java JSP J2EE";
        char[] arr=str.toCharArray();

        Map<Character,Integer> map=new HashMap<>();

        for(char c:arr){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        System.out.println("approach1----------------------------------------");
        System.out.println("key"+"--------->"+"value");
        for(Map.Entry<Character,Integer> entry:map.entrySet()){
            System.out.println(entry.getKey()+"--------->"+entry.getValue());
        }


        System.out.println("approach2------------------------------------");
        ArrayList<Character> list=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            list.add(arr[i]);
        }


        Map<Character, Long> map1 =list.stream().collect(Collectors.groupingBy(c->c,Collectors.counting()));
        System.out.println(map1);
        System.out.println("approach3-------------------------------------");
        Map<Character,Long>map2=str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(c->c,Collectors.counting()));
        System.out.println(map2);



    }
}
/*output:

approach1----------------------------------------
key--------->value
 --------->4
P--------->1
a--------->4
2--------->2
S--------->1
E--------->4
v--------->2
J--------->5
approach2------------------------------------
{P=1,  =4, a=4, 2=2, S=1, E=4, v=2, J=5}
approach3-------------------------------------
{P=1,  =4, a=4, 2=2, S=1, E=4, v=2, J=5}


 */