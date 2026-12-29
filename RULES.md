# ПРАВИЛА ГЕНЕРАЦИИ КОДА ДЛЯ ЭТОГО РЕПОЗИТОРИЯ
1. **Целевая версия:** строго Minecraft Java Edition **1.20.1**, загрузчик **Fabric**, **Java 17**, маппинги **Yarn** (как в `gradle.properties`).
2. **Запрет на смешивание версий:** Не используй API из Minecraft 1.20.2, 1.20.4 или 1.21+ (например, `DataComponentTypes` или `Identifier.of()` — в 1.20.1 используется `new Identifier("citycredits", "...")` и `NbtCompound`).
3. **Пакет и ID мода:** `mod_id = citycredits`, базовый пакет `com.citycredits`.
4. **Архитектура:** Вся игровая экономика, долги, розыск, шум при ограблении и состояние дома хранятся на стороне сервера (`ServerPlayerEntity` / `PersistentState`) и синхронизируются с клиентом через `ServerPlayNetworking` / `ClientPlayNetworking` для отрисовки HUD.
5. **Порядок разработки:** Реализуй строго по одному модулю из `MOD_SPEC_1_20_1.md` за раз, после каждого этапа проверяй компиляцию и регистрацию в `CityCreditsMod.java` и `fabric.mod.json`.
