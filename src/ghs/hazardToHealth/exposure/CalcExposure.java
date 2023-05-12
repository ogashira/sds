package ghs.hazardToHealth.exposure;

import java.text.Normalizer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class CalcExposure {

	private List<String[]> listFilterdGmiccs;
	private List<String[]> listExposure;

	CalcExposure(List<String[]> listFilterdGmiccs, List<String[]> listExposure){

		this.listFilterdGmiccs = listFilterdGmiccs;
		this.listExposure  = listExposure;

	}


	Map<String,String[]> getMapKubunOrganCas(){
		Map<String,String[]> mapKubunOrganCas = new HashMap<>();

		//スタートとエンドの列番(表のlast2とlastに記載) stt:47, end:77
		int sttRetuban = Integer.parseInt(
				            listExposure.get(1)[listExposure.get(0).length -2]);
		int endRetuban = Integer.parseInt(
				            listExposure.get(1)[listExposure.get(0).length -1]);

		//gmiccsの列indexを求める
		int dataInfo = sttRetuban -1; //区分あり、分類できない などの情報
		int sttData = sttRetuban;     //ここから３つ置きにデータが始まる
		int endData = endRetuban -1;  //ここで終わり

		for(String[] line : listFilterdGmiccs) {
			for(int i = sttData; i<endData; i+=3) {
				if(line[i].equals("")) {
					break; //空白なら次のiからはずっと空白
				}

				//区分１の数値を小文字にしておく
				String kubun;
				String tempKubun = Normalizer.normalize(line[i], Normalizer.Form.NFKC);
				String organ = line[i+1];
				String cas = line[2];
				float ratio = Float.parseFloat(line[line.length - 1]);
				//区分3の時だけ、区分3気道刺激性 に変える。
				if(tempKubun.equals("区分3")) {
					kubun = tempKubun + organ;
				}else {
					kubun = tempKubun;
				}

				//表の列のindex番号を求める
				int colIndex = this.getColIndex(kubun);
				//表の行のindex番号を求める
				int rowIndex = this.getRowIndex(colIndex, ratio);
			}

		}


		return mapKubunOrganCas;
	}

	private int getRowIndex(int colIndex, float ratio) {
		/*
		 * rowIndexを最大にセットしておいて、1からforで回す。
		 * boolJudgeでtrueが返ってきたら、rowIndexをリターン
		 * forで引っかからなかったら、最大値をreturnする。
		 */
		int rowIndex = listExposure.size() -1 ;
		for(rowIndex=1; rowIndex<listExposure.size() -1; rowIndex++ ) {
			//不等号はcolIndexの一つ左にあるから-1。
			String operator = listExposure.get(rowIndex)[colIndex - 1];
			float limitRatio = Float.parseFloat(
					                  listExposure.get(rowIndex)[colIndex])/100;
			if(boolJudge(operator,limitRatio,ratio)) {
				return rowIndex;
			}
		}

		return rowIndex;
	}


	private boolean boolJudge(String comparisonOperator, float limitRatio,
			float caseRatio) {
		/*
		 * 表の比較演算子、表のATE（文字列）、ATEMixを受け取って、
		 * 判定する。比較演算子が"-"の時はtrue
		 */
		if (comparisonOperator.equals("<=")) {
			if (caseRatio <= limitRatio) {
				return true;
			}
			return false;
		}
		if (comparisonOperator.equals("<")) {
			if (caseRatio < limitRatio) {
				return true;
			}
			return false;
		}
		if (comparisonOperator.equals(">=")) {
			if (caseRatio >= limitRatio) {
				return true;
			}
			return false;
		}
		if (comparisonOperator.equals(">")) {
			if (caseRatio > limitRatio) {
				return true;
			}
			return false;
		}

		return false;

	}
	private int getColIndex(String kubun) {
		int colIndex = 0;
		for(String strColIndex : listExposure.get(0)) {
			if(strColIndex.equals(kubun)) {
				break;
			}
			colIndex++;
		}

		//もし、colIndexが３以下または列数以上だったら何らかのエラーが考えられる
		//表の最大行数を返す。
		//これは、区分に該当しないにさせる
		if (colIndex <= 3 || colIndex >= listExposure.get(0).length -1) {
			return listExposure.size();
		}

		return colIndex;
	}

}
