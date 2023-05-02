package ghs.hazardToHealth;

import java.util.List;
import java.util.Map;

import ghs.hazardToHealth.acuteToxicity.HandOverToxicity;
import ghs.hazardToHealth.sensitization.HandOverSensitization;
import ghs.hazardToHealth.skinEyeIrritation.HandOverSkinEye;
import structures.StructSolDb;

public class HandOverHealth {

	private List<String[]> listFilterdGmiccs;
	private float nonListRatio;
	private HandOverToxicity handOverToxicity;
	private HandOverSkinEye handOverSkinEye;
	private HandOverSensitization handOverSensitization;



	public HandOverHealth(List<StructSolDb> listStructSol) {

		GmiccsRegistered gmiccsRegistered = new GmiccsRegistered();
		listFilterdGmiccs = gmiccsRegistered. getFilterdGmiccs(
				                                                 listStructSol);
		//gmiccsRegisteredに載っていない原料のratio(float)
		nonListRatio = gmiccsRegistered.getNonListRatio();

		handOverToxicity = new HandOverToxicity(
				                              listFilterdGmiccs, nonListRatio);
		handOverSkinEye = new HandOverSkinEye(listFilterdGmiccs, nonListRatio);
		handOverSensitization = new HandOverSensitization(
				                              listFilterdGmiccs, nonListRatio);


	}



	public List<String[]> getListFilterdGmiccs() {

		return  listFilterdGmiccs;
	}


	public float getNonListRatio() {
		return nonListRatio;
	}



	public Map<String, String> getMapOral() {
		return handOverToxicity.getMapOral();
	}

	public Map<String, String> getMapTransdermal() {
		return handOverToxicity.getMapTransdermal();
	}

	public Map<String, String> getMapInhalationGas() {
		return handOverToxicity.getMapInhalationGas();
	}

	public Map<String, String> getMapInhalationSteam() {
		return handOverToxicity.getMapInhalationSteam();
	}

	public Map<String, String> getMapInhalationDust() {
		return handOverToxicity.getMapInhalationDust();
	}

	public Map<String, String> getMapSkinIrritation() {
 		return handOverSkinEye.getMapSkinIrritation();
	}

	public List<String> getSkinCas() {
 		return handOverSkinEye.getSkinCas();
	}

	public Map<String, String> getMapEyeIrritation() {
 		return handOverSkinEye.getMapEyeIrritation();
	}

	public List<String> getEyeCas() {
 		return handOverSkinEye.getEyeCas();
	}

	public Map<String, List<String>> getMapSkinSensitizationCas() {
 		return handOverSensitization.getMapSkinSensitizationCas();
	}

}
