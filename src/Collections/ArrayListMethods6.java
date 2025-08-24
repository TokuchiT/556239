package Collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListMethods6 {
    public static void main(String[] args) {
        ArrayList<String> arr = new ArrayList<>();
        arr.add("!!!");
        arr.add("@@@");
        arr.add("###");
        arr.add("$$$");
        arr.add("%%%");
        //Arrays.asList
        //toArray
        String[] s1 = arr.toArray(new String[0]);

        for(String s: s1) {
            System.out.println(s);
        }


        StringBuilder sb1 = new StringBuilder("!!!");
        StringBuilder sb2 = new StringBuilder("##");
        StringBuilder sb3 = new StringBuilder("%%");
        StringBuilder sb4 = new StringBuilder("^^^");
        StringBuilder sb5 = new StringBuilder("**9");
        ArrayList<StringBuilder> arr2 = new ArrayList<>();
        arr2.add(sb1);
        arr2.add(sb2);
        arr2.add(sb3);
        arr2.add(sb4);
        arr2.add(sb5);

        StringBuilder[] sbArr = arr2.toArray(new StringBuilder[0]);
        for(StringBuilder s: sbArr) {
            System.out.println(s);
        }

    }
}
