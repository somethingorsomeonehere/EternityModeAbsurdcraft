package org.sporotofpoorety.eternitymode.behavior;


import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;

import org.sporotofpoorety.eternitymode.behavior.BehaviorContext;




public abstract class ProjectileBehavior 
{
    public String nbtId;
    public int dataCursorAt;
    public int dataSlotCount;


    public abstract void tick(BehaviorContext behaviorContext);

    public abstract void onSpawn(BehaviorContext behaviorContext);
    public abstract void onForwardChanged(BehaviorContext behaviorContext, Vec3d prevVec, Vec3d currentVec);
    public abstract void onBounce(BehaviorContext behaviorContext, RayTraceResult collisionResult);
    public abstract void onHitEntity(BehaviorContext behaviorContext, Entity entityHit);
    public abstract void onHitBlock(BehaviorContext behaviorContext, Block blockHit);
    public abstract void onTrueDead(BehaviorContext behaviorContext);     


    public void writeToNBT(NBTTagCompound compound)
    {

    }

    public void readFromNBT(NBTTagCompound compound)
    {

    }
}
