package main;
import java.util.ArrayList;
import java.util.List;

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
    	HandOverHealth handOver = new HandOverHealth();
    	List<String[]> listFilterdGmiccs = handOver.getListFilterdGmiccs(listStructSol);

    	float total = 0;
    	for(String[] line : listFilterdGmiccs) {
    		total += Float.parseFloat(line[129]);
			System.out.print(line[2] + "," + line[129]);
			System.out.println();
    	}
		System.out.println();
    	System.out.println("total:" + total);
    	System.out.println();

    	List<String> nonList = new ArrayList<>();
    	float nonTotal = 0;
    	boolean isIn = false;
    	for(StructSolDb line : listStructSol) {
    		isIn = false;
    		for(String[] Gline:listFilterdGmiccs) {
    			if(line.casNo.equals(Gline[2])) {
    				isIn = true;
    				break;
    			}
    		}
    		if(isIn==false) {
    			nonList.add(line.casNo);
    			if(!(line.hinban.equals("G-SONOTA") || line.hinban.equals("G-ALL-TMBZ"))) {
					nonTotal += line.ratio;
    			}
    		}
    	}

    	for(String str : nonList) {
    		System.out.println(str);
    	}
    	System.out.println();
    	System.out.println("nonTotal:" + nonTotal);

    	for(StructSolDb line : listStructSol) {
    		System.out.println(line.hinban + "," + line.casNo);
    		}

	}




}
