package ghs.hazardToHealth.exposure;

import java.util.List;
import java.util.Map;

import csves.DownLoadCsv;
import csves.GetPath;

public class Single {

	private float nonListRatio;
	private List<String[]> listSingle;
	private CalcExposure calcExposure;

	Single(List<String[]> listFilterdGmiccs, float nonListRatio) {

		String filePath = GetPath.getPath("single");
		DownLoadCsv dl = new DownLoadCsv(filePath, "shift-jis");
		listSingle = dl.getCsvData();

		this.nonListRatio = nonListRatio;

		calcExposure = new CalcExposure(
				                      listFilterdGmiccs, listSingle);
	}


	Map<String,String[]> getMapKubunOrganCas(){
		return calcExposure.getMapKubunOrganCas();

	}

	/*
	Map<String, List<String>> getMapSkinSensitizationCas() {

		return calcSensitization.getMapSensitizationCas();
	}


	Map<String, String> getMapSkinSensitization() {

		return calcSensitization.getMapSensitization(nonListRatio);
	}
	*/
}
