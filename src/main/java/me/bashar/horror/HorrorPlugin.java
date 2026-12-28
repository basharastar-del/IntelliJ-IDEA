package me.bashar.horror;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.time.Duration;

public class HorrorPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("HorrorPlugin enabled!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("horror")) return false;
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Players only.");
            return true;
        }

        if (args.length == 0 || !args[0].equalsIgnoreCase("test")) {
            player.sendMessage("Usage: /horror test");
            return true;
        }

        player.playSound(player.getLocation(), Sound.ENTITY_WARDEN_SONIC_BOOM, 1.0f, 0.6f);
        player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 40, 1, false, false));

        player.showTitle(Title.title(
                Component.text("وراك...", NamedTextColor.DARK_RED),
                Component.text("لا تلتفت", NamedTextColor.GRAY),
                Title.Times.times(Duration.ofMillis(100), Duration.ofMillis(900), Duration.ofMillis(400))
        ));

        Location behind = player.getLocation().add(player.getLocation().getDirection().normalize().multiply(-3));
        Enderman stalker = player.getWorld().spawn(behind, Enderman.class, mob -> {
            mob.setAI(false);
            mob.setSilent(true);
            mob.setInvulnerable(true);
        });

        Bukkit.getScheduler().runTaskLater(this, () -> {
            if (stalker.isValid()) stalker.remove();
        }, 40L);

        return true;
    }
}
