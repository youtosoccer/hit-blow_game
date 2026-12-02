package method;

import java.util.*;

public class HistoryUpdate {
    /* String型のArrayList更新 */
    public ArrayList<String> hisupStr(ArrayList<String> hisnum,String num){
        hisnum.add(num) ;
        return hisnum;
    }

    /* Int型のAllryList更新 */
    public ArrayList<Integer> hisupInt(ArrayList<Integer> hisHB,int[] HB,int i){
        hisHB.add(HB[i]);
        return hisHB;
    }

}