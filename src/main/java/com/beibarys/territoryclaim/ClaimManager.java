package com.beibarys.territoryclaim;

import org.bukkit.Chunk;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * ClaimManager - менеджер захватов территорий
 * 
 * ЧТО ЭТО ДЕЛАЕТ:
 * Управляет всеми захватами чанков. Это как "база данных" плагина.
 * 
 * ГЛАВНЫЕ ФУНКЦИИ:
 * 1. Загружает захваты из файла claims.yml при старте
 * 2. Сохраняет захваты в claims.yml при изменении
 * 3. Предоставляет методы для захвата/отпуска чанков
 * 4. Проверяет, может ли игрок модифицировать блоки в чанке
 * 
 * СТРУКТУРА ДАННЫХ:
 * В памяти (HashMap): "world,100,200" → "Steve"
 * В файле (claims.yml):
 *   claims:
 *     world,100,200: Steve
 *     world,150,150: Alex
 */
public class ClaimManager {

    // === ПЕРЕМЕННЫЕ ===
    
    /**
     * HashMap с захватами в памяти (быстрый доступ)
     * Ключ: "имя_мира,X,Z" (координаты чанка)
     * Значение: имя игрока-владельца
     */
    private Map<String, String> claims = new HashMap<>();
    
    /**
     * Файл, в который сохраняются захваты
     */
    private File claimsFile;
    
    /**
     * YAML конфигурация для чтения/записи файла
     */
    private YamlConfiguration claimsConfig;
    
    /**
     * Ссылка на главный плагин (для логирования и папки данных)
     */
    private JavaPlugin plugin;

    // === КОНСТРУКТОР ===
    
    /**
     * Конструктор ClaimManager
     * 
     * Вызывается один раз при загрузке плагина (из TerritoryClaimPlugin.onEnable())
     * 
     * @param plugin главный класс TerritoryClaimPlugin
     */
    public ClaimManager(JavaPlugin plugin) {
        this.plugin = plugin;
        
        // Загружаем все захваты из файла в память
        loadData();
    }

    // === ГЛАВНЫЕ МЕТОДЫ ===

    /**
     * ЗАХВАТИТЬ ЧАНК (вызывается командой /claim)
     * 
     * АЛГОРИТМ:
     * 1. Проверяем: есть ли уже владелец у этого чанка?
     * 2. Если владелец есть:
     *    - Если это сам игрок → возвращаем "ALREADY_CLAIMED_BY_YOU"
     *    - Если это кто-то другой → возвращаем имя владельца
     * 3. Если чанк свободен → захватываем для игрока и сохраняем
     * 
     * @param chunk объект чанка (получается по координатам игрока)
     * @param playerName имя игрока, который захватывает
     * @return "SUCCESS" или "ALREADY_CLAIMED_BY_YOU" или имя другого владельца
     */
    public String claimChunk(Chunk chunk, String playerName) {
        // Создаём уникальный ключ для этого чанка (мир,X,Z)
        String chunkKey = getChunkKey(chunk);
        
        // Проверяем: уже ли захвачен этот чанк?
        if (claims.containsKey(chunkKey)) {
            // Чанк одходет, получаем имя владельца
            String owner = claims.get(chunkKey);
            
            // Проверяем: это тот же игрок?
            if (owner.equals(playerName)) {
                return "ALREADY_CLAIMED_BY_YOU";
            } else {
                return owner;  // Возвращаем имя владельца
            }
        }
        
        // ✅ Чанк свободен! Захватываем его
        claims.put(chunkKey, playerName);
        
        // Сохраняем изменение сразу же в файл
        saveData();
        
        return "SUCCESS";
    }

    /**
     * ОТПУСТИТЬ ЧАНК (вызывается командой /unclaim)
     * 
     * АЛГОРИТМ:
     * 1. Проверяем: есть ли владелец у этого чанка?
     * 2. Если владельца нет → чанк уже свободен, возвращаем false
     * 3. Если владелец есть, проверяем: это тот же игрок?
     *    - Если да → удаляем захват, возвращаем true
     *    - Если нет → это не его чанк, возвращаем false
     * 
     * @param chunk объект чанка
     * @param playerName имя игрока, который пытается отпустить
     * @return true если успешно отпустил, false если ошибка
     */
    public boolean unclaimChunk(Chunk chunk, String playerName) {
        String chunkKey = getChunkKey(chunk);
        
        // Проверяем: есть ли такой чанк в захватах?
        if (!claims.containsKey(chunkKey)) {
            // Чанк свободен, нечего отпускать
            return false;
        }
        
        // Проверяем: это его чанк?
        String owner = claims.get(chunkKey);
        if (!owner.equals(playerName)) {
            // Это чужой чанк - не даём отпустить
            return false;
        }
        
        // ✅ Всё правильно! Удаляем чанк из захватов
        claims.remove(chunkKey);
        
        // Сохраняем изменение в файл
        saveData();
        
        return true;
    }

    /**
     * ПОЛУЧИТЬ НАЗВАНИЕ ИГРОКА, ВЛАДЕЮЩЕГО ЧАНКОМ (вызывается в /claiminfo)
     * 
     * @param chunk объект чанка
     * @return имя владельца, или null если чанк свободен
     */
    public String getChunkOwner(Chunk chunk) {
        String chunkKey = getChunkKey(chunk);
        return claims.get(chunkKey);  // Вернёт значение или null если ключа нет
    }

    /**
     * ПРОВЕРИТЬ: МОЖЕТ ЛИ ИГРОК МОДИФИЦИРОВАТЬ БЛОКИ В ЭТОМ ЧАНКЕ?
     * 
     * ПРАВИЛА:
     * - Если чанк СВОБОДЕН → можно (true)
     * - Если это ЕГО чанк → можно (true)
     * - Если это ЧУЖОЙ чанк → нельзя (false)
     * 
     * ИСПОЛЬЗУЕТСЯ в ProtectionListener для BlockBreakEvent и BlockPlaceEvent
     * 
     * @param chunk объект чанка
     * @param playerName имя игрока
     * @return true если можно модифицировать, false если нельзя
     */
    public boolean canModifyChunk(Chunk chunk, String playerName) {
        String chunkKey = getChunkKey(chunk);
        
        // Если чанк НЕ в списке захватов → он свободен → можно модифицировать
        if (!claims.containsKey(chunkKey)) {
            return true;
        }
        
        // Если чанк ЗАХВАЧЕН → проверяем владельца
        String owner = claims.get(chunkKey);
        return owner.equals(playerName);  // true если владелец, false если нет
    }

    // === ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ ===

    /**
     * Создаём уникальный ключ для чанка
     * 
     * ФОР МАТ: "имя_мира,X,Z"
     * ПРИМЕР: "world,100,200"
     * 
     * Это нужно для уникальной идентификации каждого чанка.
     * (Чтобы не путать чанк из world с чанком из world_nether)
     * 
     * @param chunk объект чанка
     * @return строка-ключ
     */
    private String getChunkKey(Chunk chunk) {
        return chunk.getWorld().getName() + "," + chunk.getX() + "," + chunk.getZ();
    }

    /**
     * ЗАГРУЗИТЬ ЗАХВАТЫ ИЗ ФАЙЛА
     * 
     * ПРОЦЕСС:
     * 1. Строим путь к файлу (папка плагина + claims.yml)
     * 2. Если папки плагина нет → создаём её
     * 3. Если файла нет → создаём пустой файл
     * 4. Читаем все данные из YAML в HashMap
     */
    private void loadData() {
        try {
            // Строим путь: /plugins/TerritoryClaim/claims.yml
            claimsFile = new File(plugin.getDataFolder(), "claims.yml");
            
            // Если папки /plugins/TerritoryClaim нет → создаём
            if (!plugin.getDataFolder().exists()) {
                plugin.getDataFolder().mkdirs();
            }
            
            // Если файла claims.yml нет → создаём пустой
            if (!claimsFile.exists()) {
                claimsFile.createNewFile();
                plugin.getLogger().info("Создан новый файл claims.yml");
            }
            
            // Загружаем YAML конфиг из файла
            claimsConfig = YamlConfiguration.loadConfiguration(claimsFile);
            
            // Получаем раздел "claims" из YAML
            if (claimsConfig.contains("claims")) {
                // Для каждого ключа в разделе "claims"...
                for (String key : claimsConfig.getConfigurationSection("claims").getKeys(false)) {
                    // ...получаем имя игрока
                    String playerName = claimsConfig.getString("claims." + key);
                    // ...и добавляем в HashMap
                    claims.put(key, playerName);
                }
                plugin.getLogger().info("Загружено " + claims.size() + " захватов из claims.yml");
            }
        } catch (IOException e) {
            plugin.getLogger().warning("Ошибка при загрузке claims.yml: " + e.getMessage());
        }
    }

    /**
     * СОХРАНИТЬ ЗАХВАТЫ В ФАЙЛ
     * 
     * ПРОЦЕСС:
     * 1. Очищаем старый раздел "claims" в YAML (если он есть)
     * 2. Копируем все данные из HashMap в YAML
     * 3. Записываем YAML в файл на диск
     * 
     * Вызывается:
     * - При захвате чанка
     * - При отпуске чанка
     * - При выключении плагина (в TerritoryClaimPlugin.onDisable())
     */
    public void saveData() {
        try {
            // Очищаем старый раздел (если он был)
            if (claimsConfig.contains("claims")) {
                claimsConfig.set("claims", null);
            }
            
            // Пишем все данные из HashMap в YAML
            for (Map.Entry<String, String> entry : claims.entrySet()) {
                // entry.getKey() = "world,100,200"
                // entry.getValue() = "Steve"
                claimsConfig.set("claims." + entry.getKey(), entry.getValue());
            }
            
            // Сохраняем YAML в файл на диск
            claimsConfig.save(claimsFile);
            
            plugin.getLogger().info("Захваты сохранены в claims.yml (" + claims.size() + " чанков)");
        } catch (IOException e) {
            plugin.getLogger().warning("Ошибка при сохранении claims.yml: " + e.getMessage());
        }
    }
}
