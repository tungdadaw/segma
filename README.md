# City Life: Credits & Casino (Fabric 1.20.1)

Fabric mod for Minecraft 1.20.1 (Java 17, Yarn mappings, Fabric API 0.92.5+1.20.1).
Mod id: citycredits, base package: com.citycredits.

## Статус: Этап 1 — Фундамент и Экономика
- Серверное хранилище данных игрока (PlayerFinanceData + PersistentState)
- Сетевая синхронизация с клиентом (Fabric Networking API v1)
- HUD: наличные, банк, долг, рейтинг, звёзды розыска
- Предмет Смартфон с GUI-меню
- Команда /city: start, balance, district, payday, money add, repay
- Ежеигровые сутки начисляют проценты по долгу (15%/5%/2% по районам)

## Сборка
    ./gradlew build

Результат: build/libs/citycredits-0.1.0.jar (без -sources).

## Тест в игре
1. /city start — выдаст $5000 и включит HUD
2. Смартфон в инвентаре (вкладка Инструменты) — ПКМ открывает меню
3. /city district 1|2|3 — выбрать район для теста процентов
4. /city money add 10000 — выдать деньги (оператор)
5. /city payday — принудительно начислить проценты

## Следующие этапы
Этап 2: риэлтор, дома, банкомат, кредиты, коллекторы.
Этап 3: казино. Этап 4: ограбления. Этап 5: полиция, больница, живой город.
