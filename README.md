# PurpleDLC — Fabric-клиент для Minecraft 1.21.11

## Запуск
- **Через start.bat** — двойной клик (нужна JDK 21 в PATH). Первый запуск качает Gradle, игру и Fabric.
- **Через IntelliJ IDEA** — `File → Open` → папка проекта → Open as Gradle Project.
  В `Settings → Build Tools → Gradle` поставь **Gradle JDK = 21**. После синхронизации появится
  конфигурация **Minecraft Client** — запускай её.

## Управление
- **Right Shift** — ClickGUI (ЛКМ — вкл/выкл, ПКМ — назначить бинд, заголовок — перетаскивать).
- Команды (префикс `.`): `.help`, `.toggle <модуль>`, `.bind add <модуль> <кнопка>`,
  `.bind remove <модуль>`, `.bind list`, `.cfg save|load|list|delete <название>`.
- Конфиги лежат в `run/config/purpledlc/*.json`; `default` загружается при старте и сохраняется при выходе.

## Модули
AutoSprint, NoJumpDelay, AutoTool, FullBright; HUD: Watermark, Keybinds, Potions.

## Если не компилируется после обновления версии
Названия методов рендера/ввода у Mojang меняются почти каждый релиз. Всё версионно-зависимое
собрано в `util/Compat.java`, плюс сигнатуры `render / mouseClicked / keyPressed`
в `gui/ClickGuiScreen.java` и `hud/HudRenderer.java`. Версии зависимостей — в `gradle.properties`.
