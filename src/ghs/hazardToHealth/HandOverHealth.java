package ghs.hazardToHealth;

import java.util.List;
import java.util.Map;

import ghs.hazardToHealth.acuteToxicity.HandOverToxicity;
import ghs.hazardToHealth.aspirationHazard.HandOverAspiration;
import ghs.hazardToHealth.exposure.HandOverExposure;
import ghs.hazardToHealth.reproduction.HandOverReproduction;
import ghs.hazardToHealth.sensitization.HandOverSensitization;
import ghs.hazardToHealth.skinEyeIrritation.HandOverSkinEye;
import structures.StructSolDb;

public class HandOverHealth {

	private List<String[]> listFilterdGmiccs;
	private float nonListRatio;
	private HandOverToxicity handOverToxicity;
	private HandOverSkinEye handOverSkinEye;
	private HandOverSensitization handOverSensitization;
	private HandOverReproduction handOverReproduction;
	private HandOverExposure handOverExposure;

	public HandOverHealth(List<StructSolDb> listStructSol) {

		GmiccsRegistered gmiccsRegistered = new GmiccsRegistered();
		listFilterdGmiccs = gmiccsRegistered.getFilterdGmiccs(
				listStructSol);
		//gmiccsRegisteredに載っていない原料のratio(float)
		nonListRatio = gmiccsRegistered.getNonListRatio();

		handOverToxicity = new HandOverToxicity(
				                              listFilterdGmiccs, nonListRatio);
		handOverSkinEye = new HandOverSkinEye(listFilterdGmiccs, nonListRatio);
		handOverSensitization = new HandOverSensitization(
				                              listFilterdGmiccs, nonListRatio);
		handOverReproduction = new HandOverReproduction(
				                              listFilterdGmiccs, nonListRatio);
		handOverExposure = new HandOverExposure(
				                              listFilterdGmiccs, nonListRatio);

	}

	public List<String[]> getListFilterdGmiccs() {

		return listFilterdGmiccs;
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


	public Map<String, List<String>> getMapLiquidSensitizationCas() {
		return handOverSensitization.getMapLiquidSensitizationCas();
	}

	public Map<String, String> getMapLiquidSensitization() {
		return handOverSensitization.getMapLiquidSensitization();
	}

	public Map<String, List<String>> getMapGasSensitizationCas() {
		return handOverSensitization.getMapGasSensitizationCas();
	}
	public Map<String, String> getMapGasSensitization() {
		return handOverSensitization.getMapGasSensitization();
	}

	public Map<String, List<String>> getMapSkinSensitizationCas() {
		return handOverSensitization.getMapSkinSensitizationCas();
	}
	public Map<String, String> getMapSkinSensitization() {
		return handOverSensitization.getMapSkinSensitization();
	}


	public Map<String, List<String>> getMapMutagenicityCas() {
		return handOverReproduction.getMapMutagenicityCas();
	}
	public Map<String, String> getMapMutagenicity() {
		return handOverReproduction.getMapMutagenicity();
	}
	public Map<String, List<String>> getMapCarcinogenicCas() {
		return handOverReproduction.getMapCarcinogenicCas();
	}
	public Map<String, String> getMapCarcinogenic() {
		return handOverReproduction.getMapCarcinogenic();
	}
	public Map<String, List<String>> getMapReproductiveToxicityCas() {
		return handOverReproduction.getMapReproductiveToxicityCas();
	}
	public Map<String, String> getMapReproductiveToxicity() {
		return handOverReproduction.getMapReproductiveToxicity();
	}
	public Map<String, List<String>> getMapMilkCas() {
		return handOverReproduction.getMapMilkCas();
	}
	public Map<String, String> getMapMilk() {
		return handOverReproduction.getMapMilk();
	}


	public Map<String, List<String[]>> getMapKubunOrganCasSingle() {
		return handOverExposure.getMapKubunOrganCasSingle();
	}

	public Map<String, String> getMapSingle1(){
		return handOverExposure.getMapSingle1();
	}
	public Map<String, String> getMapSingle2(){
		return handOverExposure.getMapSingle2();
	}
	public Map<String, String> getMapSingle3(){
		return handOverExposure.getMapSingle3();
	}

	public List<String> getListOrganSingle1(){
		return handOverExposure.getListOrganSingle1();
	}
	public List<String> getListOrganSingle2(){
		return handOverExposure.getListOrganSingle2();
	}
	public List<String> getListOrganSingle3(){
		return handOverExposure.getListOrganSingle3();
	}
	public List<String> getListCasSingle1(){
		return handOverExposure.getListCasSingle1();
	}
	public List<String> getListCasSingle2(){
		return handOverExposure.getListCasSingle2();
	}
	public List<String> getListCasSingle3(){
		return handOverExposure.getListCasSingle3();
	}


	public Map<String, String> getMapRepeat1(){
		return handOverExposure.getMapRepeat1();
	}
	public Map<String, String> getMapRepeat2(){
		return handOverExposure.getMapRepeat2();
	}
	public List<String> getListOrganRepeat1(){
		return handOverExposure.getListOrganRepeat1();
	}
	public List<String> getListOrganRepeat2(){
		return handOverExposure.getListOrganRepeat2();
	}
	public List<String> getListCasRepeat1(){
		return handOverExposure.getListCasRepeat1();
	}
	public List<String> getListCasRepeat2(){
		return handOverExposure.getListCasRepeat2();
	}


	public Map<String, String> getMapAspiration(){
		HandOverAspiration handOverAspiration = new HandOverAspiration();
		return handOverAspiration.getMapAspiration();
	}

}
