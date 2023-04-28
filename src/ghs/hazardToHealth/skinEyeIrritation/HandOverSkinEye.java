package ghs.hazardToHealth.skinEyeIrritation;

import java.util.List;
import java.util.Map;

public class HandOverSkinEye {

	private SkinIrritation skin;
	private EyeIrritation eye;

	public HandOverSkinEye(List<String[]> listFilterdGmiccs,
			                                      float nonListRatio) {
		skin = new SkinIrritation(listFilterdGmiccs, nonListRatio);
		Map<String,Float> mapSkinIrritationRatio =
				                    skin.returnMapSkinIrritationRatio();
		eye = new EyeIrritation(listFilterdGmiccs, nonListRatio,
				                                mapSkinIrritationRatio);
	}

	public List<String[]> getListSkinIrritation() {

		return skin.getListSkinIrritation();
	}


	public Map<String, String> getMapSkinIrritation() {
 		return skin.getMapSkinIrritation();
	}

	public List<String> getSkinCas() {
 		return skin.getSkinCas();
	}

	public Map<String,String> getMapEyeIrritation(){
		return eye.getMapEyeIrritation();
	}


	public List<String> getEyeCas(){
		Map<String,List<String>> mapSkinIrritationCas =
		                           	  skin.returnMapSkinIrritationCas();

		return eye.getEyeCas(mapSkinIrritationCas);
	}
 }
