package excels;

import java.util.List;

import components.CreateComponent;
import excels.formats.FormatObjFactory;
import excels.formats.IFSdsFormat;
import ghs.HandOverGhs;
import print.DataPrint;
import structures.StructInputForm;
import structures.StructNite;
import structures.StructPhysicalData;
import structures.StructSolDb;
import structures.StructTableForLabel;
import structures.StructTableForNotice;
import structures.StructUnInfo;

public class ABSExcelWork {
	protected StructInputForm inputForm;
	protected IFSdsFormat sdsFormat;
	protected HandOverGhs handOverGhs;
	protected List<StructSolDb> resultDb;
    protected List<StructSolDb> listStructSol;
    protected List<StructTableForLabel> tableForLabel;
    protected List<StructTableForNotice> tableForNotice;
	protected List<StructPhysicalData> listPhysicalData;
	protected StructUnInfo unInfo;
	protected List<StructNite> multiStructNite;
	protected CreateComponent createComponent;

	protected DataPrint dataPrint;


	ABSExcelWork(StructInputForm inputForm) {

		// ↓ これの順番を変えるな！
		this.inputForm = inputForm;
    	createComponent = new CreateComponent(inputForm);
		listStructSol = this.getListStructSol();
		resultDb = this.getResultDb();
		listPhysicalData = this.getListPhysicalData();
		tableForNotice = this.getTableForNotice();
		tableForLabel = this.getTableForLabel();
		multiStructNite = this.getMultiStructNite();
		dataPrint = new DataPrint();
		unInfo = new StructUnInfo();


		//inputFormに応じて、インスタンス化するｸﾗｽを決める sdsFormat
		// ippan or yusei or bpo or metal
		sdsFormat = FormatObjFactory.create(inputForm);

		float flashPoint = 9999;
		float boilingPoint = 9999;
		float ignitionPoint = 9999;

		for(StructPhysicalData line : listPhysicalData) {
			if (line.item.equals("引火点")) {
				flashPoint = line.value;
			}
			if (line.item.equals("沸点")) {
				boilingPoint = line.value;
			}
			if (line.item.equals("発火点")) {
				ignitionPoint = line.value;
			}
		}

		System.out.println(flashPoint + "," + boilingPoint + "," + ignitionPoint);
		/*
		 * Single, -MT- ならば、resultDbを与えて、固体をインスタンス化する
		 * そうでなければ、flashPoint, boilingPoint を与えて液体を
		 * インスタンス化する。
		 */
		if(inputForm.singleMixture.equals("Single") &&
				                            inputForm.hinban.contains("-MT-")) {
			handOverGhs = new HandOverGhs(resultDb);
		}else {
			handOverGhs = new HandOverGhs(flashPoint, boilingPoint, ignitionPoint);
		}
	}

	private List<StructSolDb> getResultDb(){
		return createComponent.createResultDb();
	}

	private List<StructSolDb> getListStructSol(){
		return createComponent.createListStructSol();
	}

	private List<StructPhysicalData> getListPhysicalData(){
		return createComponent.createListPhysicalData();
	}

	private List<StructTableForNotice> getTableForNotice(){
		return createComponent.createTableForNotice();
	}

	private List<StructTableForLabel> getTableForLabel(){
		return createComponent.createTableForLabel();
	}

	private List<StructNite> getMultiStructNite(){
		return createComponent.createMultiStructNite();
	}
}
