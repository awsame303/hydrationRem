package com.hydratereminder;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.time.Duration;
import java.time.Instant;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import net.runelite.client.ui.overlay.infobox.InfoBox;
import net.runelite.client.ui.overlay.infobox.InfoBoxPriority;

/**
 * <p>The infobox that displays the time remaining until the next hydration break
 * </p>
 */
@Getter
@ToString
public class HydrateReminderTimer extends InfoBox
{
    private static final String TOOLTIP_INFORMATION = "Time until next hydration break";

    /**
     * <p>The text color to display in the hydrate reminder infobox
     * </p>
     */
    @Getter
    @Setter
    private Color textColor;

    /**
     * Hydrate reminder plugin that created the timer
     */
    private final HydrateReminderPlugin hydrateReminderPlugin;

    /**
     * <p>Main constructor to initialize a new hydrate reminder timer
     * </p>
     * @param plugin the plugin creating the timer
     * @param image the background image for the infobox
     * @param timerColor the color to use for the timer text
     * @since 1.2.0
     */
    HydrateReminderTimer(HydrateReminderPlugin plugin, BufferedImage image, Color timerColor)
    {
        super(image, plugin);
        setPriority(InfoBoxPriority.MED);
        hydrateReminderPlugin = plugin;
        textColor = timerColor;
    }

    /**
     * <p>Gets the current text that is displayed in the timer infobox
     * </p>
     * @return text displayed in timer infobox
     * @since 1.2.0
     */
    @Override
    public String getText()
    {
        final Instant endTime = hydrateReminderPlugin.getNextHydrateReminderInstant();
        final Duration timeRemaining = Duration.between(Instant.now(), endTime);
        final int seconds = (int) ((timeRemaining.toMillis() / 1000L) % 60);
        final int minutes = (int) (timeRemaining.toMillis() / 60_000L);
        return String.format("%d:%02d", Math.max(minutes, 0), Math.max(seconds, 0));
    }

    /**
     * <p>Gets the text that is displayed in the tooltip
     * </p>
     * @return text displayed when mouse cursor is hovered over infobox
     */
    @Override
    public String getTooltip() {
        return TOOLTIP_INFORMATION;
    }
}
