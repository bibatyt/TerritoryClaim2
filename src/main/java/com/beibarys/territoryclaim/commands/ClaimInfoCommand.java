package com.beibarys.territoryclaim.commands;

import org.bukkit.Chunk;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.beibarys.territoryclaim.TerritoryClaimPlugin;
import com.beibarys.territoryclaim.ClaimManager;

/**
 * КОМАНДА /claiminfo (и /info) - ПОЛУЧИТЬ ИНФОРМАЦИЮ О ЧАНКЕ
 * 
 * КАК РАБОТАЕТ:
 * Когда игрок пишет /claiminfo или /info:
 * 1. Проверяем, что это игрок
 * 2. Получаем чанк, в котором стоит игрок
 * 3. Спрашиваем у менеджера: чей это чанк?
 * 4. Показываем информацию:
 *    - Если чанк свободен → "Этот чанк свободен"
 *    - Если захвачен → показываем владельца и координаты
 * 
 * ОСНОВНОЙ МЕТОД: onCommand()
 */
public class ClaimInfoCommand implements CommandExecutor {

    /**
     * ГЛАВНЫЙ МЕТОД КОМАНДЫ
     * 
     * Вызывается каждый раз, когда игрок пишет /claiminfo или /info
     * 
     * @param sender тот, кто выполнил команду (игрок или консоль)
     * @param command объект команды
     * @param label название команды (/claiminfo или /info)
     * @param args аргументы (не должны быть)
     * @return true если команда выполнена
     */
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        
        // ⚠️ ПРОВЕРКА 1: Это игрок или консоль?
        if (!(sender instanceof Player)) {
            sender.sendMessage("§c✗ Эту команду может выполнить только игрок!");
            return true;
        }
        
        Player player = (Player) sender;
        
        // ⚠️ ПРОВЕРКА 2: Правильное кол-во аргументов?
        if (args.length > 0) {
            player.sendMessage("§c✗ Использование: /claiminfo");
            return true;
        }
        
        // ✅ Получаем чанк, в котором стоит игрок
        Chunk chunk = player.getLocation().getChunk();
        
        // ✅ Получаем менеджер захватов
        ClaimManager claimManager = TerritoryClaimPlugin.getClaimManager();
        
        // ✅ Спрашиваем менеджер: чей это чанк?
        // getChunkOwner() возвращает имя владельца или null если чанк свободен
        String owner = claimManager.getChunkOwner(chunk);
        
        // ✅ Показываем информацию
        player.sendMessage("§6════════════════════════════════════");
        player.sendMessage("§b📍 Информация о чанке");
        player.sendMessage("§7Координаты: §f" + chunk.getX() + ", " + chunk.getZ());
        
        if (owner == null) {
            // Чанк свободен
            player.sendMessage("§7Статус: §a✓ Свободен");
        } else {
            // Чанк захвачен
            player.sendMessage("§7Владелец: §f" + owner);
            
            // Проверяем: это твой чанк или чужой?
            if (owner.equals(player.getName())) {
                player.sendMessage("§7Статус: §a✓ Это твой чанк!");
            } else {
                player.sendMessage("§7Статус: §c✗ Это чужой чанк!");
            }
        }
        
        player.sendMessage("§6════════════════════════════════════");
        
        return true;
    }
}
