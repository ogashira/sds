package ghs.physicalHazards;

import java.util.Map;

interface IFPhysicalHazards {



	String getPhysicalKubun(int index);

	String getPhysicalPictogram(int index);

	String getPhysicalSignalWord(int index);

	String getPhysicalHazardInfo(int index);

	Map<String, String> getPhysicalHazardsMap();

	String getSyoubouhou();
}
