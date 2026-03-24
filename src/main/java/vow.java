public class vow{


    public static int countVowels(String str){

        
        str = str.toLowerCase();
        int count=0;
        for(int i =0;i<str.length();i++){
char c=str.charAt(i);
            if( c== 'a' || c== 'e' || c== 'i' || c== 'o' || c== 'u'){
                count++;
            }
    }
        return count;
}

 public static void main(String[] args) {
    String str = "Mohamed Toufeeq Ulla";
    System.out.println("the number of vowels in the string is "+countVowels(str));
 }
}