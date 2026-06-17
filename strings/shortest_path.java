import java.util.*;
public class shortest_path {
    public static float get_shortestpath(String str){
        int x=0,y=0;
        for(int i=0;i<str.length();i++){
            char dir=str.charAt(i);
            //East
            if(dir=='E'){
                x++;
            }
            else if(dir=='W'){
                x--;
            }
            else if(dir=='N'){
                y++;
            }
            else if(dir=='S'){
                y--;
            }
        }
        int X2=x*x;
            int Y2=y*y;
            return (float)Math.sqrt(X2+Y2);

    }
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Give path:");
        String str=sc.next();
        System.out.println(get_shortestpath(str));
    }
    
}
