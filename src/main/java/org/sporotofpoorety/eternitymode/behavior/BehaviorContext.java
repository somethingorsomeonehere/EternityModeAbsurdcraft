package org.sporotofpoorety.eternitymode.behavior;


import java.util.ArrayList;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import org.sporotofpoorety.eternitymode.core.EternityModeBehaviorRegistry;
import org.sporotofpoorety.eternitymode.core.EternityModeBehaviorDataRegistry;
import org.sporotofpoorety.eternitymode.entity.EntityWithOwner;



public class BehaviorContext 
{
//Assigned once
    public final EntityWithOwner projectile;  
    public final World world;

//Persistent to NBT
    public ArrayList<ProjectileBehavior> tickBehaviors = new ArrayList<>();
    public ArrayList<BehaviorData> tickDatas = new ArrayList<>();

//Read fresh every tick
    public Vec3d forwardVec = new Vec3d(0.0D, 0.0D, 0.0D);
    public Vec3d rightVec;
    public Vec3d upVec;
    public Vec3d anchorPos;

//Cleared every tick, used to talk to the pipeline
    public Vec3d displacementThisTick;

    public boolean deadThisTick;


    public BehaviorContext(EntityWithOwner projectile, World world)
    {
        this.projectile = projectile;
        this.world = world;
    }


    public void writeToNBT(NBTTagCompound entityNBT)
    {
//entityNBT > behaviorList > behaviorNBT(s)
        NBTTagList behaviorList = new NBTTagList();

        for(ProjectileBehavior tickBehavior : tickBehaviors)
        {
            NBTTagCompound behaviorNBT = new NBTTagCompound();
            tickBehavior.writeToNBT(behaviorNBT);

            behaviorList.appendTag(behaviorNBT);
        }

        entityNBT.setTag("ProjectileBehaviors", behaviorList);


//entityNBT > dataList > dataNBT(s)
        NBTTagList dataList = new NBTTagList();

        for(BehaviorData tickData : tickDatas)
        {
            NBTTagCompound dataNBT = new NBTTagCompound();
            tickData.writeToNBT(dataNBT);

            dataList.appendTag(dataNBT);
        }

        entityNBT.setTag("ProjectileBehaviorDatas", dataList);
    }


    public void readFromNBT(NBTTagCompound entityNBT)
    {
//Iterate over behavior array
        if(entityNBT.hasKey("ProjectileBehaviors"))
        {
            NBTTagList behaviorList = entityNBT.getTagList("ProjectileBehaviors", 10);   
            for(int behaviorAt = 0; behaviorAt < behaviorList.tagCount(); behaviorAt++)
            {
//Retrieve class of behavior
                NBTTagCompound behaviorNBT = behaviorList.getCompoundTagAt(behaviorAt);
                ProjectileBehavior behavior = EternityModeBehaviorRegistry.behaviors.get(behaviorNBT.getString("BehaviorID")).get();

//Recreate behavior
                if(behavior != null)
                {
                    behavior.readFromNBT(behaviorNBT);
                    tickBehaviors.add(behavior);
                }
            }
        }

//Iterate over behavior data array
        if(entityNBT.hasKey("ProjectileBehaviorDatas"))
        {
            NBTTagList dataList = entityNBT.getTagList("ProjectileBehaviorDatas", 10); //Compound   
            for(int dataAt = 0; dataAt < dataList.tagCount(); dataAt++)
            {
//Retrieve class of data
                NBTTagCompound dataNBT = dataList.getCompoundTagAt(dataAt);
                BehaviorData data = EternityModeBehaviorDataRegistry.behaviorDatas.get(dataNBT.getString("BehaviorID")).get();

//Recreate behavior
                if(data != null)
                {
                    data.readFromNBT(dataNBT);
                    tickDatas.add(data);
                }
            }
        }
    }
}


