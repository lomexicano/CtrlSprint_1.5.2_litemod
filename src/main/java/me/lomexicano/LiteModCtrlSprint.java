package me.lomexicano;

import com.mumfrey.liteloader.LiteMod;
import com.mumfrey.liteloader.Tickable;
import com.mumfrey.liteloader.util.ModUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.src.KeyBinding;
import net.minecraft.src.Potion;
import org.lwjgl.input.Keyboard;

public class LiteModCtrlSprint implements LiteMod, Tickable {

    // Cria a tecla e define o CTRL Esquerdo como padrão
    // O LiteLoader vai jogar isso direto no menu de Controles!

    public static KeyBinding sprintKey;

    @Override
    public String getName() {
        return "Ctrl Sprint";
    }

    @Override
    public String getVersion() {
        return "1.0";
    }

    @Override
    public void init() {
        Minecraft mc = Minecraft.getMinecraft();

        String currentLang = mc.gameSettings.language;
        boolean isPortuguese = currentLang.toLowerCase().startsWith("pt");
        String keyName = isPortuguese ? "Correr (segurar)" : "Sprint (hold)";
        sprintKey = new KeyBinding(keyName, Keyboard.KEY_LCONTROL);

        // Registra a tecla na engine do jogo
        ModUtilities.registerKey(sprintKey);
    }

    @Override
    public void onTick(Minecraft minecraft, float partialTicks, boolean inGame, boolean clock) {
        // Só executa se o jogador estiver no mundo e sem inventários abertos
        if (inGame && minecraft.thePlayer != null && minecraft.currentScreen == null) {

            // Verifica se a nossa tecla está sendo pressionada
            // (Usamos keyCode >= 0 para evitar crash se o jogador remapear para o mouse)
            if (sprintKey.keyCode >= 0 && Keyboard.isKeyDown(sprintKey.keyCode)) {

                // Checa se o jogador pode voar (Modo Criativo) OU se tem fome suficiente (Survival)
                boolean hasEnoughFood = minecraft.thePlayer.getFoodStats().getFoodLevel() > 6.0F;
                boolean isCreative = minecraft.thePlayer.capabilities.allowFlying;

                if (minecraft.thePlayer.movementInput.moveForward >= 0.8F &&
                        !minecraft.thePlayer.isSneaking() &&
                        !minecraft.thePlayer.isPotionActive(Potion.blindness) &&
                        (hasEnoughFood || isCreative)) {

                    minecraft.thePlayer.setSprinting(true);
                }
            }
        }
    }
}