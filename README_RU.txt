MASLO BY CLIENT 1.0.0 — исходный проект
Minecraft Java Edition 1.21.11 / Fabric

Что есть в этой стартовой сборке:
- меню открывается клавишей Right Shift;
- переключатель Auto Sprint;
- базовая структура Fabric-проекта.

Это ZIP с ИСХОДНИКАМИ, а не готовый .jar.
Боевые автоматизации, наведение и обход античита в архив не включены.

Сборка на Windows:
1. Установи Java 21.
2. Распакуй ZIP в отдельную папку.
3. Открой папку MasloBY через IntelliJ IDEA как Gradle-проект.
4. Дождись загрузки зависимостей.
5. В терминале IntelliJ выполни: gradlew.bat build
6. Готовый JAR появится в build\libs\maslo-by-1.0.0.jar

Примечание:
В проекте используется официальный Mojang mappings для 1.21.11.
Если Gradle сообщит о несовпадении версии Loom/Loader, обнови версии в gradle.properties
по официальной странице Fabric Develop для Minecraft 1.21.11.
