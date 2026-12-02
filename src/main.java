import java.util.*;

void main(){

    
    /*プレイヤー１の名前登録*/
    method.Addname addname = new method.Addname();
    String name1 = addname.add(1,"");
    
    
    /*プレイヤー２の名前登録*/
    String name2 = addname.add(2,name1);
    

    /*ゲームスタート*/
    IO.println("\n【 "+name1+" VS "+name2+" 】");
    

    /* 数字登録 */
    int[] ansnum = new int[3];
    method.Addnum addnum = new method.Addnum();
    ansnum = addnum.add();
    IO.print("""
            \n３桁の数字「＊＊＊」を作成しました。
            数字が何か当ててください。\n
            """);


    /* 数字入力 ＋ HBチェック */
    method.Innum innum = new method.Innum();
    method.CheckHB checkHB = new method.CheckHB();
    method.HistoryPrint historyprint= new method.HistoryPrint();
    method.HistoryUpdate historyupdate = new method.HistoryUpdate();

    String num = "";
    int[] HB = new int[2];     // HB[] = {ヒット数 , ブロー数}
    ArrayList<String> hisnum = new ArrayList<>(); 
    ArrayList<Integer> hisH = new ArrayList<>();
    ArrayList<Integer> hisB = new ArrayList<>();
    String Winner;

    while(true){
        /* プレイヤー１のターン */
        /* HB履歴表示 */ 
        historyprint.hispri(hisnum,hisH,hisB);
        /* HB判定 */
        num = innum.innum(1,name1);
        HB = checkHB.checkHB(num,ansnum);
        IO.println(HB[0] + "hit　" + HB[1] + "blow\n");
        if(HB[0] == 3){
            Winner = name1;
            break;
        }
        else {
            /* 履歴更新 */
            historyupdate.hisupStr(hisnum,num);
            historyupdate.hisupInt(hisH,HB,0);
            historyupdate.hisupInt(hisB,HB,1);
        }

        /* プレイヤー２のターン */
        /* HB履歴表示 */
        historyprint.hispri(hisnum,hisH,hisB);
        /* HB判定 */
        num = innum.innum(2,name2);
        HB = checkHB.checkHB(num,ansnum);
        IO.println(HB[0] + "hit　" + HB[1] + "blow\n");
        if(HB[0] == 3){
            Winner = name2;
            break;
        }
        else {
            /* 履歴更新 */
            historyupdate.hisupStr(hisnum,num);
            historyupdate.hisupInt(hisH,HB,0);
            historyupdate.hisupInt(hisB,HB,1);
        }
    }

    /* Result */
    IO.println("勝者は　【" + Winner + "】　！！！\n");
}