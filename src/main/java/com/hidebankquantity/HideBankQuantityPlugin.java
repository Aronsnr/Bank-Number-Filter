
package com.hidebankquantity;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.ScriptID;
import net.runelite.api.events.ScriptPostFired;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.widgets.ItemQuantityMode;
import net.runelite.api.widgets.Widget;
import net.runelite.client.callback.ClientThread;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

@Slf4j
@PluginDescriptor(
		name = "Hide Bank Quantity",
		description = "Hides bank item quantities below 2",
		tags = {"bank", "quantity", "stack", "count", "hide", "number"}
)
public class HideBankQuantityPlugin extends Plugin
{
	@Inject
	private Client client;

	@Inject
	private ClientThread clientThread;

	@Inject
	private HideBankQuantityConfig config;

	@Override
	protected void startUp()
	{
		clientThread.invokeLater(() -> updateBank(true));
	}

	@Override
	protected void shutDown()
	{
		clientThread.invokeLater(() -> updateBank(false));
	}

	@Subscribe
	public void onScriptPostFired(ScriptPostFired event)
	{
		if (event.getScriptId() == ScriptID.BANKMAIN_BUILD)
		{
			updateBank(true);
		}
	}

	private void updateBank(boolean hide)
	{
		Widget container = client.getWidget(InterfaceID.Bankmain.ITEMS);

		if (container == null)
		{
			return;
		}

		Widget[] items = container.getDynamicChildren();

		if (items == null)
		{
			return;
		}

		for (Widget item : items)
		{
			int itemId = item.getItemId();

			if (itemId <= 0 || item.isHidden())
			{
				continue;
			}

			if (!hide || item.getItemQuantity() >= 2)
			{
				item.setItemQuantityMode(ItemQuantityMode.ALWAYS);
			}
			else
			{
				item.setItemQuantityMode(ItemQuantityMode.NEVER);
			}
		}
	}

	@Provides
	HideBankQuantityConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(HideBankQuantityConfig.class);
	}
}
