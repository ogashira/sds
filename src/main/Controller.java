package main;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;

import components.Component;
import csves.UpdateCsv;
import excels.BpoJap;
import excels.IppanJap;
import excels.MetalJap;
import excels.YuseiJap;
import interfaces.SdsFormat;
import structures.StructInputForm;
import structures.StructNite;
import structures.StructPhysicalData;
import structures.StructSolDb;
import structures.StructTableForLabel;
import structures.StructTableForNotice;


public class Controller{

    private String hinban;
    private StructInputForm inputForm;
    private String renewalDeadline;


    public Controller(StructInputForm inputForm) {
    	this.inputForm = inputForm;
        hinban = inputForm.hinban;
        renewalDeadline = inputForm.renewalDeadline;

    }

    public void createComponent(){

        Component component = new Component(this.hinban);
        // 1 溶剤の重複は除いてある。tmbzが全部はいっている。
        List<StructSolDb> listStructSol = component.getListStructSol();

        //this.displayData(listStructSol);

        List<StructNite> multiStructNite = null;
        if(inputForm.isNiteScraping){  //scrapingする場合
            // 3 Niteからｽｸﾚｲﾋﾟﾝｸﾞしたdata
            multiStructNite = component.getMultiStructNite(listStructSol,
            		                                           renewalDeadline);

            // 4 listStructSolの情報をmultiStructNiteで上書きする。
            listStructSol =
                   component.newerListStructSol(listStructSol, multiStructNite);
        }

        //this.displayData(listStructSol);

        // 2 resultDbを作って、tmbzをまとめる
        List<StructSolDb> resultDb = component.getResultDb(listStructSol);

        if(inputForm.isNiteScraping){ //scrapingした場合
        // 5 multiStructNiteに成分量とsds表示名を追加する
            multiStructNite =
                   component.addToMultiStructNite(resultDb, multiStructNite);

            //溶剤db.csvを最新ﾃﾞｰﾀに書き換える
            UpdateCsv.updateSolventDb(multiStructNite);
        }

        // 7
        List<StructPhysicalData> listPhysicalData =
                            component.getListPhysicalData(listStructSol);


        /*resultDbを基にtableForNoticeを作っていくが、
          途中、新しくnewしたArrayListにresultDbの要素を入れる。
          その時、要素の構造体は参照値なので、新たにArrayListに入れた
          resultDbの構造体のratioをﾌﾟﾗｽ
          などして代えると、もとのresuluDbの要素の構造体のratioも変わって
          しまう。totalが1.0でなくなってしまう.
          そこで、tools.CopyStructｸﾗｽのcopyListStructSolDbﾒｿｯﾄﾞに
          resultDbを与えて、ｺﾋﾟｰを作るようにした。このﾒｿｯﾄﾞはstaticで
          ある。
         */
        // 6 tableForNoticeを作る。
        List<StructTableForNotice> tableForNotice =
                              component.getListComponentForNotice(resultDb);

        //8 tableForLabelを作る
        List<StructTableForLabel> tableForLabel =
                              component.getListComponentForLabel(resultDb);


        try {
        	SdsFormat sdsFormat = null;
        	switch (inputForm.paintType) {
        	case "Ippan":
				sdsFormat = new IppanJap(inputForm);
				break;
        	case "Yusei":
				sdsFormat = new YuseiJap(inputForm);
				break;
        	case "Metal":
				sdsFormat = new MetalJap(inputForm);
				break;
        	case "Bpo":
				sdsFormat = new BpoJap(inputForm);
				break;
        	}
			sdsFormat.insertTableOfComponent(tableForNotice);
			sdsFormat.outputExcel();
        }catch(FileNotFoundException e) {
        	System.out.println("ﾌｧｲﾙがみつかりません");
        }catch(UnsupportedEncodingException e) {
        	System.out.println("エンコードをｻﾎﾟｰﾄしてません");
        }catch(IOException e) {
        	System.out.println("アクセス無理～");
        }







        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("tableForNotice");
        System.out.println();


        for(StructTableForNotice line : tableForNotice){
            System.out.print(line.component + ",");
            System.out.print(line.contentRate + ",");
            System.out.print(line.casNo + ",");
            System.out.print(line.aneihouNo + ",");
            System.out.print(line.prtrNo + ",");
            System.out.print(line.kasinhouNo + ",");
            System.out.println();

        }


        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("tableForLabel");
        System.out.println();


        for(StructTableForLabel line : tableForLabel){
            System.out.print(line.hinban + ",");
            System.out.print(line.casNo + ",");
            System.out.print(line.component + ",");
            System.out.print(line.contentRate + ",");
            System.out.print(line.isDisplay + ",");
            System.out.print(line.eng + ",");
            System.out.print(line.chn + ",");
            System.out.print(line.vet + ",");
            System.out.println();

        }




        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("物理化学情報");
        System.out.println();
        for(StructPhysicalData physicalData: listPhysicalData){
            System.out.print(physicalData.item + ",");
            System.out.print(physicalData.value + ",");
            System.out.print(physicalData.applicableSolvent + ",");
            System.out.println();
        }

        if(inputForm.isNiteScraping){
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
            System.out.println("NITE情報");
            System.out.println();
            for(StructNite line : multiStructNite){

                System.out.print(line.casNo + ",");
                System.out.print(line.kasinhouNo + ",");
                System.out.print(line.prtrNo4 + ",");
                System.out.print(line.prtrNo5 + ",");
                System.out.print(line.prtrBunrui4 + ",");
                System.out.print(line.prtrBunrui5 + ",");
                System.out.print(line.aneihouNo + ",");
                System.out.print(line.rangeOfDisplay + ",");
                System.out.print(line.rangeOfNotification + ",");
                System.out.print(line.tokkasokuKubun + ",");
                System.out.print(line.tokkasokuNo + ",");
                System.out.print(line.tokkasokuTargetRange + ",");
                System.out.print(line.yuukisokuKubun + ",");
                System.out.print(line.yuukisokuNo + ",");
                System.out.print(line.kanriNoudo + ",");
                System.out.print(line.dokugekiBunrui + ",");
                System.out.print(line.dokugekiNo + ",");
                System.out.print(line.unNo + ",");
                System.out.print(line.unClass + ",");
                System.out.print(line.unName + ",");
                System.out.print(line.hsCode + ",");
                System.out.print(line.niSsanEiPpm + ",");
                System.out.print(line.niSsanEiMgParM3 + ",");
                System.out.print(line.ratio + ",");
                System.out.print(line.sdsDisplayName + ",");



                System.out.println();

            }
        }

        try {
            System.out.println("東洋工業塗料".getBytes("Shift_JIS").length);
            System.out.println("とうようこう".getBytes("Shift_JIS").length);
            System.out.println("ﾄｳﾖｳｺｳｺｳｷﾞｮｳ".getBytes("Shift_JIS").length);
            System.out.println("トウヨウコウ".getBytes("Shift_JIS").length);
            System.out.println("touyoukougyo".getBytes("Shift_JIS").length);
            System.out.println("TOUYOUKOUGYO".getBytes("Shift_JIS").length);

            System.out.println("東洋工業塗料".length());
            System.out.println("とうようこう".length());
            System.out.println("ﾄｳﾖｳｺｳｺｳｷﾞｮｳ".length());
            System.out.println("トウヨウコウ".length());
            System.out.println("touyoukougyo".length());
            System.out.println("TOUYOUKOUGYO".length());
        } catch(Exception e) {
            e.printStackTrace();
        }

    }

	public void displayData(List<StructSolDb> myData) {
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("resultDb");
        System.out.println();

        float total = 0;

        for(StructSolDb line : myData) {
            System.out.print(line.hinban + ",");
            System.out.print(line.ratio + ",");
            System.out.print(line.zokuNo + ",");
            System.out.print(line.hinmei + ",");
            System.out.print(line.sdsDisplayName + ",");
            System.out.print(line.casNo + ",");
            System.out.print(line.rouan + ",");
            System.out.print(line.rouanMin+ ",");
            System.out.print(line.prtr + ",");
            System.out.print(line.prtrMin + ",");
            System.out.print(line.flashPoint + ",");
            System.out.print(line.ignitionPoint + ",");
            System.out.print(line.expLowerLimit + ",");
            System.out.print(line.expUpperLimit + ",");
            System.out.print(line.boilPoint + ",");
            System.out.print(line.vaporPressure + ",");
            System.out.print(line.steamSg + ",");
            System.out.print(line.evaporationRate + ",");
            System.out.print(line.oshaPel + ",");
            System.out.print(line.acgih + ",");
            System.out.print(line.niSsanEi + ",");
            System.out.print(line.ld50 + ",");
            System.out.print(line.counter + ",");
            System.out.print(line.nittokouName + ",");
            System.out.print(line.nittokouEng + ",");
            System.out.print(line.sdsNameEng + ",");
            System.out.print(line.rouanTuuti + ",");
            System.out.print(line.jap + ",");
            System.out.print(line.chn + ",");
            System.out.print(line.displayMin + ",");
            System.out.print(line.kasinhouNo + ",");
            System.out.println();

            total += line.ratio;
        }
    }
}
