package main;

import excels.InsertExcel;
import structures.StructInputForm;

public class Controller {

	private StructInputForm inputForm;

	/*
	private List<StructSolDb> listStructSol;
	private List<StructSolDb> resultDb;
	private List<StructTableForLabel> tableForLabel;
	private List<StructTableForNotice> tableForNotice;
	private List<StructPhysicalData> listPhysicalData;
	private StructUnInfo unInfo; //空のuninfoをinsertExcelに渡す
	private List<StructNite> multiStructNite;
	*/

	public Controller(StructInputForm inputForm) {
		this.inputForm = inputForm;

	}

	public void start() {
		System.out.println("SDS作成中です.........(-。-)y-゜゜゜");
		//component, un, 法令データを取得する
		InsertExcel insertExcel = new InsertExcel(inputForm);
		insertExcel.updateSolbentDb();
		//excelにcomponent,un,法令データを入力する
		insertExcel.insertExcel();

		if(inputForm.hinban.contains("-EX")) {
			insertExcel.insertExcelEng();
		}


		System.out.println("SDS作成しました。(^o^)v");

	}

}
