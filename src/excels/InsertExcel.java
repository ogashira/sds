package excels;

import java.util.List;

import components.CreateComponent;
import print.DataPrint;
import structures.StructInputForm;
import structures.StructNite;
import structures.StructPhysicalData;
import structures.StructSolDb;
import structures.StructTableForLabel;
import structures.StructTableForNotice;
import structures.StructUnInfo;

public class InsertExcel {

	/*
	 * sds componentに必要なデータをこのｸﾗｽで取得する。
	 * listStructSol, resultDb,listPhysicalData,tableForNotice,
	 * tableForLabel,multiStructNite を取得する。
	 * また、DataPrintｸﾗｽを呼び出して、それらをprintする。
	 */

	private StructInputForm inputForm;
	private List<StructSolDb> resultDb;
    private List<StructSolDb> listStructSol;
    private List<StructTableForLabel> tableForLabel;
    private List<StructTableForNotice> tableForNotice;
	private List<StructPhysicalData> listPhysicalData;
	private StructUnInfo unInfo; //空のuninfoをinsertExcelに渡す
	private List<StructNite> multiStructNite;
	private DataPrint dataPrint;

	public InsertExcel(StructInputForm inputForm){
		this.inputForm = inputForm;
		this.dataPrint = new DataPrint();

	}

	public void getExcelData() {

    	//成分表、物理化学ﾃﾞｰﾀ、Niteのｽｸﾚｲﾋﾟﾝｸﾞとﾃﾞｰﾀﾍﾞｰｽ更新
    	CreateComponent createComponent = new CreateComponent(inputForm);
    	//listStructSolを取得
    	listStructSol = createComponent.createListStructSol();
    	//resultDbを取得する
    	resultDb = createComponent.createResultDb();
    	//listPhysicalDateを取得する
    	listPhysicalData = createComponent.createListPhysicalData();
    	//tableForNoticeを取得する
    	tableForNotice = createComponent.createTableForNotice();
    	//tableForLabelを取得する
    	tableForLabel = createComponent.createTableForLabel();
    	//multiStructNiteを取得する
    	multiStructNite = createComponent.createMultiStructNite();
    	//溶剤dbを更新する
    	createComponent.updateSolbentDb();
	}


	public void insertExcel() {


        //エクセルのformatをｲﾝｽﾀﾝｽ化する。ippan or bpo or metal or yusei
        ExcelWork excelWork = new ExcelWork(inputForm, resultDb,
        		                                      listPhysicalData);
        //excelWork.instanceExcel();

        excelWork.insertHeader();
        excelWork.insertDate();
        excelWork.insertHinmei();
        excelWork.insertTantou();
        excelWork.insertYouto();
        excelWork.insertIsSingle();
        excelWork.insertHinmei2();
        excelWork.insertKanriNoudo();
        excelWork.insertAcgih();
        excelWork.insertNiSsanEi();
        excelWork.insertCondition();
        excelWork.insertPhysicalData(listPhysicalData);
        excelWork.insertSG();

        //がん原生表をダウンロードして、そこに記載されているcasNoが存在
        //して、含有量がSDS通知義務以上だったら、物質名を表示する。
        //無ければ「該当なし」を記載する。
        excelWork.insertGanGensei(listStructSol);

        //特化則（第一類、第二類、第三類）それぞれに該当する成分を求めて、
        //excelformatに挿入する。
        excelWork.insertTokkasoku();

        //有機則第一種が５％以上含有している場合は第一種、第二種が５％以上
        //含有している場合は第二種、第三種が５％以上含有している場合は
        //第三種とする
        excelWork.insertYuukisoku();


        //名称を表示する物質 tableForLabelのStructTableForLabel.isDisplay
        //がtrueのものを挿入する。
        excelWork.insertLabelDisplay(tableForLabel);


        //名称等を通知する物質 resultDbから、含有量がrouanMinよりも多い
        //物質を挿入する
        excelWork.insertSdsNotification();

        //prtr法 第一種、第二種、特定第一種それぞれに該当する成分を求めて
        //excelformatに挿入する
        excelWork.insertPrtr();

        //化審法 優先評価化学物質をexcelformatに挿入する
        excelWork.insertKasinhouYuusen();

		//unInfo(null)を渡して国連情報を挿入する
        //単体ならinputFormの情報、単体でなければ計算する。
        unInfo = new StructUnInfo();
        excelWork.insertUnInfo(unInfo, listPhysicalData);


        //物理化学的危険性を挿入する
        excelWork.insertPhysicalHazards();

        //急性毒性を挿入する
        excelWork.insertAcuteToxicity(listStructSol);


        //sec3地域情報、sec15消防法を挿入する
        excelWork.insertSyoubouhou();


        //成分表を挿入して余分な行を削除する
        excelWork.insertComponent(tableForNotice);

        //excelファイルに出力する。
        excelWork.outputExcel();

	}


	//TODO 後で消す
	public List<StructSolDb> getListStructSol(){
		return listStructSol;
	}


	public void printResultDb() {
		dataPrint.printResultDb(resultDb);
	}


	public void printInputForm() {
		dataPrint.printInputForm(inputForm);
	}


	public void printListStructSol() {
		dataPrint.printListStructSol(listStructSol);
	}


	public void printTableForLabel() {
		dataPrint.printTableForLabel(tableForLabel);
	}


	public void printTableForNotice() {
		dataPrint.printTableForNotice(tableForNotice);
	}

	public void printListPhysicalData() {
		dataPrint.printListPhysicalData(listPhysicalData);
	}


	public void printUnInfo() {
		dataPrint.printUnInfo(unInfo);
	}


	public void printMultiStructNite() {
		dataPrint.printMultiStructNite(multiStructNite);
	}







}
