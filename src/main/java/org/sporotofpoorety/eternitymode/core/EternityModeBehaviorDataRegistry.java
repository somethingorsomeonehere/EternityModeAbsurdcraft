package org.sporotofpoorety.eternitymode.core;


import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;


import org.sporotofpoorety.eternitymode.behavior.BehaviorData;


public class EternityModeBehaviorDataRegistry
{
    public static Map<String, Supplier<? extends BehaviorData>> behaviorDatas = new HashMap<>();

    public static void registerBehaviorData(String id, Supplier<? extends BehaviorData> behaviorData)
    {
        behaviorDatas.put(id, behaviorData);
    }


    public static void registerBehaviorDatas()
    {
//      registerBehaviorData("", ::new);
    }
}
