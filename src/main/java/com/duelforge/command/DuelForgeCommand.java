package com.duelforge.command;

import com.duelforge.profile.BotProfile;
import com.duelforge.profile.Difficulty;
import com.duelforge.profile.Playstyle;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

import java.util.Arrays;
import java.util.Locale;

public class DuelForgeCommand {
    private static final SuggestionProvider<CommandSourceStack> DIFFICULTIES = (ctx, builder) ->
        SharedSuggestionProvider.suggest(
            Arrays.stream(Difficulty.values()).map(d -> d.name().toLowerCase(Locale.ROOT)),
            builder
        );

    private static final SuggestionProvider<CommandSourceStack> PLAYSTYLES = (ctx, builder) ->
        SharedSuggestionProvider.suggest(
            Arrays.stream(Playstyle.values()).map(p -> p.name().toLowerCase(Locale.ROOT)),
            builder
        );

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
            Commands.literal("duelforge")
                .then(Commands.literal("spawn")
                    .then(Commands.argument("difficulty", StringArgumentType.word())
                        .suggests(DIFFICULTIES)
                        .then(Commands.argument("playstyle", StringArgumentType.word())
                            .suggests(PLAYSTYLES)
                            .executes(ctx -> {
                                String diffRaw = StringArgumentType.getString(ctx, "difficulty").toUpperCase(Locale.ROOT);
                                String styleRaw = StringArgumentType.getString(ctx, "playstyle").toUpperCase(Locale.ROOT);

                                Difficulty diff = Difficulty.valueOf(diffRaw);
                                Playstyle style = Playstyle.valueOf(styleRaw);
                                BotProfile profile = BotProfile.of(diff, style);

                                ctx.getSource().sendSuccess(
                                    () -> Component.literal(
                                        "[DuelForge] Spawned " + diff.name() + " / " + style.name()
                                            + " (aggression=" + profile.aggression()
                                            + ", reaction=" + profile.reactionTicks() + "t)"
                                    ),
                                    false
                                );
                                return 1;
                            })
                        )
                    )
                )
        );
    }
}
