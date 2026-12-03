# Ячейки Жизненной эссенции 1M–2048M
Этап: реализован.
Контекст: нужно хранить много LE в ME; ванильные жидкостные ячейки AE2 до 256k.
Решение: LifeEssenceStorageCellItem extends BasicStorageCell, 1 тип, isBlackListed пропускает только LE. M = 1 000 000 байт (не 1024²): так 2048M = 2.048e9 влезает в int getBytes() API AE2. Компоненты по цепочке от ae2:cell_component_256k; x4-шаг = 4 предыдущих, x2-шаг (128M, 256M, 2048M) = 2. Скрижали: пропитанная → демоническая → эфирная. Карта переполнения только. Текстуры — перекраска AE2 (tools/gen_cell_textures.py, лицензия ассетов AE2 CC BY-NC-SA).
Связи: registry/BMAddonCells.java, item/LifeEssenceStorageCellItem.java, data/bmaddon/recipes/cells/
