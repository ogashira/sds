package ghs.hazardToHealth.sensitization;

import java.util.List;
import java.util.Map;

public class HandOverSensitization {

	private RespiratorySensitizationGas gas;
	private RespiratorySensitizationLiquid liquid;
	private SkinSensitization skin;

	public HandOverSensitization(List<String[]> listFilterdGmiccs,
			float nonListRatio) {

		liquid = new RespiratorySensitizationLiquid(listFilterdGmiccs,
				                                        nonListRatio);
		gas = new RespiratorySensitizationGas(listFilterdGmiccs,
				                                        nonListRatio);
		skin = new SkinSensitization(listFilterdGmiccs, nonListRatio);

		/*
		gas = new RespiratorySensitizationGas(listFilterdGmiccs,
				                  nonListRatio, mapSkinIrritationRatio);
				                  */
	}

	public Map<String, List<String>> getMapLiquidSensitizationCas(){
		return liquid.getMapLiquidSensitizationCas();
	}

	public Map<String, String> getMapLiquidSensitization(){
		return liquid.getMapLiquidSensitization();
	}


	public Map<String, List<String>> getMapGasSensitizationCas(){
		return gas.getMapGasSensitizationCas();
	}

	public Map<String, String> getMapGasSensitization(){
		return gas.getMapGasSensitization();
	}

	public Map<String, List<String>> getMapSkinSensitizationCas() {
		return skin.getMapSkinSensitizationCas();
	}

	public Map<String, String> getMapSkinSensitization() {
		return skin.getMapSkinSensitization();
	}
}
