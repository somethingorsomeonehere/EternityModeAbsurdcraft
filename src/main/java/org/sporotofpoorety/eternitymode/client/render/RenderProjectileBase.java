package org.sporotofpoorety.eternitymode.client.render;


import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;


import org.sporotofpoorety.eternitymode.entity.projectile.EntityProjectileRaytrace;




public class RenderProjectileBase extends Render<EntityProjectileRaytrace>
{

    private boolean blend = false;
    private float padding = 0.0F; 


    public RenderProjectileBase(RenderManager renderManager, boolean doBlending) 
    {
        super(renderManager);
        this.blend = doBlending;
    }

    public RenderProjectileBase(RenderManager renderManager, boolean doBlending, float padding) 
    {
        this(renderManager, doBlending);
        this.padding = padding;
    }

    @Override
    public void doRender(EntityProjectileRaytrace entity, double renderX, double renderY, double renderZ,
    float entityYaw, float partialTicks) 
    {
        float halfWidth = (entity.width / 2.0F) + padding;
        float fullHeight = entity.height + (padding * 2.0F);

        GlStateManager.pushMatrix();
        this.bindEntityTexture(entity);
        GlStateManager.translate((float)renderX, (float)renderY, (float)renderZ);
        GlStateManager.enableRescaleNormal();
        if(blend) 
        {
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        }
        GlStateManager.disableLighting();
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240f, 240f);

//Counteracts reverse rotation in front-facing (F5) view vanilla has this bug too (snowballs)
        float pitch = Minecraft.getMinecraft().gameSettings.thirdPersonView == 2
                ? this.renderManager.playerViewX : -this.renderManager.playerViewX;
        GlStateManager.rotate(180.0F - this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(pitch, 1.0F, 0.0F, 0.0F);

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.getBuffer();
        buffer.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX);

        buffer.pos(-halfWidth, 0.0D,       0.0D).tex(0.0D, 1.0D).endVertex();
        buffer.pos( halfWidth, 0.0D,       0.0D).tex(1.0D, 1.0D).endVertex();
        buffer.pos( halfWidth, fullHeight, 0.0D).tex(1.0D, 0.0D).endVertex();
        buffer.pos(-halfWidth, fullHeight, 0.0D).tex(0.0D, 0.0D).endVertex();
        tessellator.draw();

        GlStateManager.disableRescaleNormal();
        if (blend) { GlStateManager.disableBlend(); }
        GlStateManager.enableLighting();
        GlStateManager.popMatrix();
    }

    @Override
    protected ResourceLocation getEntityTexture(EntityProjectileRaytrace entity) 
    {
        return entity.getClientTexture();
    }
}
