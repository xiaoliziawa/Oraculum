package com.lirxowo.athenaeum.gui.element;

import com.lirxowo.athenaeum.gui.GuiContainerBase;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.templates.FluidTank;

public abstract class GuiElementFluidTankBase
    extends GuiElementTiledTextureAtlasSpriteBase {

  protected final FluidTank fluidTank;
  private TextureAtlasSprite fluidSprite;

  public GuiElementFluidTankBase(GuiContainerBase<? extends AbstractContainerMenu> guiBase, int elementX, int elementY, int elementWidth, int elementHeight, FluidTank fluidTank) {

    super(guiBase, elementX, elementY, elementWidth, elementHeight);
    this.fluidTank = fluidTank;
  }

  protected float scalarPercentageGet() {

    int fluidAmount = this.fluidTank.getFluidAmount();

    if (fluidAmount > 0) {
      int capacity = this.fluidTank.getCapacity();
      return Math.max((float) fluidAmount / (float) capacity, 1 / (float) this.elementHeight);
    }

    return 0;
  }

  @Override
  protected TextureAtlasSprite textureAtlasSpriteGet() {

    FluidStack fluidStack = this.fluidTank.getFluid();

    if (fluidStack.isEmpty()) {
      this.fluidSprite = null;

    } else if (this.fluidSprite == null) {
      net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions renderProperties =
          net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions.of(fluidStack.getFluid());
      ResourceLocation resourceLocation = renderProperties.getStillTexture();
      this.fluidSprite = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(resourceLocation);
    }

    return this.fluidSprite;
  }

  @Override
  public void drawBackgroundLayer(PoseStack poseStack, float partialTicks, int mouseX, int mouseY) {

    FluidStack fluid = this.fluidTank.getFluid();

    if (!fluid.isEmpty()) {
      net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions renderProperties =
          net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions.of(fluid.getFluid());
      int color = renderProperties.getTintColor();
      float r = ((color >> 16) & 0xFF) / 255f;
      float g = ((color >> 8) & 0xFF) / 255f;
      float b = (color & 0xFF) / 255f;
      float a = ((color >> 24) & 0xFF) / 255f;
      // Color will be applied during rendering
    }

    super.drawBackgroundLayer(poseStack, partialTicks, mouseX, mouseY);
  }
}
