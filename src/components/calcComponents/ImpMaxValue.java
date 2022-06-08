package components.calcComponents;

import interfaces.PhysicalValue;
import structures.*;
import java.util.*;


public class ImpMaxValue implements PhysicalValue {

    private String physicalItem;


    public ImpMaxValue(String physicalItem){
        this.physicalItem = physicalItem;
    }

    private float getItemValue(StructSolDb line){
        float itemValue = -9999f;

        switch (this.physicalItem){
            case "爆発限界上限値":
                itemValue = line.expUpperLimit;
                break;
            case "蒸気圧":
                itemValue = line.vaporPressure;
                break;
            case "蒸気比重":
                itemValue = line.steamSg;
                break;
            case "蒸発速度":
                itemValue = line.evaporationRate;
                break;
        }

        return itemValue;
    }

    public StructPhysicalData getStructPhysicalData(List<StructSolDb> resultDb){
        StructPhysicalData structPhysicalData = new StructPhysicalData();
        float maxData = -9999f;
        List<String> maxSolvents = new ArrayList<>();
        
        for(StructSolDb line : resultDb){
            float itemValue = this.getItemValue(line);

            if(itemValue == maxData) {
               maxSolvents.add(line.sdsDisplayName);
            }else if(itemValue > maxData) {
                maxData = itemValue;
                maxSolvents.clear();
                maxSolvents.add(line.sdsDisplayName);
            }
        }
        structPhysicalData.item = this.physicalItem;
        structPhysicalData.value = maxData;
        structPhysicalData.applicableSolvent = maxSolvents;

        return structPhysicalData;
    }
}
