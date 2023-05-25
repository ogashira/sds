import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test2 {

	public static void main(String[] args) {
		/*

		*/
		Map<String, List<String>> maptest = new HashMap<>();
		List<String> list = new ArrayList<>();

		//list.add("a");

		maptest.put("pict", list);




		for(String pict : maptest.get("pict")) {
			System.out.println(pict);
		}
	}

}