package ghs.hazardToHealth.reproduction;

import java.util.List;
import java.util.Map;

import csves.DownLoadCsv;
import csves.GetPath;
import ghs.hazardToHealth.sensitization.CalcSensitization;


public class Carcinogenic {
	private float nonListRatio;
	private List<String[]> listCarcinogenic;
	private CalcSensitization calcSensitization;

	Carcinogenic(List<String[]> listFilterdGmiccs, float nonListRatio) {

		String filePath = GetPath.getPath("carcinogenic");
		DownLoadCsv dl = new DownLoadCsv(filePath, "shift-jis");
		listCarcinogenic = dl.getCsvData();

		this.nonListRatio = nonListRatio;

		calcSensitization = new CalcSensitization(
				                    listFilterdGmiccs, listCarcinogenic);
	}


	Map<String, List<String>> getMapCarcinogenicCas() {

		return calcSensitization.getMapSensitizationCas();
	}


	Map<String, String> getMapCarcinogenic() {

		return calcSensitization.getMapSensitization(nonListRatio);
	}

}
