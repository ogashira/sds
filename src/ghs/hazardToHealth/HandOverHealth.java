package ghs.hazardToHealth;

import java.util.List;
import java.util.Map;

import ghs.hazardToHealth.acuteToxicity.HandOverToxicity;
import ghs.hazardToHealth.skinIrritation.HandOverSkin;
import structures.StructSolDb;

public class HandOverHealth {

	List<String[]> listFilterdGmiccs;
	List<StructSolDb> listStructSol;
	float nonListRatio;
	HandOverToxicity handOverToxicity;
	HandOverSkin handOverSkin;



	public HandOverHealth(List<StructSolDb> listStructSol) {

		this.listStructSol = listStructSol;
		GmiccsRegistered gmiccsRegistered = new GmiccsRegistered();
		listFilterdGmiccs = gmiccsRegistered. getFilterdGmiccs(
				                                                 listStructSol);
		nonListRatio = gmiccsRegistered.getNonListRatio();

		handOverToxicity = new HandOverToxicity(
				                              listFilterdGmiccs, nonListRatio);
		handOverSkin = new HandOverSkin(listFilterdGmiccs, nonListRatio);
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
}
