package com.beibarys.territoryclaim.commands;

import org.bukkit.Chunk;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.beibarys.territoryclaim.TerritoryClaimPlugin;
import com.beibarys.territoryclaim.ClaimManager;

/**
 * КОМАНДА /unclaim - ОТПУСТИТЬ (ОСВОБОДИТЬ) ЧАНК
 * 
 * КАК РАБОТАЕТ:
 * Когда игрок пишет /unclaim:
 * 1. Проверяем, что это игрок (не консоль)
 * 2. Получаем чанк, в котором стоит игрок
 * 3. Спрашиваем у менеджера: может ли игрок отпустить этот чанк?
 *    (Проверяем: это его чанк или нет?)
 * 4. Если его → отпускаем и показываем сообщение
 * 5. Если не его → показываем ошибку
 * 
 * ОСНОВНОЙ МЕТОД: onCommand()
 */
public class UnclaimCommand implements CommandExecutor {

    /**
     * ГЛАВНЫЙ МЕТОД КОМАНДЫ
     * 
     * Вызывается каждый раз, когда игрок пишет /unclaim
     * 
     * @param sender тот, кто выполнил команду (игрок или консоль)
     * @param command объект команды
     * @param label название команды (/unclaim)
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
        
        // ⚠️ ПРОВЕРКА 2: Правильное кол-во аргументов? (не должны быть)
        if (args.length > 0) {
            player.sendMessage("§c✗ Использование: /unclaim");
            return true;
        }
        
        // ✅ Получаем чанк, в котором стоит игрок
        Chunk chunk = player.getLocation().getChunk();
        
        // ✅ Получаем менеджер захватов
        ClaimManager claimManager = TerritoryClaimPlugin.getClaimManager();
        
        // ✅ Спрашиваем менеджер: может ли игрок отпустить этот чанк?
        // unclaimChunk() возвращает true если получилось, false если ошибка
        boolean success = claimManager.unclaimChunk(chunk, player.getName());
        
        // ✅ Обрабатываем результат
        if (success) {
            // Чанк успешно отпущен
            player.sendMessage("§a✓ Чанк отпущен! Теперь он свободен.");
        } else {
            // Это не его чанк (или он вообще не захвачен)
            String owner = claimManager.getChunkOwner(chunk);
            
            if (owner == null) {
                // Чанк не захвачен
                player.sendMessage("§e⚠ Этот чанк не захвачен. Освобождать нечего.");
            } else {
                // Чанк захвачен кем-то другим
                player.sendMessage("§c✗ Это не твой чанк! Владелец: §f" + owner);
            }
        }
        
        return true;
    }
}
