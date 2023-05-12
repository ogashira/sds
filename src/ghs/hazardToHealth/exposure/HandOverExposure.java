package ghs.hazardToHealth.exposure;

import java.util.List;
import java.util.Map;

public class HandOverExposure {

	private Single single;
	private Repeat repeat;


	public HandOverExposure(List<String[]> listFilterdGmiccs,
			                                               float nonListRatio) {

		single = new Single(listFilterdGmiccs, nonListRatio);
	//	repeat = new Repeat(listFilterdGmiccs, nonListRatio);

	}

	public Map<String,String[]> getMapKubunOrganCasSingle(){
		return single.getMapKubunOrganCas();

	}

	//public Map<String,String[]> getMapKubunOrganCasRepeat(){
	//	return repeat.getMapKubunOrganCas();
	//}
	/*
	public Map<String, List<String>> getMapMutagenicityCas(){
		return mutagenicity.getMapMutagenicityCas();
	}

	public Map<String, String> getMapMutagenicity(){
		return mutagenicity.getMapMutagenicity();
	}
	*/


}
