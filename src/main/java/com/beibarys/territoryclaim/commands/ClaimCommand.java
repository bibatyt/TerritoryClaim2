package com.beibarys.territoryclaim.commands;

import org.bukkit.Chunk;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.beibarys.territoryclaim.TerritoryClaimPlugin;
import com.beibarys.territoryclaim.ClaimManager;

/**
 * КОМАНДА /claim - ЗАХВАТИТЬ ЧАНК
 * 
 * КАК РАБОТАЕТ:
 * Когда игрок пишет /claim:
 * 1. Проверяем, что это именно игрок (не консоль)
 * 2. Получаем чанк, в котором стоит игрок
 * 3. Спрашиваем у менеджера: свободен ли чанк?
 * 4. Если свободен → захватываем и показываем сообщение
 * 5. Если занят → показываем владельца
 * 
 * ОСНОВНОЙ МЕТОД: onCommand()
 */
public class ClaimCommand implements CommandExecutor {

    /**
     * ГЛАВНЫЙ МЕТОД КОМАНДЫ
     * 
     * Вызывается каждый раз, когда игрок пишет /claim
     * 
     * @param sender тот, кто выполнил команду (игрок или консоль)
     * @param command объект команды (название, описание и т.д.)
     * @param label название команды (как игрок её написал: /claim или /Claim)
     * @param args аргументы после команды (например: /claim arg1 arg2)
     * @return true если команда выполнена, false если синтаксис ошибки нет
     */
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        
        // ⚠️ ПРОВЕРКА 1: Это игрок или консоль?
        // Команду может выполнить только игрок, стоящий в мире
        if (!(sender instanceof Player)) {
            sender.sendMessage("§c✗ Эту команду может выполнить только игрок!");
            return true;
        }
        
        // Приводим sender к типу Player
        Player player = (Player) sender;
        
        // ⚠️ ПРОВЕРКА 2: Игрок даёт правильное кол-во аргументов?
        // Команда /claim не должна иметь аргументов
        if (args.length > 0) {
            player.sendMessage("§c✗ Использование: /claim");
            return true;
        }
        
        // ✅ Получаем чанк, в котором стоит игрок
        // chunk.getX() и chunk.getZ() - это координаты чанка
        Chunk chunk = player.getLocation().getChunk();
        
        // ✅ Получаем менеджер захватов
        ClaimManager claimManager = TerritoryClaimPlugin.getClaimManager();
        
        // ✅ Спрашиваем менеджер: может ли захватить этот чанк?
        String result = claimManager.claimChunk(chunk, player.getName());
        
        // ✅ Обрабатываем результаты
        if (result.equals("SUCCESS")) {
            // Чанк успешно захвачен
            player.sendMessage("§a✓ Чанк успешно захвачен! Координаты: " 
                + chunk.getX() + ", " + chunk.getZ());
        } else if (result.equals("ALREADY_CLAIMED_BY_YOU")) {
            // Чанк уже твой
            player.sendMessage("§e⚠ Этот чанк уже захвачен тобой!");
        } else {
            // Чанк захвачен кем-то другим (result содержит имя владельца)
            player.sendMessage("§c✗ Этот чанк уже захвачен игроком: §f" + result);
        }
        
        // true = команда выполнена успешно (без ошибок)
        return true;
    }
}
