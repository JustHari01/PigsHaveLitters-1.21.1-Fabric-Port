package pepjebs.pigs_have_litters.config;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.autoconfig.AutoConfig;

public class PigsHaveLittersModMenuApiImpl implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("cloth-config")) return null;
        return parent -> AutoConfig.getConfigScreen(PigsHaveLittersConfig.class, parent).get();
    }

}