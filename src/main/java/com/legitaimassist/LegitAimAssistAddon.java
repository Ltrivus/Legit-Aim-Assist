package com.legitaimassist;

import com.legitaimassist.modules.LegitAimAssist;
import com.mojang.logging.LogUtils;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Modules;
import org.slf4j.Logger;

public class LegitAimAssistAddon extends MeteorAddon {
    public static final Logger LOG = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        LOG.info("Initializing Legit Aim Assist");

        Modules.get().add(new LegitAimAssist());
    }

    @Override
    public String getPackage() {
        return "com.legitaimassist";
    }
}
