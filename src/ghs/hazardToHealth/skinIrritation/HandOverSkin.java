package ghs.hazardToHealth.skinIrritation;

import java.util.List;

public class HandOverSkin {

	List<String[]> listFilterdGmiccs;
	float nonListRatio;

	public HandOverSkin(List<String[]> listFilterdGmiccs,
			                                      float noListRatio) {
		this.listFilterdGmiccs = listFilterdGmiccs;
		this.nonListRatio = nonListRatio;
	}

	public List<String[]> getListSkinIrritation() {
		SkinIrritation skin = new SkinIrritation();

		return skin.getListSkinIrritation();
	}

}
