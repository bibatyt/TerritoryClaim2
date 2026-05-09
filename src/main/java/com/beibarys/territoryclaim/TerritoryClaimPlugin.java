package com.beibarys.territoryclaim;

import org.bukkit.plugin.java.JavaPlugin;
import com.beibarys.territoryclaim.commands.ClaimCommand;
import com.beibarys.territoryclaim.commands.UnclaimCommand;
import com.beibarys.territoryclaim.commands.ClaimInfoCommand;
import com.beibarys.territoryclaim.listeners.ProtectionListener;

/**
 * Главный класс плагина "TerritoryClaim"
 * 
 * ЧТО ЭТО ТАКОЕ:
 * Это точка входа плагина. Сервер Minecraft ищет этот класс по пути
 * из plugin.yml и запускает его при загрузке плагина.
 * 
 * НАСЛЕДОВАНИЕ:
 * Наследуется от JavaPlugin - базовый класс для всех плагинов Bukkit.
 * JavaPlugin предоставляет методы для работы с командами, событиями, конфигами.
 */
public class TerritoryClaimPlugin extends JavaPlugin {

    // === ГЛОБАЛЬНЫЕ ПЕРЕМЕННЫЕ ===
    /**
     * Менеджер захватов - управляет всеми данными о захватах чанков.
     * Эта переменная static, поэтому её видно из других классов.
     */
    private static ClaimManager claimManager;

    /**
     * Метод onEnable() - ГЛАВНЫЙ СТАРТОВЫЙ МЕТОД ПЛАГИНА
     * 
     * Вызывается ОДИН РАЗ, когда сервер загружает плагин (при старте сервера).
     * 
     * ЧТО НУЖНО ЗДЕСЬ СДЕЛАТЬ:
     * 1. Инициализировать менеджер данных
     * 2. Зарегистрировать все команды
     * 3. Зарегистрировать слушателей событий (listeners)
     * 4. Вывести сообщение в консоль, что всё готово
     */
    @Override
    public void onEnable() {
        
        // 1️⃣ ИНИЦИАЛИЗИРУЕМ МЕНЕДЖЕР ЗАХВАТОВ
        // Он загружает сохранённые данные из claims.yml (если файл есть)
        claimManager = new ClaimManager(this);
        
        // 2️⃣ РЕГИСТРИРУЕМ КОМАНДЫ
        // Когда игрок напишет /claim → будет вызван класс ClaimCommand
        getCommand("claim").setExecutor(new ClaimCommand());
        
        // Когда игрок напишет /unclaim → будет вызван класс UnclaimCommand
        getCommand("unclaim").setExecutor(new UnclaimCommand());
        
        // Когда игрок напишет /claiminfo или /info → будет вызван класс ClaimInfoCommand
        getCommand("claiminfo").setExecutor(new ClaimInfoCommand());
        
        // 3️⃣ РЕГИСТРИРУЕМ СЛУШАТЕЛЯ СОБЫТИЙ
        // ProtectionListener слушает события BlockBreak и BlockPlace
        // и защищает чанки от повреждения не-владельцами
        getServer().getPluginManager().registerEvents(new ProtectionListener(), this);
        
        // 4️⃣ ВЫВОДИМ СООБЩЕНИЕ О УСПЕШНОЙ ЗАГРУЗКЕ
        getLogger().info("===========================================");
        getLogger().info("TerritoryClaim v1.0 загружен успешно!");
        getLogger().info("Система захвата территорий активирована.");
        getLogger().info("===========================================");
    }

    /**
     * Метод onDisable() - ВЫЗЫВАЕТСЯ КОГДА ПЛАГИН ВЫКЛЮЧАЕТСЯ
     * 
     * Вызывается, когда:
     * - Сервер выключается
     * - Выполнена команда /reload
     * - Плагин вручную отключают
     * 
     * ВАЖНО: Здесь ОБЯЗАТЕЛЬНО нужно сохранить данные в файл,
     * иначе все захваты потеряются при перезагрузке сервера!
     */
    @Override
    public void onDisable() {
        // Сохраняем все захваты в claims.yml перед выключением
        if (claimManager != null) {
            claimManager.saveData();
            getLogger().info("Данные захватов сохранены в claims.yml");
        }
        
        getLogger().info("TerritoryClaim отключен. До встречи!");
    }

    /**
     * Получить объект ClaimManager из других классов
     * 
     * ЗАЧЕМ ЭТО НУЖНО:
     * Другим классам (типа ProtectionListener) нужен доступ к менеджеру.
     * Они не могут просто так создать ClaimManager, так что вызывают этот метод:
     * 
     * ClaimManager manager = TerritoryClaimPlugin.getClaimManager();
     * 
     * @return объект ClaimManager (менеджер захватов)
     */
    public static ClaimManager getClaimManager() {
        return claimManager;
    }
}
