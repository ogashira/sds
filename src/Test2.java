import java.util.HashMap;
import java.util.Map;

public class Test2 {

	public static void main(String[] args) {
		/*
		HandOverSkin handOver = new HandOverSkin();
		List<String[]> listSkinIrritation = handOver.getListSkinIrritation();
		
		for(String[] line : listSkinIrritation) {
			for(String str : line) {
				System.out.print(str + ",");
			}
			System.out.println();
		}
		*/

		Map<String, float[]> test = new HashMap<>();
		Map<String, float[]> test2 = new HashMap<>();

		float arrFloat[] = new float[2];
		arrFloat[0] = 3.4f;
		arrFloat[1] = 1.2f;
		test.put("test1", arrFloat);

		arrFloat[0] = 1.1f;
		arrFloat[1] = 0.01f;
		test2.put("test2", arrFloat);

		float[] t1 = test.get("test1");
		float[] t2 = test2.get("test2");

		System.out.println(t1[0]);
		System.out.println(t2[0]);
	}

}