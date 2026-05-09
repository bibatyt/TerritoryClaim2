# 🚀 БЫСТРЫЙ СТАРТ

Если ты спешишь - читай только ЭТОТ файл спешиши!

---

## ⚡ За 5 минут

### 1. Установи Java 21 и Maven

**Windows (легко):**
```powershell
# Если есть Winget (Windows 10/11)
winget install Eclipse.Temurin.21.JDK
winget install ApacheMaven.Maven
```

**Если не работает Winget:**
- Качай вручную: https://adoptium.net и https://maven.apache.org
- Добавь в PATH

### 2. Собери проект

```powershell
cd "C:\Users\user\Desktop\Новая папка (4)\TerritoryClaim"
mvn clean package
```

Жди 5-10 минут (первый раз очень медленно). Должно быть `BUILD SUCCESS`.

### 3. Положи JAR на сервер

```
target/TerritoryClaim-1.0-SNAPSHOT.jar → СЕРВЕР/plugins/
```

### 4. Перезагрузи сервер

```
/reload confirm
```

**ВСЕ!** Плагин готов! 🎉

---

## 📂 Структура проекта

```
TerritoryClaim/
├── README.md              ← Полный гайд
├── QUICK_START.md         ← Этот файл
├── INSTALL_TOOLS.md       ← Как установить Java и Maven
├── ARCHITECTURE.md        ← Как работает код изнутри
├── TESTING.md             ← 8 тестов для проверки
│
├── pom.xml                ← Maven конфиг (не трогай!)
│
├── src/main/
│   ├── java/com/beibarys/territoryclaim/
│   │   ├── TerritoryClaimPlugin.java        ← ГЛАВНЫЙ класс
│   │   ├── ClaimManager.java                ← Управление данными
│   │   ├── commands/
│   │   │   ├── ClaimCommand.java            ← /claim
│   │   │   ├── UnclaimCommand.java          ← /unclaim
│   │   │   └── ClaimInfoCommand.java        ← /claiminfo
│   │   └── listeners/
│   │       └── ProtectionListener.java      ← Защита блоков
│   └── resources/
│       └── plugin.yml                       ← Регистрация плагина
│
└── target/                ← Папка сборки
    └── TerritoryClaim-1.0-SNAPSHOT.jar     ← ГОТОВЫЙ ПЛАГИН ✨
```

**Какие файлы учебные?**
- `README.md` — начни с этого
- `ARCHITECTURE.md` — чтобы понять код
- `TESTING.md` — чтобы проверить работу
- Все файлы в `src/main/java/` — исходный код (учись по ним!)
- `pom.xml` и `plugin.yml` — конфиги (не изменяй без надобности)

---

## ✅ Команды в игре

После установки используй:

```
/claim           ← Захватить текущий чанк
/unclaim         ← Освободить чанк
/claiminfo       ← Узнать, чей это чанк
/info            ← Альтернатива /claiminfo
```

---

## 🔧 Что дальше?

**Хочу расширить функционал:**
1. Открой нужный Java файл
2. Измени код
3. Сохрани
4. Собери заново: `mvn clean package`
5. Положи новый JAR на сервер

**Примеры расширений:**
- Добавить лимит на кол-во захватов на игрока
- Добавить `/claimlist` (список твоих захватов)
- Добавить `/claimtransfer` (передать другому)
- Добавить визуальные эффекты

Думай сам - вариантов масса! 🚀

---

## 🆘 Ошибки и решения

**Ошибка: "mvn not found"**
- Maven не установлен или не в PATH
- Переустанови с добавлением в PATH
- Перезагрузи PowerShell

**Ошибка: "BUILD FAILURE"**
- Проверь консоль - там будет причина
- Обычно: неправильная Java версия или синтаксис ошибка

**Ошибка: "Cannot find parent"**
- Нормально! Maven скачивает зависимости
- Просто дождись (может быть 10+ минут)

**Плагин не загружается**
- Проверь консоль сервера на `[TerritoryClaim]` ошибки
- Убедись, что это Java 21 и Paper 1.21.1

**Команды не работают**
- Перезагрузи сервер полностью (`/stop`)
- Проверь, что JAR в папке `/plugins/`
- Проверь, что плагин загружен (`/plugins`)

---

## 📝 Файлы для учёбы

**Начни с этих файлов:**

1. **TerritoryClaimPlugin.java** (50 строк)
   - Самый простой
   - Поймёшь жизненный цикл плагина
   
2. **ClaimManager.java** (150 строк)
   - Средняя сложность
   - Узнаешь про HashMap и YAML
   
3. **ClaimCommand.java** (40 строк)
   - Обработка команд
   
4. **ProtectionListener.java** (50 строк)
   - Слушание событий
   - Защита блоков

**Каждый файл имеет подробные комментарии на русском!**

---

## 🎓 Что ты научишься?

После этого проекта ты знаешь:

- ✅ Как создавать Minecraft плагины
- ✅ Как организовать код в классы (архитектура)
- ✅ Как работать с файлами (YAML)
- ✅ Как использовать HashMap (коллекции)
- ✅ Как обрабатывать события сервера
- ✅ Как использовать Maven для сборки
- ✅ Как работать с Paper API

Это вполне достаточно для твоего первого года Java! 🎉

---

## 🔗 Полезные ссылки

- **Paper документация:** https://docs.papermc.io/
- **Bukkit API Events:** https://hub.spigotmc.org/javadocs/paper/
- **Maven tutorial:** https://maven.apache.org/guides/getting-started/
- **Java 21 features:** https://www.oracle.com/java/technologies/javase/21-relnotes.html

---

## 💬 Если что-то не понимаешь

**Читай в таком порядке:**
1. QUICK_START.md (этот файл) - обзор
2. README.md - полный гайд установки
3. ARCHITECTURE.md - как работает код
4. Исходный код Java файлов - тут все комментарии на русском!
5. TESTING.md - конкретные примеры использования

---

**Готов к приключениям?** 🚀

Начинай с установки Java и собери плагин. Удачи! ✨
