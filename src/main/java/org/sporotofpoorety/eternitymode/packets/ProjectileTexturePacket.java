package org.sporotofpoorety.eternitymode.packets;


import io.netty.buffer.ByteBuf;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

import org.sporotofpoorety.eternitymode.entity.projectile.EntityProjectileRaytrace;




public class ProjectileTexturePacket implements IMessage 
{
    public int entityId;
    public String texturePath;
    
    public ProjectileTexturePacket() 
    {
    }
    
    public ProjectileTexturePacket(int entityId, String texturePath) 
    {
        this.entityId = entityId;
        this.texturePath = texturePath;
    }
    

    
    @Override
    public void toBytes(ByteBuf buf) 
    {
        buf.writeInt(this.entityId);
        ByteBufUtils.writeUTF8String(buf, this.texturePath);
    }
    @Override
    public void fromBytes(ByteBuf buf) 
    {
        this.entityId = buf.readInt();
        this.texturePath = ByteBufUtils.readUTF8String(buf);
    }

//Packet handler, on receive message
    public static class Handler implements IMessageHandler<ProjectileTexturePacket, IMessage> 
    {  
        @Override
        public IMessage onMessage(ProjectileTexturePacket msg, MessageContext ctx) 
        {
            Minecraft.getMinecraft().addScheduledTask
            (
                () -> {
                    Entity entity = Minecraft.getMinecraft().world.getEntityByID(msg.entityId);
                    
                    if (entity instanceof EntityProjectileRaytrace) 
                    {
                        EntityProjectileRaytrace projectile = (EntityProjectileRaytrace) entity;
                        projectile.setTexturePath(msg.texturePath);
                        
                    }
                }
            );
            
            return null; 
        }
    }
}
