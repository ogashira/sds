package components;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

//import csves.Sikakari;
//import csves.Ps;
//import csves.GenryouBunkai;
//import csves.SolventDb;
//import components.calcComponents.StructSol;
import components.calcComponents.CreateStruct;
import components.calcComponents.GenryouBunkai;
import components.calcComponents.MeasuredFlashPoint;
import components.calcComponents.PhysicalData;
import components.calcComponents.Ps;
import components.calcComponents.ResultDb;
import components.calcComponents.ScrapingNite;
import components.calcComponents.Sikakari;
import components.calcComponents.SolventDb;
import components.calcComponents.TableOfComponent;
import structures.StructNite;
import structures.StructPhysicalData;
import structures.StructSolDb;
import structures.StructTableForLabel;
import structures.StructTableForNotice;
import tools.CopyStruct;


public class Component {

    private String hinban;

    public Component(String hinban){
        this.hinban = hinban;
    }

    public List<StructSolDb> getListStructSol(){

        //仕掛品番を求める
        Sikakari sikakari = new Sikakari(this.hinban);
        String sikakariHb = sikakari.getSikakariHb();
        //仕掛品番の配合ﾃﾞｰﾀ
        Ps ps = new Ps();
        List<String[]> psPurpose = ps.getPsPurpose(sikakariHb);

        //仕掛品番の百分率
        float total = ps.getTotal(psPurpose);
        ps.getPsRate(psPurpose, total); //psPurposeの参照渡し
        

        //原料分解表のﾃﾞｰﾀ
        GenryouBunkai genryouBunkai = new GenryouBunkai();
        //List<String[]> genryouBunkaiData = genryouBunkai.
        //                                    getGenryouBunkaiData();

        //{genryou, float} の HashMapで重複を削除したもの
        Map<String, Float> dupliBunkai = genryouBunkai.
                                     getListGenryouBunkai(psPurpose);


        //dupliBunkaiの原料の溶剤DBを取得する
        SolventDb solDb = new SolventDb(dupliBunkai);
        List<String[]> solventDbData = solDb.getSolventDbData();

        //dupliBunkaiと溶剤DBを繋げて構造体ﾘｽﾄlistStructSolを作る
        //[[genryou, float, 溶剤DB....................].....]
        CreateStruct createStruct = new CreateStruct();
        List<StructSolDb> listStructSol = createStruct.getListStructSol(
                                                    solventDbData, dupliBunkai);
        


        return listStructSol;
    }

    private void displayData(List<String[]> data){

        for(String[] line : data){
            for(String str : line){
                System.out.print(str + ",");
            }
            System.out.println();
        }
    }




//    public List<StructSolDb> getResultDb(List<StructSolDb> listStructSol) {
    public List<StructSolDb> getResultDb(List<StructSolDb> listStructSol) {

        //TMBZ,sonota のみの構造体ﾘｽﾄを作る
        ResultDb rd = new ResultDb();
        List<StructSolDb> listTMBZ = rd.createListTMBZ(listStructSol);

        rd.setAllTMBZ(listTMBZ); //allTMBZをｾｯﾄ TMBZの合計値
        //float allTMBZ = rd.getAllTMBZ();  // allTMBZをｹﾞｯﾄ

        //resultDb を作る 現時点ではTMBZ,sonotaしか入っていない。
        List<StructSolDb> resultDb = rd.createResultDb(listTMBZ);

        //resultDbにTMBZ,sonota以外の原料ﾃﾞｰﾀをlistStructSolから入れる。
        rd.addResultDb(resultDb, listStructSol);

        //N_Hの解決 G-N-H, G-N-H_D750, G-N-H_D800, G-N-H_IPSOL
        //の属No1999をまとめるhinbanはG-N-Hにする。
        //rd.bundleN-H(resultDb);
        //List<StructSolDb> resultDbN_H = new ArrayList<>();
        resultDb = rd.bundleN_H(resultDb);



        return resultDb;
    }



    public List<StructPhysicalData> getListPhysicalData(
                                               List<StructSolDb> listStructSol){

        PhysicalData physicalData = new PhysicalData(listStructSol);
        List<StructPhysicalData> listPhysicalData =
                                      physicalData.createListPhysicalData();

        MeasuredFlashPoint measuredFlashPoint =
                                      new MeasuredFlashPoint(this.hinban);
        List<StructPhysicalData> changedListPhysicalData =
                measuredFlashPoint.changeMeasuredFlashPoint(listPhysicalData);


        return changedListPhysicalData;
    }



    public List<StructNite> getMultiStructNite(List<StructSolDb> resultDb,
    		                                          String renewalDeadline){
        //渡ってきているのは、listStructSol
        //HashSetにcasNoを入れて、重複を消してからscrapingNiteに渡す
        //dupliCasNos:-> 重複をなくしたcasNo

        HashSet<String> dupliCasNos = new HashSet<>();
        List<StructNite> multiStructNite = new ArrayList<>();

        int intRenewalDeadline = Integer.parseInt(renewalDeadline);
        for(StructSolDb line : resultDb){
        	int updateDate = Integer.parseInt(line.update);
        	if(updateDate < intRenewalDeadline) {
				dupliCasNos.add(line.casNo);
        	}
        }


        for(String casNo : dupliCasNos){
            if(!(casNo.equals("ND"))){
                System.out.println(casNo + " をスクレイピング中");
                ScrapingNite scrapingNite = new ScrapingNite(casNo);
                StructNite structNite = scrapingNite.getStructNite();
                multiStructNite.add(structNite);
            }
        }
        return multiStructNite;
    }



    public List<StructSolDb> newerListStructSol(
            List<StructSolDb> listStructSol, List<StructNite> multiStructNite){

        //ListStructSolのﾃﾞｰﾀを最新のniteﾃﾞｰﾀで更新する。

        for(StructNite nite : multiStructNite){
            for(StructSolDb solDb : listStructSol){
                if(nite.casNo.equals(solDb.casNo) /*&& solDb.ratio > 0*/){
                    solDb.rouanMin             = nite.rangeOfNotification;
                    solDb.prtr                 = nite.prtrNo4;
                    solDb.niSsanEi             = nite.niSsanEiPpm;
                    solDb.rouanTuuti           = nite.aneihouNo;
                    solDb.kasinhouNo           = nite.kasinhouNo;
                    solDb.kasinhouType         = nite.kasinhouType;
                    solDb.prtrNo5              = nite.prtrNo5;
                    solDb.prtrBunrui4          = nite.prtrBunrui4;
                    solDb.prtrBunrui5          = nite.prtrBunrui5;
                    solDb.tokkasokuKubun       = nite.tokkasokuKubun;
                    solDb.tokkasokuNo          = nite.tokkasokuNo;
                    solDb.tokkasokuTargetRange = nite.tokkasokuTargetRange;
                    solDb.kanriNoudo           = nite.kanriNoudo;
                    solDb.displayMin           = nite.rangeOfDisplay;
                    solDb.yuukisokuKubun       = nite.yuukisokuKubun;
                    solDb.yuukisokuNo          = nite.yuukisokuNo;
                    solDb.dokugekiBunrui       = nite.dokugekiBunrui;
                    solDb.dokugekiNo           = nite.dokugekiNo;
                    solDb.unNo                 = nite.unNo;
                    solDb.unClass              = nite.unClass;
                    solDb.unName               = nite.unName;
                    solDb.hsCode               = nite.hsCode;
                    solDb.update               = nite.update;
                }
            }
        }
        return listStructSol;
    }



    public List<StructNite> addToMultiStructNite(
            List<StructSolDb> resultDb, List<StructNite> multiStructNite){

        //multiStructNiteにratioとsdsDisplayNameを追加する

        for(StructNite nite : multiStructNite){
            for(StructSolDb result : resultDb){
                if(nite.casNo.equals(result.casNo)){
                    nite.ratio          = result.ratio;
                    nite.sdsDisplayName = result.sdsDisplayName;
                }
            }
        }
        return multiStructNite;
    }


    public List<StructTableForNotice> getListComponentForNotice(List<StructSolDb> resultDb) {

        //listComponentForNoticeSDS通知用のcomponentを作る
        //労安通知閾値以下は、sonotaにまとめる。summaryForResultDb

        //staticﾒｿｯﾄﾞの呼び出しresultDbのｺﾋﾟｰを作ってそれを渡す。
        List<StructSolDb> copiedResultDb = CopyStruct.copyListStructSolDb(resultDb);
        TableOfComponent tableOfComponent = new TableOfComponent();
        List<StructSolDb> listComponentForNotice =
                     tableOfComponent.summaryComponentForNotice(copiedResultDb);
        //最終的な通知用ﾃｰﾌﾞﾙを作る
        List<StructTableForNotice> tableForNotice
                    = tableOfComponent.getTableForNotice(listComponentForNotice);

        return tableForNotice;

    }

    public List<StructTableForLabel> getListComponentForLabel(List<StructSolDb> resultDb) {
        //ラベル表示用のcomponentを作る
        //staticﾒｿｯﾄﾞの呼び出しresultDbのｺﾋﾟｰを作ってそれを渡す。
        List<StructSolDb> copiedResultDb = CopyStruct.copyListStructSolDb(resultDb);
        TableOfComponent tableOfComponent = new TableOfComponent();
        //最終的なラベル用ﾃｰﾌﾞﾙを作る
        List<StructTableForLabel> tableForLabel
                    = tableOfComponent.getTableForLabel(copiedResultDb);


    return tableForLabel;
    }

}

