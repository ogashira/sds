package ghs.hazardToEnv;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class CalcEnv {

	private List<String[]> listEnv;//listShort or listLong


	CalcEnv(List<String[]> listEnv) {
		this.listEnv = listEnv;
	}

	Map<String, List<String[]>> getMapKubunRatioMulti(
			                                  List<String[]> listFilterdGmiccs){
		Map<String, List<String[]>> mapKubunRatioMulti = new HashMap<>();
		int kubunIndex = Integer.parseInt(
				              listEnv.get(1)[listEnv.get(0).length -2]) -1;
		int multiIndex = Integer.parseInt(
				              listEnv.get(1)[listEnv.get(0).length -1]) -1;
		int ratioIndex = listFilterdGmiccs.get(0).length -1 ; //Gmiccsの最後の列

		for(String[] line : listFilterdGmiccs) {
			String kubun = line[kubunIndex];
			String multi = line[multiIndex];
			String ratio = line[ratioIndex];
			String[] ratioMulti = {ratio, multi};
			System.out.println(ratioMulti[1].equals(""));

			if(mapKubunRatioMulti.get(kubun) == null) {
				List<String[]> listRatioMulti = new ArrayList<>();
				listRatioMulti.add(ratioMulti);
				mapKubunRatioMulti.put(kubun, listRatioMulti);
			}else {
				List<String[]> tempList = mapKubunRatioMulti.get(kubun);
				tempList.add(ratioMulti);
				mapKubunRatioMulti.put(kubun, tempList );
			}



		}

		return mapKubunRatioMulti;
	}

}
