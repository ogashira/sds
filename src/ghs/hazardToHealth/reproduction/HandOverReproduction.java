package ghs.hazardToHealth.reproduction;

import java.util.List;
import java.util.Map;

public class HandOverReproduction {


	private Mutagenicity mutagenicity;
	private Carcinogenic carcinogenic;
	private ReproductiveToxicity reproductiveToxicity;
	private Milk milk;


	public HandOverReproduction(List<String[]> listFilterdGmiccs,
			float nonListRatio) {

		mutagenicity = new Mutagenicity(listFilterdGmiccs,
				                                        nonListRatio);
		carcinogenic = new Carcinogenic(listFilterdGmiccs,
				                                        nonListRatio);
		reproductiveToxicity = new ReproductiveToxicity(
				                     listFilterdGmiccs, nonListRatio);
		milk = new Milk(listFilterdGmiccs, nonListRatio);

	}

	public Map<String, List<String>> getMapMutagenicityCas(){
		return mutagenicity.getMapMutagenicityCas();
	}

	public Map<String, String> getMapMutagenicity(){
		return mutagenicity.getMapMutagenicity();
	}


	public Map<String, List<String>> getMapCarcinogenicCas(){
		return carcinogenic.getMapCarcinogenicCas();
	}

	public Map<String, String> getMapCarcinogenic(){
		return carcinogenic.getMapCarcinogenic();
	}

	public Map<String, List<String>> getMapReproductiveToxicityCas() {
		return reproductiveToxicity.getMapReproductiveToxicityCas();
	}

	public Map<String, String> getMapReproductiveToxicity() {
		return reproductiveToxicity.getMapReproductiveToxicity();
	}

	public Map<String, List<String>> getMapMilkCas() {
		return milk.getMapMilkCas();
	}

	public Map<String, String> getMapMilk() {
		return milk.getMapMilk();
	}
}
