package com.hydratereminder;

import com.hydratereminder.command.NotRecognizedCommandException;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

/**
 * <p>All command arguments that the Hydrate Reminder plugin supports
 * </p>
 */
@Getter
@AllArgsConstructor
public enum HydrateReminderCommandArgs
{
    NEXT("next", "n"),
    PREV("prev", "p"),
    RESET("reset", "r"),
    HYDRATE("hydrate","hr"),
    HELP("help", "h"),
    TOTAL("total", "t");

    /**
     * Command argument name
     */
    private final String commandArg;
    private final String commandArgAbbr;

    /**
     * <p>Get the command argument name as a String
     * </p>
     * @return command argument name
     * @since 1.1.0
     */
    @Override
    public String toString()
    {
        return getCommandArg();
    }

    /**
     * <p>Get the enum value from a given command string
     * </p>
     * @param command chat command to get value for
     * @since 1.1.0
     */
    public static HydrateReminderCommandArgs getValue(String command)
    {
        for (HydrateReminderCommandArgs enumValue : HydrateReminderCommandArgs.values())
        {
            if (Objects.equals(enumValue.getCommandArg(), command) || Objects.equals(enumValue.getCommandArgAbbr(), command))
            {
                return enumValue;
            }
        }
        throw new NotRecognizedCommandException(command);
    }
}
