package com.elementalmythics.command;

import com.elementalmythics.data.DataStore;
import com.elementalmythics.item.WeaponManager;
import com.elementalmythics.weapon.WeaponType;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.EnumSet;
import java.util.Set;

public final class UnwieldCommand implements CommandExecutor {
    private final WeaponManager weapons;
    private final DataStore data;

    public UnwieldCommand(WeaponManager weapons, DataStore data) {
        this.weapons = weapons;
        this.data = data;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("elementalmythics.command.unwield")) {
            sender.sendMessage("§cYou do not have permission.");
            return true;
        }
        if (args.length != 1) {
            sender.sendMessage("§cUsage: /unwield <player>");
            return true;
        }
        Player target = Bukkit.getPlayerExact(args[0]);
        if (target == null) {
            sender.sendMessage("§cThat player must be online.");
            return true;
        }

        Set<WeaponType> removed = EnumSet.noneOf(WeaponType.class);
        ItemStack[] contents = target.getInventory().getContents();
        for (int slot = 0; slot < contents.length; slot++) {
            ItemStack item = contents[slot];
            WeaponType type = weapons.typeOf(item);
            if (type != null) {
                removed.add(type);
                target.getInventory().setItem(slot, null);
            }
        }
        ItemStack[] armor = target.getInventory().getArmorContents();
        for (int slot = 0; slot < armor.length; slot++) {
            WeaponType type = weapons.typeOf(armor[slot]);
            if (type != null) {
                removed.add(type);
                armor[slot] = null;
            }
        }
        target.getInventory().setArmorContents(armor);
        ItemStack offhand = target.getInventory().getItemInOffHand();
        WeaponType offhandType = weapons.typeOf(offhand);
        if (offhandType != null) {
            removed.add(offhandType);
            target.getInventory().setItemInOffHand(null);
        }

        if (removed.isEmpty()) {
            sender.sendMessage("§e" + target.getName() + " has no mythic weapon in their inventory.");
            return true;
        }
        for (WeaponType type : removed) data.unclaim(type);
        target.updateInventory();
        String names = removed.stream().map(WeaponType::displayName).reduce((a, b) -> a + ", " + b).orElse("");
        sender.sendMessage("§aRemoved " + names + " from " + target.getName() + " and released the claim(s).");
        target.sendMessage("§cAn administrator removed your mythic weapon(s): " + names + ". They can now be crafted again.");
        return true;
    }
}
