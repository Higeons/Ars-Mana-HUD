package com.arsmanahud.jade;

import com.arsmanahud.ArsManaHud;
import com.hollingsworth.arsnouveau.common.block.PotionJar;
import com.hollingsworth.arsnouveau.common.block.Relay;
import com.hollingsworth.arsnouveau.common.block.SourceJar;
import com.hollingsworth.arsnouveau.common.block.SourcelinkBlock;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

/**
 * Jade plugin entry point. Jade discovers this class through the
 * {@link WailaPlugin} annotation and calls {@link #registerClient} on the client.
 * <p>
 * Only client-side tooltip lines are added, so no common-side registration is
 * needed. Jade's hierarchy lookup walks superclasses: registering for
 * {@link SourceJar} also covers {@code CreativeSourceJar}, registering for
 * {@link SourcelinkBlock} covers all five sourcelink (魔源通道) variants, and
 * registering for {@link Relay} covers all five relay (魔源中继器) variants
 * (splitter / collector / deposit / warp).
 * <p>
 * This scan is the only registration path on 1.21.1: Jade 15.x rejects
 * duplicate provider UIDs in HierarchyLookup.loadComplete, so registering the
 * same provider a second time (as the 1.20.1 direct-registration fallback does
 * for packs that whitelist plugins via Mixin) crashes the game.
 */
@WailaPlugin(ArsManaHud.MODID)
public class ArsManaHudJadePlugin implements IWailaPlugin {

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(ContainerAmountProvider.INSTANCE, SourceJar.class);
        registration.registerBlockComponent(ContainerAmountProvider.INSTANCE, PotionJar.class);
        registration.registerBlockComponent(ContainerAmountProvider.INSTANCE, SourcelinkBlock.class);
        registration.registerBlockComponent(ContainerAmountProvider.INSTANCE, Relay.class);
    }
}
