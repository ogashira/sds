package main;
import java.util.HashMap;
import java.util.Map;

import excels.InsertExcel;
import ghs.HandOverGhs;
import structures.StructInputForm;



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
    	insertExcel.updateSolbentDb();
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

    	// TODO 後で消す
    	float flashPoint = 60;
    	float boilingPoint = 35;
    	float ignitionPoint = 10;
    	HandOverGhs handOver = new HandOverGhs(flashPoint, boilingPoint, ignitionPoint);

    	Map<String, String> physicalHazardsMap = handOver.getPhysicalHazardsMap();
    	Map<String, String> mapPhysical = handOver.getMapPhysical();
    	for(HashMap.Entry<String, String> entry : physicalHazardsMap.entrySet()) {
    		System.out.println(entry.getKey() + ":" + entry.getValue() );
    	}
    	for(HashMap.Entry<String, String> entry : mapPhysical.entrySet()) {
    		System.out.println(entry.getKey() + ":" + entry.getValue() );
    	}



    }





}
