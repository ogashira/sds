package ghs.hazardToEnv;

import java.util.List;
import java.util.Map;

import csves.DownLoadCsv;
import csves.GetPath;

class ShortTarm {
	private List<String[]> listFilterdGmiccs;
	private float nonListRatio;
	private List<String[]> listShort;
	private float unknownRatio;


	ShortTarm(List<String[]> listFilterdGmiccs, float nonListRatio){
		this.listFilterdGmiccs = listFilterdGmiccs;

		String filePath = GetPath.getPath("short");
		DownLoadCsv dl = new DownLoadCsv(filePath, "shift-jis");
		listShort = dl.getCsvData();

		//unknownRatioを求めておく

		//区分の列番(表のlast2に記載)区分列番:110, 乗率列番:122
		int retuban = Integer.parseInt(
				            listShort.get(1)[listShort.get(0).length -2]);
		//gmiccsの列indexを求める
		int dataInfo = retuban -1; //区分あり、分類できない などの情報 列:47=index:46
		float nonRatio = 0f;
		for(String[] line : listFilterdGmiccs) {
			if(line[dataInfo].equals("分類できない")
					    || line[dataInfo].equals("")
					    || line[dataInfo] == null) {
				nonRatio += Float.parseFloat(line[line.length -1 ]);
			}
		}
		unknownRatio = nonListRatio + nonRatio;
	}

	Map<String, List<String[]>> getMapKubunRatioMulti(){
		CalcEnv calcEnv = new CalcEnv(listShort);
		return calcEnv.getMapKubunRatioMulti(listFilterdGmiccs);
	}




}
