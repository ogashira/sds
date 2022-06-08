package components.calcComponents;

import interfaces.PhysicalValue;
import structures.*;
import java.util.*;


public class ImpMinValue implements PhysicalValue {

    private String physicalItem;


    public ImpMinValue(String physicalItem){
        this.physicalItem = physicalItem;
    }


    private float getItemValue(StructSolDb line){
        float itemValue = 9999f;

        switch (this.physicalItem){
            case "引火点":
                itemValue = line.flashPoint;
                break;
            case "発火点":
                itemValue = line.ignitionPoint;
                break;
            case "爆発限界下限値":
                itemValue = line.expLowerLimit;
                break;
            case "沸点":
                itemValue = line.boilPoint;
                break;
            case "OSHA PEL":
                itemValue = line.oshaPel;
                break;
            case "ACGIH TWA":
                itemValue = line.acgih;
                break;
            case "日本産業衛生学会":
                itemValue = line.niSsanEi;
                break;
            case "急性毒性LD50":
                itemValue = line.ld50;
                break;
        }

        return itemValue;
    }



    public StructPhysicalData getStructPhysicalData(List<StructSolDb> listStructSol){
        StructPhysicalData structPhysicalData = new StructPhysicalData();
        float minData = 9999f;
        List<String> minSolvents = new ArrayList<>();
        
        for(StructSolDb line : listStructSol){
            if(!(line.ratio == 0)){
                float itemValue = this.getItemValue(line);

                if(itemValue == minData) {
                   minSolvents.add(line.sdsDisplayName);
                }else if(itemValue < minData) {
                    minData = itemValue;
                    minSolvents.clear();
                    minSolvents.add(line.sdsDisplayName);
                }
            }
        }
        structPhysicalData.item = this.physicalItem;
        structPhysicalData.value = minData;
        structPhysicalData.applicableSolvent = minSolvents;

        return structPhysicalData;
    }
}


