package org.sporotofpoorety.eternitymode.behavior;


import net.minecraft.nbt.NBTTagCompound;





public interface BehaviorData 
{
    public void writeToNBT(NBTTagCompound compound);
    public ProjectileBehavior readFromNBT(NBTTagCompound compound);
}



