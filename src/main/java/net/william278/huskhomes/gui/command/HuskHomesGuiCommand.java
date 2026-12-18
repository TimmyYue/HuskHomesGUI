/*
 * This file is part of HuskHomesGUI, licensed under the Apache License 2.0.
 *
 *  Copyright (c) William278 <will27528@gmail.com>
 *  Copyright (c) contributors
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */

package net.william278.huskhomes.gui.command;

import de.themoep.minedown.adventure.MineDown;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;
import net.william278.desertwell.about.AboutMenu;
import net.william278.huskhomes.gui.HuskHomesGui;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class HuskHomesGuiCommand implements CommandExecutor, TabExecutor {
    private final HuskHomesGui plugin;
    private final AboutMenu aboutMenu;

    public HuskHomesGuiCommand(@NotNull HuskHomesGui plugin) {
        this.plugin = plugin;
        this.aboutMenu = AboutMenu.builder().title(Component.text("HuskHomesGUI"))
                .description(Component.text("Show HuskHomes homes and warps in a simple to use menu"))
                .version(plugin.getPluginVersion())
                .build();
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command,
                             @NotNull String label, @NotNull String[] args) {

        final String subCommand = args.length >= 1 ? args[0] : "";
        if (subCommand.equals("reload")) {
            plugin.reloadConfigFiles();
            sender.sendMessage(new MineDown("[[HuskHomesGUI]](#00fb9a bold) [插件已重載](#00fb9a)")
                    .toComponent());
        } else {
            sender.sendMessage(aboutMenu.toComponent());
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command,
                                      @NotNull String label, @NotNull String[] args) {
        return this.filter(List.of("reload"), args);
    }

    @NotNull
    private List<String> filter(@NotNull List<String> list, @NotNull String[] args) {
        final List<String> filtered = new ArrayList<>();
        for (String s : list) {
            if (s.startsWith(args[args.length - 1])) {
                filtered.add(s);
            }
        }
        return filtered;
    }
}
