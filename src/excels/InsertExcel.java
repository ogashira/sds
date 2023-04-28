package excels;

import structures.StructInputForm;

public class InsertExcel {

	/*
	 * excelに入力する情報を指示する。
	 * データの取得や詳細な入力はExcelWorkで行う
	 */

	private ExcelWorkComponent excelWorkComponent;


	public InsertExcel(StructInputForm inputForm){
        //エクセルのformatをｲﾝｽﾀﾝｽ化する。ippan or bpo or metal or yusei
		excelWorkComponent = new ExcelWorkComponent(inputForm);
	}

	public void updateSolbentDb() {
    	//溶剤dbを更新する
    	excelWorkComponent.updateSolbentDb();
	}


	public void insertExcel() {


        excelWorkComponent.insertHeader();
        excelWorkComponent.insertDate();
        excelWorkComponent.insertHinmei();
        excelWorkComponent.insertTantou();
        excelWorkComponent.insertYouto();
        excelWorkComponent.insertIsSingle();
        excelWorkComponent.insertHinmei2();
        excelWorkComponent.insertKanriNoudo();
        excelWorkComponent.insertAcgih();
        excelWorkComponent.insertNiSsanEi();
        excelWorkComponent.insertCondition();
        excelWorkComponent.insertPhysicalData();
        excelWorkComponent.insertSG();

        //がん原生表をダウンロードして、そこに記載されているcasNoが存在
        //して、含有量がSDS通知義務以上だったら、物質名を表示する。
        //無ければ「該当なし」を記載する。
        excelWorkComponent.insertGanGensei();

        //特化則（第一類、第二類、第三類）それぞれに該当する成分を求めて、
        //excelformatに挿入する。
        excelWorkComponent.insertTokkasoku();

        //有機則第一種が５％以上含有している場合は第一種、第二種が５％以上
        //含有している場合は第二種、第三種が５％以上含有している場合は
        //第三種とする
        excelWorkComponent.insertYuukisoku();


        //名称を表示する物質 tableForLabelのStructTableForLabel.isDisplay
        //がtrueのものを挿入する。
        excelWorkComponent.insertLabelDisplay();


        //名称等を通知する物質 resultDbから、含有量がrouanMinよりも多い
        //物質を挿入する
        excelWorkComponent.insertSdsNotification();

        //prtr法 第一種、第二種、特定第一種それぞれに該当する成分を求めて
        //excelformatに挿入する
        excelWorkComponent.insertPrtr();

        //化審法 優先評価化学物質をexcelformatに挿入する
        excelWorkComponent.insertKasinhouYuusen();

		//unInfo(null)を渡して国連情報を挿入する
        //単体ならinputFormの情報、単体でなければ計算する。
        excelWorkComponent.insertUnInfo();


        //GHSの情報を挿入する
        excelWorkComponent.insertGhs();



        //成分表を挿入して余分な行を削除する
        excelWorkComponent.insertComponent();

        //excelファイルに出力する。
        excelWorkComponent.outputExcel();

        // TODO　後で消す
        excelWorkComponent.printListStructSol();

	}











}
