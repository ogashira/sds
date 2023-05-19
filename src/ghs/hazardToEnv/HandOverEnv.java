package ghs.hazardToEnv;

import java.util.List;
import java.util.Map;

import print.DataPrint;

public class HandOverEnv {

	private List<String[]> listFilterdGmiccs;
	private float nonListRatio;
	private ShortTarm shortTarm;

	public HandOverEnv(List<String[]> listFilterdGmiccs, float nonListRatio) {
		this.listFilterdGmiccs = listFilterdGmiccs;
		this.nonListRatio = nonListRatio;

		shortTarm = new ShortTarm(listFilterdGmiccs, nonListRatio);

		// TODO 後で消す
		Map<String,List<String[]>> mapKubunRatioMulti = shortTarm.getMapKubunRatioMulti();
		DataPrint print = new DataPrint();
		print.printMapStringListArray(mapKubunRatioMulti);


	}



}
