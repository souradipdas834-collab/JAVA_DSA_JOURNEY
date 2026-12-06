package com.riju.oop4.packages;

import java.util.ArrayList;
import java.util.List;

// In VSCode always start folders with src, as it identifies it as the starting point of the project
public class PackageScopeProbe {
    public static int computePeak(int a, int b){
        return Math.max(a,b);
    }
    public static List<String> buildTagList(String first, String second){
        List<String> tags = new ArrayList<>();
        
        if(first!=null){
            tags.add(first);
        }
        if(second!=null){
            tags.add(second);
        }
        return tags;
    }
    
}
