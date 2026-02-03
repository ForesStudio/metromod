# Lamps Mod (Fabric 1.20.1)

Это минимальный пример мода на Fabric 1.20.1, который добавляет декоративную лампу.

## Быстрый старт
1. Установите Java 17.
2. Если у вас нет Gradle Wrapper, создайте его:
   ```bash
   ./scripts/bootstrap-gradle-wrapper.sh
   ```
3. Запустите из корня проекта:
   ```bash
   ./gradlew genSources
   ./gradlew runClient
   ```
4. В игре найдите предмет `Ceiling Lamp` и установите его как блок.

## Сборка JAR
1. Убедитесь, что установлен Java 17.
2. Соберите мод:
   ```bash
   ./gradlew build
   ```
3. Готовый JAR будет в `build/libs/lampsmod-1.0.0.jar`.

## Установка мода
1. Установите **Fabric Loader** и **Fabric API** для версии 1.20.1.
2. Скопируйте `build/libs/lampsmod-1.0.0.jar` в папку `.minecraft/mods`.
3. Запустите игру через профиль Fabric.

## Что дальше
- Добавьте рецепт крафта (через `data/lampsmod/recipes`).
- Создайте собственные текстуры в `assets/lampsmod/textures`.
- Расширьте логику: включение/выключение от редстоуна, анимации и т.д.
