package com.lfj.plugin.paperPlugin.event;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

import org.bukkit.event.Listener;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextColor;

public class DeathMessage implements Listener {
    @EventHandler
    public void deathEvent(PlayerDeathEvent e){
        Player killed = e.getPlayer();
        ForwardingAudience fa = (ForwardingAudience) killed;
        Audience audience = Audience.audience(fa);
        Entity killerE = getKiller(killed);
        if(killerE instanceof Player){
            deathMessage(e, killed, (Player) killerE);
            return;
        } else if(killerE instanceof Entity){
            deathMessage(e, killed, killerE);
            return;
        }
        deathMessage(e, killed);
    }

   private void deathMessage(PlayerDeathEvent e, Player killed, Player killer){
        e.deathMessage(Component.text(killed.getName()).color(TextColor.fromHexString("#9e1806")).append(Component.text(" был убит ").color(TextColor.fromHexString("#919191")).append(Component.text(killer.getName() + ".").color(TextColor.fromHexString("#ba7e06")))));
   }

   private void deathMessage(PlayerDeathEvent e, Player killed, Entity entity){
        e.deathMessage(Component.text(killed.getName()).color(TextColor.fromHexString("#9e1806")).append(Component.text(" был убит ").color(TextColor.fromHexString("#919191"))).append(Component.text(entity.getName()+".").color(TextColor.fromHexString("#f5d253"))));
   }

   private void deathMessage(PlayerDeathEvent e, Player killed){
        e.deathMessage(Component.text(killed.getName()).color(TextColor.fromHexString("#9e1806")).append(Component.text(" скончался, по неизвестным остоятельсвам.").color(TextColor.fromHexString("#919191"))));
   }

   private Entity getKiller(Player killed){
        if(killed.getKiller() != null){
            return killed.getKiller();
        } else if (killed.getLastDamageCause() instanceof EntityDamageByEntityEvent) {
            EntityDamageByEntityEvent edbee =  (EntityDamageByEntityEvent) killed.getLastDamageCause();
            return edbee.getDamager();
        }
        return null;
   }

}
