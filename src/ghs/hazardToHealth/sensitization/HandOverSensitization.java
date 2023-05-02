package ghs.hazardToHealth.sensitization;

import java.util.List;
import java.util.Map;

public class HandOverSensitization {

	private RespiratorySensitizationGas gas;
	private RespiratorySensitizationLiquid liquid;
	private SkinSensitization skin;

	public HandOverSensitization (List<String[]> listFilterdGmiccs,
			                                      float nonListRatio) {

		skin = new SkinSensitization(listFilterdGmiccs, nonListRatio);
		/*
		liquid = new RespiratorySensitizationLiquid(listFilterdGmiccs,
				                  nonListRatio, mapSkinIrritationRatio);
		gas = new RespiratorySensitizationGas(listFilterdGmiccs,
				                  nonListRatio, mapSkinIrritationRatio);
				                  */
	}

	public Map<String, List<String>> getMapSkinSensitizationCas() {
 		return skin.getMapSkinSensitizationCas();
	}

	/*
	public Map<String, String> getMapSkinSensitization() {
 		return skin.getMapSkinSensitization();
	}


	public Map<String,String> getMapLiquidSensitization(){
		return liquid.getMapLiquidSensitization();
	}

	public List<String> getLiquidSensitizationCas(){
		return liquid.getLiquidSensitizationCas();
	}

	public Map<String,String> getMapGasSensitization(){
		return liquid.getMapGasSensitization();
	}

	public List<String> getGasSensitizationCas(){
		return liquid.getGasSensitizationCas();
	}
	*/
}
