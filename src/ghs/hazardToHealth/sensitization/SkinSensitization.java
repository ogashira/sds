package ghs.hazardToHealth.sensitization;

import java.util.List;
import java.util.Map;

import csves.DownLoadCsv;
import csves.GetPath;

class SkinSensitization {

	List<String[]> listFilterdGmiccs;
	float nonListRatio;
	List<String[]> listSkinSensitization;


	SkinSensitization(List<String[]> listFilterdGmiccs, float nonListRatio){

		String filePath = GetPath.getPath("skinSensitization");
		DownLoadCsv dl = new DownLoadCsv(filePath, "shift-jis");
		listSkinSensitization = dl.getCsvData();

		this.listFilterdGmiccs = listFilterdGmiccs;
		this.nonListRatio = nonListRatio;
	}


	Map<String, List<String>> getMapSkinSensitizationCas(){

		CalcSensitization calcSensitization = new CalcSensitization(
				                          listFilterdGmiccs, listSkinSensitization);

		return calcSensitization.getMapSensitizationCas();
	}
}
