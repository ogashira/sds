package main;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import excels.InsertExcel;
import ghs.hazardToHealth.HandOverHealth;
import structures.StructInputForm;
import structures.StructSolDb;



public class Controller{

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
    	//component, un, 法令データを取得する
    	InsertExcel insertExcel = new InsertExcel(inputForm);
    	insertExcel.getExcelData();
    	//excelにcomponent,un,法令データを入力する
    	insertExcel.insertExcel();

        /*
    	insertExcel.printUnInfo();
    	insertExcel.printInputForm();
    	insertExcel.printListPhysicalData();
    	insertExcel.printListStructSol();
    	insertExcel.printResultDb();
    	insertExcel.printTableForNotice();
        */

    	List<StructSolDb> listStructSol = insertExcel.getListStructSol();
    	HandOverHealth handOver = new HandOverHealth(listStructSol);

    	Map<String, String> mapOral = handOver.getMapInhalationDust();
    	for(HashMap.Entry<String, String> entry : mapOral.entrySet()) {
    		System.out.println(entry.getKey() + ":" + entry.getValue() );
    	}


    }





}
