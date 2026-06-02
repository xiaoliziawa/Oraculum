package com.lirxowo.athenaeum.util;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public final class KeyHelper {

    public static boolean isKeyBindingDown(KeyMapping keyMapping) {
        if (keyMapping.isUnbound()) {
            return false;
        }

        boolean isDown = false;

        switch (keyMapping.getKey().getType()) {
            case KEYSYM:
                isDown = KeyHelper.isKeyDown(keyMapping.getKey().getValue());
                break;

            case MOUSE:
                isDown = GLFW.glfwGetMouseButton(Minecraft.getInstance().getWindow().getWindow(), keyMapping.getKey().getValue()) == GLFW.GLFW_PRESS;
                break;
        }

        return isDown
                && keyMapping.getKeyConflictContext().isActive()
                && keyMapping.getKeyModifier().isActive(keyMapping.getKeyConflictContext());
    }

    public static boolean isKeyDown(int keyCode) {
        return InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), keyCode);
    }

    private KeyHelper() {
    }
}
