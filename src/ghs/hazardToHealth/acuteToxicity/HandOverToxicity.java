package ghs.hazardToHealth.acuteToxicity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HandOverToxicity {

	List<String[]> listFilterdGmiccs;
	float nonListRatio;
	float unknownRatio;
	float ateMix;


	public HandOverToxicity(List<String[]> listFilterdGmiccs,
			                                  float nonListRatio) {
		this.listFilterdGmiccs = listFilterdGmiccs;
		this.nonListRatio = nonListRatio;
	}



	public Map<String, String> getMapOral() {
		Map<String, String> mapOral = new HashMap<>();
		ABSAcuteToxicity oral = new Oral(listFilterdGmiccs, nonListRatio);

		mapOral = oral.getMapToxicity();

		return mapOral;
	}


	public Map<String, String> getMapTransdermal() {
		Map<String, String> mapTransdermal = new HashMap<>();
		ABSAcuteToxicity transdermal = new Transdermal(listFilterdGmiccs,
				                                                nonListRatio);

		mapTransdermal = transdermal.getMapToxicity();

		return mapTransdermal;
	}


	public Map<String, String> getMapInhalationGas() {
		Map<String, String> mapInhalationGas = new HashMap<>();
		ABSAcuteToxicity inhalationGas = new InhalationGas(listFilterdGmiccs,
				                                                  nonListRatio);

		mapInhalationGas = inhalationGas.getMapToxicity();

		return mapInhalationGas;
	}


	public Map<String, String> getMapInhalationSteam() {
		Map<String, String> mapInhalationSteam = new HashMap<>();
		ABSAcuteToxicity inhalationSteam = new InhalationSteam(
				                               listFilterdGmiccs, nonListRatio);

		mapInhalationSteam = inhalationSteam.getMapToxicity();

		return mapInhalationSteam;
	}


	public Map<String, String> getMapInhalationDust() {
		Map<String, String> mapInhalationDust = new HashMap<>();
		ABSAcuteToxicity inhalationDust = new InhalationDust(
				                               listFilterdGmiccs, nonListRatio);

		mapInhalationDust = inhalationDust.getMapToxicity();

		return mapInhalationDust;
	}
}
