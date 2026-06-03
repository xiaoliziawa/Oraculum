package com.lirxowo.oraculum.gui.element;

import net.minecraft.network.chat.Component;

import java.util.List;

public interface IGuiElementTooltipExtendedProvider
    extends IGuiElementTooltipProvider {

  List<Component> tooltipTextExtendedGet(List<Component> tooltip);

}
