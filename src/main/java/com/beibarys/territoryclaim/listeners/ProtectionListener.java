package com.beibarys.territoryclaim.listeners;

import org.bukkit.Chunk;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import com.beibarys.territoryclaim.TerritoryClaimPlugin;
import com.beibarys.territoryclaim.ClaimManager;

/**
 * ProtectionListener - ЗАЩИТА ЧАНКОВ ОТ ПОВРЕЖДЕНИЯ
 * 
 * ЧТО ЭТО ДЕЛАЕТ:
 * Слушает события сервера:
 * - BlockBreakEvent (игрок ломает блок)
 * - BlockPlaceEvent (игрок кладёт блок)
 * 
 * И проверяет: может ли этот игрок модифицировать блоки в этом чанке?
 * 
 * ПРАВИЛА:
 * 1. Если чанк свободен → все могут ломать/ставить блоки
 * 2. Если чанк захвачен владельцем → только владелец может ломать/ставить
 * 3. Если чанк захвачен не-владельцем → он не может ломать/ставить блоки
 * 
 * РЕАЛИЗАЦИЯ Listener означает, что этот класс может слушать события Bukkit.
 * Обозначение @EventHandler перед методом говорит: "этот метод обрабатывает событие".
 */
public class ProtectionListener implements Listener {

    /**
     * СОБЫТИЕ: Игрок ЛОМАЕТ БЛОК (BlockBreakEvent)
     * 
     * АЛГРИТМ:
     * 1. Получаем игрока, который ломает блок
     * 2. Получаем чанк, где находится блок
     * 3. Спрашиваем менеджер: может ли этот игрок модифицировать в этом чанке?
     * 4. Если НЕ может → отменяем событие (event.setCancelled(true))
     *    и показываем сообщение об ошибке
     * 5. Если может → событие выполняется нормально
     * 
     * @param event событие разрыва блока
     */
    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        // Получаем игрока, который ломает блок
        Player player = event.getPlayer();
        
        // Получаем блок
        org.bukkit.block.Block block = event.getBlock();
        
        // Получаем чанк, где находится блок
        Chunk chunk = block.getChunk();
        
        // Получаем менеджер захватов
        ClaimManager claimManager = TerritoryClaimPlugin.getClaimManager();
        
        // Spashivaem: может ли игрок модифицировать в этом чанке?
        if (!claimManager.canModifyChunk(chunk, player.getName())) {
            // ❌ Не может! Отменяем событие (блок не ломается)
            event.setCancelled(true);
            
            // Показываем сообщение про ошибку
            String owner = claimManager.getChunkOwner(chunk);
            player.sendMessage("§c✗ Ты не можешь ломать блоки на чужой территории!");
            player.sendMessage("§7Владелец: §f" + owner);
        }
        // Если может → ничего не делаем, событие выполняется обычно
    }

    /**
     * СОБЫТИЕ: Игрок КЛАДЁТ БЛОК (BlockPlaceEvent)
     * 
     * АЛГРИТМ:
     * 1. Получаем игрока, который кладёт блок
     * 2. Получаем чанк, где будет лежать блок
     * 3. Спрашиваем менеджер: может ли этот игрок модифицировать в этом чанке?
     * 4. Если НЕ может → отменяем событие (event.setCancelled(true))
     *    и показываем сообщение об ошибке
     * 5. Если может → событие выполняется нормально
     * 
     * @param event событие установки блока
     */
    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        // Получаем игрока, который кладёт блок
        Player player = event.getPlayer();
        
        // Получаем блок (который кладёт игрок)
        org.bukkit.block.Block block = event.getBlock();
        
        // Получаем чанк, где находится блок
        Chunk chunk = block.getChunk();
        
        // Получаем менеджер захватов
        ClaimManager claimManager = TerritoryClaimPlugin.getClaimManager();
        
        // Spashivaem: может ли игрок модифицировать в этом чанке?
        if (!claimManager.canModifyChunk(chunk, player.getName())) {
            // ❌ Не может! Отменяем событие (блок не кладётся)
            event.setCancelled(true);
            
            // Показываем сообщение про ошибку
            String owner = claimManager.getChunkOwner(chunk);
            player.sendMessage("§c✗ Ты не можешь ставить блоки на чужой территории!");
            player.sendMessage("§7Владелец: §f" + owner);
        }
        // Если может → ничего не делаем, событие выполняется обычно
    }
}
