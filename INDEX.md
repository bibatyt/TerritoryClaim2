# 🗺️ ОГЛАВЛЕНИЕ И НАВИГАЦИЯ

Твой проект содержит много файлов. Этот файл поможет найти всё!

---

## 📍 ТЫ ЗДЕСЬ

```
C:\Users\user\Desktop\Новая папка (4)\TerritoryClaim\
```

---

## 📚 НАВИГАЦИЯ ПО ДОКУМЕНТАМ

### 🎯 НАЧНИ С ЭТОГО

**[README.md](README.md)** ⭐ **← ПРОЧИТАЙ ПЕРВЫМ!**
- Полный гайд по установке, сборке и использованию
- Объяснение функциональности
- FAQ
- Ссылки на дополнительные ресурсы
- **Время: 15 минут**

### ⚡ ЕСЛИ СПЕШИШЬ

**[QUICK_START.md](QUICK_START.md)** - Быстрый старт за 5 минут
- Минимальный абсолют для сборки
- Быстрая проверка
- **Время: 5 минут**

### 🔧 УСТАНОВКА ИНСТРУМЕНТОВ

**[INSTALL_TOOLS.md](INSTALL_TOOLS.md)** - Как установить Java 21 и Maven
- Пошаговые инструкции для Windows
- Несколько вариантов установки
- Диагностика ошибок
- **Время: 1-2 часа (включая установку)**

### 📖 ПОНИМАНИЕ СТРУКТУРЫ

**[ARCHITECTURE.md](ARCHITECTURE.md)** - Как работает код внутри
- Жизненный цикл приложения
- Описание каждого компонента
- Диаграммы потоков
- Почему выбран такой дизайн
- **Время: 20 минут**

### ✅ ТЕСТИРОВАНИЕ

**[TESTING.md](TESTING.md)** - 8 подробных тестов
- Каждый тест с пошаговыми инструкциями
- Ожидаемые результаты
- Таблица диагностики
- **Время: 30-45 минут (практика в игре)**

### 📊 СТАТУС ПРОЕКТА

**[PROJECT_STATUS.md](PROJECT_STATUS.md)** - Статистика и обзор
- Что было создано
- Статистика кода
- Функциональность (список всего)
- План чтения документации
- Идеи для расширения
- **Время: 10 минут**

### ℹ️ ЭТОТ ФАЙЛ

**[INDEX.md](INDEX.md)** - Навигация (этот файл)
- Где найти что
- **Время: 5 минут**

---

## 💻 ИСХОДНЫЙ КОД

### Главные файлы (обязательно к пониманию)

| Файл | Строк | Сложность | Что учится |
|------|-------|-----------|-----------|
| [TerritoryClaimPlugin.java](src/main/java/com/beibarys/territoryclaim/TerritoryClaimPlugin.java) | 55 | ⭐ Базовая | Жизненный цикл плагина |
| [ClaimManager.java](src/main/java/com/beibarys/territoryclaim/ClaimManager.java) | 200 | ⭐⭐ Средняя | HashMap, YAML, сохранение данных |

### Классы команд (обработчики команд)

| Файл | Строк | Функция |
|------|-------|---------|
| [ClaimCommand.java](src/main/java/com/beibarys/territoryclaim/commands/ClaimCommand.java) | 45 | `/claim` - захватить чанк |
| [UnclaimCommand.java](src/main/java/com/beibarys/territoryclaim/commands/UnclaimCommand.java) | 50 | `/unclaim` - отпустить чанк |
| [ClaimInfoCommand.java](src/main/java/com/beibarys/territoryclaim/commands/ClaimInfoCommand.java) | 60 | `/claiminfo` - информация о чанке |

### Слушатель событий

| Файл | Строк | Функция |
|------|-------|---------|
| [ProtectionListener.java](src/main/java/com/beibarys/territoryclaim/listeners/ProtectionListener.java) | 70 | Защита блоков от повреждения |

### Конфигурационные файлы

| Файл | Рол | Описание |
|------|-----|---------|
| [pom.xml](pom.xml) | Maven конфиг | Зависимости и сборка |
| [plugin.yml](src/main/resources/plugin.yml) | Регистрация плагина | Команды и информация плагина |

---

## 🎯 ПЛАН ЧТЕНИЯ ПО УРОВНЯМ

### 👶 Для начинающих (новичок в Java)

1. **README.md** - общий обзор
2. **QUICK_START.md** - быстрая попытка
3. **INSTALL_TOOLS.md** - установка
4. **TerritoryClaimPlugin.java** - простейший файл
5. **TESTING.md** - посмотреть результат
6. **ARCHITECTURE.md** - понять как это работает

**Время: 3-4 часа**

### 👨‍💻 Для опытных (знает Java основы)

1. **README.md** - обзор функциональности
2. **INSTALL_TOOLS.md** - установка (5 минут)
3. **pom.xml + plugin.yml** - понять конфиг (5 минут)
4. **Все Java файлы** - быстро пройти по коду (30 минут)
5. **TESTING.md** - порвентестировать
6. **ARCHITECTURE.md** - углубиться в дизайн

**Время: 2 часа**

### 🚀 Для продвинутых (опыт с плагинами)

1. **QUICK_START.md** - быстрый старт (5 минут)
2. **pom.xml** - проверить версии зависимостей (2 минуты)
3. **plugin.yml** - проверить регистрацию (1 минута)
4. **ClaimManager.java** - посмотреть реализацию (10 минут)
5. **PROJECT_STATUS.md** - идеи для расширения (5 минут)

**Время: 30 минут**

---

## 🛠️ КАК СОБРАТЬ И ЗАПУСТИТЬ

### Шаг 1: Установка

```bash
# Если нет Java 21 и Maven
# Читай INSTALL_TOOLS.md
```

### Шаг 2: Сборка

```powershell
cd "C:\Users\user\Desktop\Новая папка (4)\TerritoryClaim"
mvn clean package
```

### Шаг 3: Установка на сервер

```
target/TerritoryClaim-1.0-SNAPSHOT.jar → СЕРВЕР/plugins/
```

### Шаг 4: Перезагрузка

```
/reload confirm
```

### Шаг 5: Тестирование

Файл: **TESTING.md**

---

## 📁 ПОЛНАЯ СТРУКТУРА ПРОЕКТА

```
TerritoryClaim/
│
├── 📄 README.md                    ← Начни отсюда!
├── 📄 QUICK_START.md               ← Быстрый старт
├── 📄 INSTALL_TOOLS.md             ← Установка Java/Maven
├── 📄 ARCHITECTURE.md              ← Как работает код
├── 📄 TESTING.md                   ← 8 тестов
├── 📄 PROJECT_STATUS.md            ← Статистика проекта
├── 📄 INDEX.md                     ← Этот файл (навигация)
│
├── 📋 pom.xml                      ← Maven конфигурация
│
├── 📦 src/
│   └── main/
│       ├── 🌐 java/com/beibarys/territoryclaim/
│       │   ├── ⭐ TerritoryClaimPlugin.java       (главный класс)
│       │   ├── ⭐ ClaimManager.java               (управление данными)
│       │   │
│       │   ├── 📂 commands/
│       │   │   ├── ClaimCommand.java
│       │   │   ├── UnclaimCommand.java
│       │   │   └── ClaimInfoCommand.java
│       │   │
│       │   └── 📂 listeners/
│       │       └── ProtectionListener.java
│       │
│       └── 📝 resources/
│           └── plugin.yml                  (регистрация)
│
└── 📦 target/                      ← После сборки
    └── TerritoryClaim-1.0-SNAPSHOT.jar   (ГОТОВЫЙ плагин!)
```

**⭐** = главные файлы для изучения
**📂** = пакеты (папки)

---

## 🎓 УЧЕБНЫЙ ПЛАН

### День 1: Подготовка (2-3 часа)

- [ ] Установи Java 21 (INSTALL_TOOLS.md)
- [ ] Установи Maven (INSTALL_TOOLS.md)
- [ ] Собери проект (`mvn clean package`)
- [ ] Положи JAR на сервер

**Результат:** Готовый JAR файл ✅

### День 2: Тестирование (1 час)

- [ ] Перезагрузи сервер
- [ ] Пройди 8 тестов (TESTING.md)
- [ ] Убедись, что всё работает

**Результат:** Рабочий плагин в игре ✅

### День 3: Понимание кода (2-3 часа)

- [ ] Читай README.md - общий обзор
- [ ] Читай TerritoryClaimPlugin.java - жизненный цикл
- [ ] Читай ClaimManager.java - работа с данными
- [ ] Читай Commands - обработка команд
- [ ] Читай ProtectionListener.java - события

**Результат:** Полное понимание архитектуры ✅

### День 4: Расширение (варьируется)

- [ ] Выбери идею для расширения
- [ ] Добавь новую функцию
- [ ] Протестируй
- [ ] Поделись с друзьями!

**Результат:** Твой собственный функционал ✅

---

## 💡 БЫСТРЫЕ ССЫЛКИ

**Мне нужно...**

| Задача | Файл |
|--------|------|
| Установить Java и Maven | [INSTALL_TOOLS.md](INSTALL_TOOLS.md) |
| Быстро собрать проект | [QUICK_START.md](QUICK_START.md) |
| Понять как работает код | [ARCHITECTURE.md](ARCHITECTURE.md) |
| Протестировать в игре | [TESTING.md](TESTING.md) |
| Понять полную функциональность | [README.md](README.md) |
| Посмотреть статистику проекта | [PROJECT_STATUS.md](PROJECT_STATUS.md) |
| Найти нужный класс | Смотри папки ниже ⬇️ |

---

## 📚 ПО УРОВНЮ СЛОЖНОСТИ

### 🟢 БАЗОВЫЕ

- TerritoryClaimPlugin.java - точка входа
- plugin.yml - регистрация
- Commands - простая обработка

**Для:** новичков, понимание основ

### 🟡 СРЕДНИЕ

- ClaimManager.java - сложная логика
- Collections (HashMap)
- File I/O (YAML сохранение)

**Для:** опыт с Java, готовность к сложности

### 🔴 ПРОДВИНУТЫЕ

- ProtectionListener.java - события Bukkit
- Асинхронные события
- Event система в целом

**Для:** опыт с Minecraft API

---

## 🚀 БЫСТРЫЙ ПОМОЩНИК

**Я новичок в Java:**
→ Читай README.md → QUICK_START.md → TESTING.md → ARCHITECTURE.md

**У меня есть опыт с Java:**
→ QUICK_START.md → TESTING.md → Код файлы → ARCHITECTURE.md

**Я разработчик плагинов:**
→ QUICK_START.md → pom.xml → plugin.yml → Код → PROJECT_STATUS.md

**Мне нужна помощь:**
→ INSTALL_TOOLS.md (если проблема с установкой)
→ TESTING.md (если проблема с функциональностью)
→ ARCHITECTURE.md (если не понимаю код)

---

## ✅ ЧЕК-ЛИСТ ПЕРВОГО ЗАПУСКА

- [ ] Читал README.md (обзор)
- [ ] Установил Java 21 (проверил: `java -version`)
- [ ] Установил Maven (проверил: `mvn --version`)
- [ ] Собрал проект (`mvn clean package`)
- [ ] Получил файл `target/TerritoryClaim-1.0-SNAPSHOT.jar`
- [ ] Копировал JAR на сервер в папку `plugins/`
- [ ] Перезагрузил сервер (`/reload confirm`)
- [ ] Видяв [TerritoryClaim] загружен в консоли
- [ ] Тестировал команды в игре (`/claim`, `/claiminfo`, `/unclaim`)
- [ ] Пройденл 8 тестов из TESTING.md

**Если всё ✅ - плагин работает идеально!**

---

## 🎉 ГОТОВО!

Ты успешно:
- ✅ Создал Java проект
- ✅ Собрал его через Maven
- ✅ Установил на Minecraft сервер
- ✅ Протестировал функциональность
- ✅ Разобрался в коде

**Ты готов к более сложным проектам!**

---

**Начни с [README.md](README.md)!** 👈

Удачи! 🚀
