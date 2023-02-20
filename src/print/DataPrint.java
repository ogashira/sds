package print;

import java.util.List;

import structures.StructInputForm;
import structures.StructNite;
import structures.StructPhysicalData;
import structures.StructSolDb;
import structures.StructTableForLabel;
import structures.StructTableForNotice;
import structures.StructUnInfo;

public class DataPrint {

	public void printResultDb(List<StructSolDb> resultDb) {

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("resultDb");
        System.out.println();


        for(StructSolDb line : resultDb){
			System.out.print(line.hinban + ", ");
			System.out.print(line.ratio + ", ");
			System.out.print(line.zokuNo + ", ");
			System.out.print(line.hinmei + ", ");
			System.out.print(line.sdsDisplayName + ", ");
			System.out.print(line.casNo + ", ");
			System.out.print(line.rouan + ", ");
			System.out.print(line.rouanMin + ", ");
			System.out.print(line.prtr + ", ");
			System.out.print(line.prtrMin + ", ");
			System.out.print(line.flashPoint + ", ");
			System.out.print(line.ignitionPoint + ", ");
			System.out.print(line.expLowerLimit + ", ");
			System.out.print(line.expUpperLimit + ", ");
			System.out.print(line.boilPoint + ", ");
			System.out.print(line.vaporPressure + ", ");
			System.out.print(line.steamSg + ", ");
			System.out.print(line.evaporationRate + ", ");
			System.out.print(line.oshaPel + ", ");
			System.out.print(line.acgih + ", ");
			System.out.print(line.niSsanEi + ", ");
			System.out.print(line.ld50 + ", ");
			System.out.print(line.counter + ", ");
			System.out.print(line.nittokouName + ", ");
			System.out.print(line.nittokouEng + ", ");
			System.out.print(line.sdsNameEng + ", ");
			System.out.print(line.rouanTuuti + ", ");
			System.out.print(line.jap + ", ");
			System.out.print(line.chn + ", ");
			System.out.print(line.kasinhouNo + ", ");
			System.out.print(line.kasinhouType + ", ");
			System.out.print(line.prtrNo5 + ", ");
			System.out.print(line.prtrBunrui4 + ", ");
			System.out.print(line.prtrBunrui5 + ", ");
			System.out.print(line.tokkasokuKubun + ", ");
			System.out.print(line.tokkasokuNo + ", ");
			System.out.print(line.tokkasokuTargetRange + ", ");
			System.out.print(line.kanriNoudo + ", ");
			System.out.print(line.displayMin + ", ");
			System.out.print(line.yuukisokuKubun + ", ");
			System.out.print(line.yuukisokuNo + ", ");
			System.out.print(line.dokugekiBunrui + ", ");
			System.out.print(line.dokugekiNo + ", ");
			System.out.print(line.unNo + ", ");
			System.out.print(line.unClass + ", ");
			System.out.print(line.unName + ", ");
			System.out.print(line.hsCode + ", ");
			System.out.print(line.update + ", ");

			System.out.println();
        }
	}

	public void printInputForm(StructInputForm inputForm) {

		System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
		System.out.println("inputForm");
		System.out.println();

		System.out.println(inputForm.tantou);
		System.out.println(inputForm.hinban);
		System.out.println(inputForm.displayName);
		System.out.println(inputForm.SG);
		System.out.println(inputForm.paintAppe);
		System.out.println(inputForm.paintType);
		System.out.println(inputForm.singleMixture);
		System.out.println(inputForm.ghsBunrui);
		System.out.println(inputForm.ghsNo);
		System.out.println(inputForm.ghsYouki);
		System.out.println(inputForm.ghsName);
		System.out.println(inputForm.isNiteScraping);
		System.out.println(inputForm.renewalDeadline);
	}

	public void printListStructSol(List<StructSolDb> listStructSol) {

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("listStructSol");
        System.out.println();


        for(StructSolDb line : listStructSol){
			System.out.print(line.hinban + ", ");
			System.out.print(line.ratio + ", ");
			System.out.print(line.zokuNo + ", ");
			System.out.print(line.hinmei + ", ");
			System.out.print(line.sdsDisplayName + ", ");
			System.out.print(line.casNo + ", ");
			System.out.print(line.rouan + ", ");
			System.out.print(line.rouanMin + ", ");
			System.out.print(line.prtr + ", ");
			System.out.print(line.prtrMin + ", ");
			System.out.print(line.flashPoint + ", ");
			System.out.print(line.ignitionPoint + ", ");
			System.out.print(line.expLowerLimit + ", ");
			System.out.print(line.expUpperLimit + ", ");
			System.out.print(line.boilPoint + ", ");
			System.out.print(line.vaporPressure + ", ");
			System.out.print(line.steamSg + ", ");
			System.out.print(line.evaporationRate + ", ");
			System.out.print(line.oshaPel + ", ");
			System.out.print(line.acgih + ", ");
			System.out.print(line.niSsanEi + ", ");
			System.out.print(line.ld50 + ", ");
			System.out.print(line.counter + ", ");
			System.out.print(line.nittokouName + ", ");
			System.out.print(line.nittokouEng + ", ");
			System.out.print(line.sdsNameEng + ", ");
			System.out.print(line.rouanTuuti + ", ");
			System.out.print(line.jap + ", ");
			System.out.print(line.chn + ", ");
			System.out.print(line.kasinhouNo + ", ");
			System.out.print(line.kasinhouType + ", ");
			System.out.print(line.prtrNo5 + ", ");
			System.out.print(line.prtrBunrui4 + ", ");
			System.out.print(line.prtrBunrui5 + ", ");
			System.out.print(line.tokkasokuKubun + ", ");
			System.out.print(line.tokkasokuNo + ", ");
			System.out.print(line.tokkasokuTargetRange + ", ");
			System.out.print(line.kanriNoudo + ", ");
			System.out.print(line.displayMin + ", ");
			System.out.print(line.yuukisokuKubun + ", ");
			System.out.print(line.yuukisokuNo + ", ");
			System.out.print(line.dokugekiBunrui + ", ");
			System.out.print(line.dokugekiNo + ", ");
			System.out.print(line.unNo + ", ");
			System.out.print(line.unClass + ", ");
			System.out.print(line.unName + ", ");
			System.out.print(line.hsCode + ", ");
			System.out.print(line.update + ", ");

			System.out.println();
        }
	}

	public void printTableForLabel(List<StructTableForLabel> tableForLabel) {

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("tableForLabel");
        System.out.println();
        for(StructTableForLabel line : tableForLabel){
			System.out.print(line.hinban + ", ");
			System.out.print(line.casNo + ", ");
			System.out.print(line.component + ", ");
			System.out.print(line.contentRate + ", ");
			System.out.print(line.isDisplay + ", ");
			System.out.print(line.eng + ", ");
			System.out.print(line.chn + ", ");
			System.out.print(line.vet + ", ");
			System.out.println();
        }
	}


	public void printTableForNotice(List<StructTableForNotice> tableForNotice) {

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("tableForNotice");
        System.out.println();
        for(StructTableForNotice line : tableForNotice){
			System.out.print(line.component + ", ");
			System.out.print(line.contentRate + ", ");
			System.out.print(line.casNo + ", ");
			System.out.print(line.aneihouNo + ", ");
			System.out.print(line.prtrNo + ", ");
			System.out.print(line.kasinhouNo + ", ");
			System.out.print(line.zokuNo + ", ");
			System.out.println();
        }
	}


	public void printListPhysicalData(List<StructPhysicalData> listPhysicalData) {
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("物理化学情報");
        System.out.println();
        for(StructPhysicalData physicalData: listPhysicalData){
            System.out.print(physicalData.item + ",");
            System.out.print(physicalData.value + ",");
            System.out.print(physicalData.applicableSolvent + ",");
            System.out.println();
        }

	}



	public void printUnInfo(StructUnInfo unInfo) {
        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("unInfo");
        System.out.println();
		System.out.println(unInfo.unNo);
		System.out.println(unInfo.unName);
		System.out.println(unInfo.unClass);
		System.out.println(unInfo.unYouki);
	}


	public void printMultiStructNite(List<StructNite> multiStructNite) {

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
        System.out.println("multiStructNite");
        System.out.println();

        if(multiStructNite == null) {
        	System.out.println("multiStructNite is null");
        }else {
			for(StructNite line: multiStructNite){
				System.out.print(line.casNo + ", ");
				System.out.print(line.kasinhouNo + ", ");
				System.out.print(line.kasinhouType + ", ");
				System.out.print(line.prtrNo4 + ", ");
				System.out.print(line.prtrNo5 + ", ");
				System.out.print(line.prtrBunrui4 + ", ");
				System.out.print(line.prtrBunrui5 + ", ");
				System.out.print(line.aneihouNo + ", ");
				System.out.print(line.rangeOfDisplay + ", ");
				System.out.print(line.rangeOfNotification + ", ");
				System.out.print(line.tokkasokuKubun + ", ");
				System.out.print(line.tokkasokuNo + ", ");
				System.out.print(line.tokkasokuTargetRange + ", ");
				System.out.print(line.yuukisokuKubun + ", ");
				System.out.print(line.yuukisokuNo + ", ");
				System.out.print(line.kanriNoudo + ", ");
				System.out.print(line.dokugekiBunrui + ", ");
				System.out.print(line.dokugekiNo + ", ");
				System.out.print(line.unNo + ", ");
				System.out.print(line.unClass + ", ");
				System.out.print(line.unName + ", ");
				System.out.print(line.hsCode + ", ");
				System.out.print(line.niSsanEiPpm + ", ");
				System.out.print(line.niSsanEiMgParM3 + ", ");
				System.out.print(line.ratio + ", ");
				System.out.print(line.sdsDisplayName + ", ");
				System.out.print(line.update + ", ");
				System.out.print(line.isSuccess + ", ");

				System.out.println();
			}
        }
	}
}
