import java.util.List;

import ghs.hazardToHealth.HandOverHealth;

public class TestMain {

	public static void main(String[] args) {
		HandOverHealth handOver = new HandOverHealth();
		List<String[]> listGmiccsRegistered = handOver.getListGmiccsRegistered();

		for (int i = 0; i < 10; i++) {
			for(String str : listGmiccsRegistered.get(i)) {
				System.out.print(str + ", ");
			}
			System.out.println();
		}
	}

}
