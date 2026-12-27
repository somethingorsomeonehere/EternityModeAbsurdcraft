package org.sporotofpoorety.eternitymode.core;


import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;


import org.sporotofpoorety.eternitymode.behavior.ProjectileBehavior;


public class EternityModeBehaviorRegistry
{
    public static Map<String, Supplier<? extends ProjectileBehavior>> behaviors = new HashMap<>();

    public static void registerBehavior(String id, Supplier<? extends ProjectileBehavior> behavior)
    {
        behaviors.put(id, behavior);
    }


    public static void registerBehaviors()
    {
//      registerBehavior("", ::new);
    }
}
