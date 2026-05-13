package stringlogic;

public class AddHypenIncreamental {
    public static void main(String[] args) {
        String str = "maheshghatage";
        StringBuilder result = new StringBuilder();
        int index =0;
        for(int chunk =1; index<str.length();chunk++){
            int min = Math.min(chunk+index,str.length());
            result.append(str,index,min);
            index=min;
            if(index<str.length()){
                result.append("-");
            }
        }
        System.out.println(result);
    }
}
