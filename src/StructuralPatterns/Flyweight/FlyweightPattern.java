package StructuralPatterns.Flyweight;

import java.util.HashMap;
import java.util.Map;

class Tree{
    private int x , y ;
    private TreeType treeType ;
    Tree(int x , int y , TreeType treeType){
        this.x = x ;
        this.y = y ;
        this.treeType = treeType ;
    }
    public void draw(){
        treeType.draw(x , y) ;
    }
}

class TreeFactory{
    static Map<String , TreeType> treeTypeMap = new HashMap<>() ;
    public static TreeType getTreeType(String name , String color , String texture){
        String key = name + " - " + color + " - " + texture  ;
        if(!treeTypeMap.containsKey(key)){
            treeTypeMap.put(key , new TreeType(name , color , texture)  ) ;
        }
        return treeTypeMap.get(key) ;
    }
}

public class FlyweightPattern {

}
