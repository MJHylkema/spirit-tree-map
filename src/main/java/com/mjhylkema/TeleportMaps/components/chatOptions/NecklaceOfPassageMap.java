package com.mjhylkema.TeleportMaps.components.chatOptions;

import com.mjhylkema.TeleportMaps.TeleportMapsConfig;
import com.mjhylkema.TeleportMaps.TeleportMapsPlugin;
import net.runelite.api.Client;
import net.runelite.client.callback.ClientThread;

import javax.inject.Inject;
import java.awt.Dimension;
import java.awt.Point;
import java.util.Set;

public class NecklaceOfPassageMap extends ChatOptionsOverlay {
  @Inject
  public NecklaceOfPassageMap(TeleportMapsPlugin plugin, TeleportMapsConfig config, Client client, ClientThread clientThread) {
    super(plugin, config, client, clientThread, Parameters.builder()
      .configKey(TeleportMapsConfig.KEY_SHOW_NECKLACE_OF_PASSAGE_MAP)
      .enabled(config::showNecklaceOfPassageMap)
      .definitionsResource("/NecklaceOfPassageMap/NecklaceOfPassageDefinitions.json")
      .itemIds(Set.of(21155, 21153, 21151, 21149, 21146))
      .itemOpId(4)
      .mapSprite(new MapSprite(-19900, new Dimension(512, 334)))
      .iconSprites(new IconSprites(-19901, -19902, -19904, new Dimension(22, 33)))
      .closeButtonPosition(new Point(427, 24))
      .lockedMessageFormat("The necklace does not have the power to take you to %s yet.")
      .build());
  }
}
