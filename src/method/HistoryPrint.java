package method;

import java.util.ArrayList;

public class HistoryPrint {
    public void hispri(ArrayList<String> hisnum,ArrayList<Integer> hisH,ArrayList<Integer> hisB){
        if(hisH.size()!=0){
            IO.println( "【HB履歴】\n数字\thit数\tblow数\t");
            for(int i=0;i<hisH.size();i++){
                IO.println(hisnum.get(i)+"\t"+hisH.get(i)+"\t"+hisB.get(i));
            }
        }
    }
}