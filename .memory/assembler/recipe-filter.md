# Фильтр рецептов сборщика
Этап: реализован (1.0.4+).
Контекст: модпакерам нужно запрещать/разрешать рецепты BM в Blood Assembler.
Решение: правила `[kind@]ns:path` с `*`; источники — конфиг `recipe_filter` и датапак `bmaddon_recipe_filters/*.json` (KubeJS через highPriorityData). Deny сильнее allow; любой allow включает whitelist. Отдельный Java/CT API не делали — датапак покрывает KubeJS и /reload.
Связи: src/main/java/com/edgemq/bmaddon/recipefilter/, crafting-plan-requirements.md
