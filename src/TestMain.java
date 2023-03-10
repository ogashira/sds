import java.util.List;

import ghs.hazardToHealth.acuteToxicity.HandOverToxicity;

public class TestMain {

	public static void main(String[] args) {
		HandOverToxicity handOver = new HandOverToxicity();
		List<String[]> listOral = handOver.getListOral();

		for (String[] line : listOral) {
			for(String str : line) {
				System.out.print(str + ", ");
			}
			System.out.println();
		}
	}

}
