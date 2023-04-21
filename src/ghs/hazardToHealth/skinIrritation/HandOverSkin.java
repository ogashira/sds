package ghs.hazardToHealth.skinIrritation;

import java.util.List;
import java.util.Map;

public class HandOverSkin {

	private List<String[]> listFilterdGmiccs;
	private float nonListRatio;
	private SkinIrritation skin;

	public HandOverSkin(List<String[]> listFilterdGmiccs,
			                                      float nonListRatio) {
		this.listFilterdGmiccs = listFilterdGmiccs;
		this.nonListRatio = nonListRatio;
		skin = new SkinIrritation(listFilterdGmiccs, nonListRatio);
	}

	public List<String[]> getListSkinIrritation() {

		return skin.getListSkinIrritation();
	}


	public Map<String, Float> getMapSkinIrritationRatio() {
		Map<String, Float> mapSkinIrritationRatio = skin.getMapSkinIrritationRatio();
 		return mapSkinIrritationRatio;
	}

	public Map<String, List<String>> getMapSkinIrritationCas() {
		Map<String, List<String>> mapSkinIrritationCas = skin.getMapSkinIrritationCas();
 		return mapSkinIrritationCas;
	}
}
