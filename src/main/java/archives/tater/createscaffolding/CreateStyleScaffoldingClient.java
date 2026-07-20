package archives.tater.createscaffolding;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.network.chat.Component;

public class CreateStyleScaffoldingClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ResourceLoader.registerBuiltinPack(
                CreateStyleScaffolding.id("netless_scaffolding"),
                FabricLoader.getInstance().getModContainer(CreateStyleScaffolding.MOD_ID).orElseThrow(),
                Component.literal("Netless Scaffolding"),
                PackActivationType.DEFAULT_ENABLED
        );
    }
}
