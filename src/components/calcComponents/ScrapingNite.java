package components.calcComponents;

import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import structures.StructNite;
import tools.ToFloat;



public class ScrapingNite{

    private List<String[]> elementList;
    private StructNite structNite;

    public ScrapingNite(String item){

        structNite = new StructNite();
        structNite.casNo = item;
		structNite.kasinhouNo = "null";
		structNite.prtrNo4 = "null";
		structNite.prtrNo5 = "null";
		structNite.prtrBunrui4 = "null";
		structNite.prtrBunrui5 = "null";
		structNite.aneihouNo = "null";
		structNite.rangeOfDisplay = 9999;
		structNite.rangeOfNotification = 9999;
		structNite.tokkabutuKubun = "null";
		structNite.tokkabutuNo = "null";
		structNite.tokkabutuTargetRange = 9999;
		structNite.yuukisokuKubun = "null";
		structNite.yuukisokuNo = "null";
		structNite.kanriNoudo = "null";
		structNite.dokugekiBunrui = "null";
		structNite.dokugekiNo = "null";
		structNite.unNumber = "null";
		structNite.unClass = "null";
		structNite.unName = "null";
		structNite.hsCode = "null";
		structNite.niSsanEiPpm = 9999;
		structNite.niSsanEiMgParM3 = 9999;


        Elements elements = null;
        elementList = new ArrayList<>();

        try{
            Document doc = Jsoup.connect("https://www.nite.go.jp/chem/"
                    + "chrip/chrip_search/srhChripIdLst?_e_trans=&shMd"
                    + "=0&txNumSh=" + item + "&ltNumTp=1&bcPtn=5").get();
            elements = doc.select("li");

            for(Element element : elements){
                String[] line = element.text().split(" ");
                elementList.add(line);
            }
        }catch(NullPointerException e){
            System.out.println("nullです->ScrapintNite");
            e.printStackTrace();
        }catch(java.io.IOException e){
            System.out.println("niteからのﾃﾞｰﾀ抜き失敗です:" + item);
            e.printStackTrace();
        }
    }


    public List<String[]> getElementList(){
        return elementList;
    }


    public void addKasinhouNo(){
        for(String[] line : elementList){
            if(line[0].equals("化審法：既存化学物質")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("化審法官報整理番号")){
                        if(structNite.kasinhouNo.equals("null")){
                            structNite.kasinhouNo = line[i+1];
                        }else{
                            structNite.kasinhouNo =
                                structNite.kasinhouNo + " " + line[i+1];
                        }
                    }
                }
            }
        }
    }


    public void addPrtrNo4(){
        for(String[] line : elementList){
            if(line[0].equals("化管法") && line[1].contains("(令和４年度分までの")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("政令番号")){
                        structNite.prtrNo4 = line[i+1];
                    }
                }
            }
        }
    }


    public void addPrtrNo5(){
        for(String[] line : elementList){
            if(line[0].equals("化管法") && line[1].contains("(令和５年度分以降の")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("政令番号")){
                        structNite.prtrNo5 = line[i+1];
                    }
                }
            }
        }
    }


    public void addPrtrBunrui4(){
        for(String[] line : elementList){
            if(line[0].equals("化管法") && line[1].contains("(令和４年度分までの")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("分類")){
                        structNite.prtrBunrui4 = line[i+1];
                    }
                }
            }
        }
    }


    public void addPrtrBunrui5(){
        for(String[] line : elementList){
            if(line[0].equals("化管法") && line[1].contains("(令和５年度分以降の")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("分類")){
                        structNite.prtrBunrui5 = line[i+1];
                    }
                }
            }
        }
    }


    public void addAneihouNo(){
        for(String[] line : elementList){
            if(line[0].contains("安衛法：名称等を表示し、")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("政令番号")){
                        structNite.aneihouNo = line[i+1];
                    }
                }
            }
        }
    }


    public void addRangeOfDisplay(){


        for(String[] line : elementList){
            if(line[0].contains("安衛法：名称等を表示し、")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("表示の対象となる範囲（重量％）")){
                        structNite.rangeOfDisplay =
                            ToFloat.getToFloat(line[i+1]);
                    }
                }
            }
        }
    }


    public void addRangeOfNotification(){


        for(String[] line : elementList){
            if(line[0].contains("安衛法：名称等を表示し、")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("通知の対象となる範囲（重量％）")){
                        structNite.rangeOfNotification =
                            ToFloat.getToFloat(line[i+1]);
                    }
                }
            }
        }
    }


    public void addTokkabutuKubun(){
        for(String[] line : elementList){
            if(line[0].equals("安衛法：特定化学物質等（特化則）")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("区分")){
                        structNite.tokkabutuKubun = line[i+1];
                    }
                }
            }
        }
    }


    public void addTokkabutuNo(){
        for(String[] line : elementList){
            if(line[0].equals("安衛法：特定化学物質等（特化則）")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("政令番号")){
                        structNite.tokkabutuNo = line[i+1];
                    }
                }
            }
        }
    }


    public void addTokkabutuTargetRange(){


        for(String[] line : elementList){
            if(line[0].equals("安衛法：特定化学物質等（特化則）")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("対象となる範囲（重量％）")){
                        structNite.tokkabutuTargetRange =
                                    ToFloat.getToFloat(line[i+1]);
                    }
                }
            }
        }
    }


    public void addYuukisokuKubun(){
        for(String[] line : elementList){
            if(line[0].equals("安衛法：有機溶剤等（有機則）")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("区分")){
                        structNite.yuukisokuKubun = line[i+1];
                    }
                }
            }
        }
    }


    public void addYuukisokuNo(){
        for(String[] line : elementList){
            if(line[0].equals("安衛法：有機溶剤等（有機則）")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("政令番号")){
                        structNite.yuukisokuNo = line[i+1];
                    }
                }
            }
        }
    }


    public void addKanriNoudo(){
        for(String[] line : elementList){
            if(line[0].equals("安衛法：作業環境評価基準で定める管理濃度")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("管理濃度")){
                        structNite.kanriNoudo =
                            ToFloat.zenToHan(line[i+1]);
                    }
                }
            }
        }
    }


    public void addDokugekiBunrui(){
        for(String[] line : elementList){
            if(line[0].equals("毒物及び劇物取締法")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("分類")){
                        structNite.dokugekiBunrui = line[i+1];
                    }
                }
            }
        }
    }


    public void addDokugekiNo(){
        for(String[] line : elementList){
            if(line[0].equals("毒物及び劇物取締法")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("法律又は政令番号")){
                        structNite.dokugekiNo = line[i+1];
                    }
                }
            }
        }
    }


    public void addUnNumber(){
        for(String[] line : elementList){
            if(line[0].equals("危険物リスト（国連番号／危険分類）")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("国連番号")){
                        structNite.unNumber = line[i+1];
                    }
                }
            }
        }
    }


    public void addUnClass(){
        for(String[] line : elementList){
            if(line[0].equals("危険物リスト（国連番号／危険分類）")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("Division")){
                        structNite.unClass = line[i+1];
                    }
                }
            }
        }
    }


    public void addUnName(){
        /*
         *METYL ETYL KETONE など、空白のある文字は切れてしまうので、
         *"Description"の後から最後までを繋げて文字にする。
         * */
        for(String[] line : elementList){
            if(line[0].equals("危険物リスト（国連番号／危険分類）")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("Description")){
                        int dis = line.length - i;
                        for(int j= i+1; j<line.length; j++){
                            if(structNite.unName.equals("null")){
                                structNite.unName = line[j];
                            }else{
                                structNite.unName =
                                    structNite.unName + " " + line[j];
                            }
                        }
                    }
                }
            }
        }
    }


    public void addHsCode(){
        for(String[] line : elementList){
            if(line[0].equals("HSコード")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("HSコード")){
                        structNite.hsCode = line[i+1];
                    }
                }
            }
        }
    }


    public void addNiSanEiPpm(){


        for(String[] line : elementList){
            if(line[0].equals("日本産業衛生学会：許容濃度")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("許容濃度（ppm）")){
                        structNite.niSsanEiPpm =
                            ToFloat.getToFloat(line[i+1]);
                    }
                }
            }
        }
    }


    public void addNiSanEiMgParM3(){


        for(String[] line : elementList){
            if(line[0].equals("日本産業衛生学会：許容濃度")){
                for(int i=0; i<line.length; i++){
                    if(line[i].equals("許容濃度（mg/m3）")){
                        structNite.niSsanEiMgParM3 =
                            ToFloat.getToFloat(line[i+1]);
                    }
                }
            }
        }
    }



    public StructNite getStructNite(){
        this.addKasinhouNo();
        this.addPrtrNo4();
        this.addPrtrNo5();
        this.addPrtrBunrui4();
        this.addPrtrBunrui5();
        this.addAneihouNo();
        this.addRangeOfDisplay();
        this.addRangeOfNotification();
        this.addTokkabutuKubun();
        this.addTokkabutuNo();
        this.addTokkabutuTargetRange();
        this.addYuukisokuKubun();
        this.addYuukisokuNo();
        this.addKanriNoudo();
        this.addDokugekiBunrui();
        this.addDokugekiNo();
        this.addUnNumber();
        this.addUnClass();
        this.addUnName();
        this.addHsCode();
        this.addNiSanEiPpm();
        this.addNiSanEiMgParM3();

        return structNite;
    }


}
