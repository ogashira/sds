import java.text.Normalizer;

public class Test2 {

	public static void main(String[] args) {
		/*

		*/


		String mystr = "授乳に対するまたは授乳を介した影響に関する追加区分１３A";
		String chng = Normalizer.normalize(mystr, Normalizer.Form.NFKC);
		System.out.println(chng);
	}

}