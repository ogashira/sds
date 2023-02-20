import java.util.Map;

import ghs.physicalHazards.HandOver;

public class TestMain {

	public static void main(String[] args) {
		HandOver handOver = new HandOver();
		Map<String, String> physicalHazardsMap = handOver.getPhysicalHazardsMap();

		for(Map.Entry<String, String> entry : physicalHazardsMap.entrySet()) {
			System.out.print(entry.getKey() + ":");
			System.out.println(entry.getValue());
		}

	}

}
