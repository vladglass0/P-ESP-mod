# P-ESP-mod

Клиентский мод для Minecraft Java 26.3 на Fabric. Подсвечивает контуры других игроков, загруженных у клиента, сквозь блоки.

Для Minecraft 1.21.8 используйте ветку [`1.21.8`](https://github.com/vladglass0/P-ESP-mod/tree/1.21.8) или [релиз `v1.0.0`](https://github.com/vladglass0/P-ESP-mod/releases/tag/v1.0.0).

## Установка

Установите Java 25 и Fabric Loader 0.20.1 или новее для Minecraft 26.3. Поместите JAR мода и Fabric API для 26.3 в папку `mods` профиля. В игре нажмите **O**, чтобы переключить подсветку. Клавишу можно переназначить в настройках управления.

## Сборка на Linux

Используйте JDK 25 и Gradle 9.8.2. В корне репозитория выполните `gradle build`. Готовый файл появится в `build/libs/player-esp-1.1.0.jar`.

## Проверка и релиз

GitHub Actions запускает `gradle build` при пуше в ветку и при обновлении pull request. После успешной сборки тега с префиксом `v` workflow публикует GitHub Release с JAR.

Перед релизом установите нужную версию в `build.gradle` и отправьте тег для соответствующего коммита. Например, для версии 1.1.0 выполните:

```bash
git tag v1.1.0
git push origin v1.1.0
```
