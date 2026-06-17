public class array_argument {
    public static void update(int marks[],int nonchangable){
         nonchangable=20;
         for(int i=0;i<marks.length;i++){
            marks[i]+=1;
         }

    }
    public static void main(String[] args){
        int marks[]={92,93,94,95};
        int nonchangable=10;
        update(marks,nonchangable);
        System.out.println(nonchangable);
        for(int i=0;i<marks.length;i++){
        System.out.println(marks[i]+"");
        
    }
    
}

}
