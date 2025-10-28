
//this thing is used whenever we need a single source of truth
package Singleton;
// this is eager loading because the class is being loaded at the runtime, and it is thread safe: because this object is assigned at the time of loading the class, when the class is being loaded
class JudgeAnalytics{
    private static final JudgeAnalytics judgeAnalytics = new JudgeAnalytics() ;
    private JudgeAnalytics(){

    }
    static public  JudgeAnalytics getInstance(){
        return judgeAnalytics ;
    }
}


// this is lazy loading, here the object is being created at the time when we want to, intially, we only have a normal variable like this private static  JudgeAnalytics2 judgeAnalytics2 , we add the new keyword, in the main method, when we want to instantiate the class to use it, its memory efficient, but its thread unsafe
class JudgeAnalytics2{
    private static  JudgeAnalytics2 judgeAnalytics2  ;
    private JudgeAnalytics2(){

    }
    static public  JudgeAnalytics2 getInstance(){
        if(judgeAnalytics2 == null){
            judgeAnalytics2 = new JudgeAnalytics2() ;
        }
        return judgeAnalytics2 ;
    }
}

class LazySingleton{
    private static volatile LazySingleton lazySingleton ;
    private LazySingleton(){}
    static public LazySingleton getInstance(){
        if(lazySingleton == null){
            synchronized (LazySingleton.class){
                if(lazySingleton == null){
                    lazySingleton = new LazySingleton() ;
                }
            }
        }
        return lazySingleton ;
    }
}

public class Singleton {
    public static void main(String [] args){
        LazySingleton obj = LazySingleton.getInstance() ;
        JudgeAnalytics judgeAnalytics1 = JudgeAnalytics.getInstance() ;
        JudgeAnalytics judgeAnalytics2 = JudgeAnalytics.getInstance() ;
        System.out.println(judgeAnalytics2);
        System.out.println(judgeAnalytics1);
    }
}
