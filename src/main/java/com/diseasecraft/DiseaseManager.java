package com.diseasecraft;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import java.util.*;

public final class DiseaseManager {
    private DiseaseManager() {}
    private static final String ROOT = "DiseaseCraftData";
    private static final String ACTIVE = "ActiveDiseases";
    private static final String NEXT = "NextDiseaseTick";
    private static final String[] NAMES = {
            "Простуда",
            "Грипп",
            "Бронхит",
            "Пневмония",
            "Фарингит",
            "Тонзиллит",
            "Синусит",
            "Ларингит",
            "Ринит",
            "Трахеит",
            "Лихорадка",
            "Малярийная лихорадка",
            "Желудочная инфекция",
            "Кишечная инфекция",
            "Гастроэнтерит",
            "Пищевое отравление",
            "Дизентерийный синдром",
            "Сальмонеллёзный синдром",
            "Вирусная слабость",
            "Инфекционная усталость",
            "Анемия",
            "Обезвоживание",
            "Истощение",
            "Бессонница",
            "Мигрень",
            "Головокружение",
            "Нарушение равновесия",
            "Светобоязнь",
            "Шум в ушах",
            "Затуманенное зрение",
            "Аллергический насморк",
            "Пыльцевая аллергия",
            "Пищевая аллергия",
            "Кожное раздражение",
            "Крапивница",
            "Отёчность",
            "Зудящая сыпь",
            "Солнечный ожог",
            "Переохлаждение",
            "Перегрев",
            "Гипотермия",
            "Тепловое истощение",
            "Судороги",
            "Мышечная слабость",
            "Боль в суставах",
            "Артрит",
            "Растяжение связок",
            "Боль в спине",
            "Тремор",
            "Нарушение координации",
            "Паразитарная инфекция",
            "Глистная инвазия",
            "Кожный паразитоз",
            "Грибковое раздражение",
            "Грибковая инфекция",
            "Кандидозный синдром",
            "Токсическое отравление",
            "Дымовое раздражение",
            "Пыльное раздражение",
            "Укусная реакция",
            "Лесная лихорадка",
            "Болотная лихорадка",
            "Пещерная хворь",
            "Шахтёрский кашель",
            "Песчаная горячка",
            "Морозная хворь",
            "Проклятие слабости",
            "Синдром усталых ног",
            "Синдром тяжёлых рук",
            "Синдром дрожащих рук",
            "Нарушение аппетита",
            "Тошнота",
            "Кишечные спазмы",
            "Изжога",
            "Несварение",
            "Потеря сил",
            "Низкое давление",
            "Учащённый пульс",
            "Нарушение дыхания",
            "Одышка",
            "Воспаление глаз",
            "Раздражение глаз",
            "Сухость глаз",
            "Снижение слуха",
            "Заложенность ушей",
            "Нарушение обоняния",
            "Потеря вкуса",
            "Сухость горла",
            "Охриплость",
            "Частый кашель",
            "Ночной кашель",
            "Приступы чихания",
            "Озноб",
            "Повышенная температура",
            "Холодный пот",
            "Ломота в теле",
            "Слабость после бега",
            "Медленное восстановление",
            "Сонливость",
            "Дневная усталость",
            "Нервное истощение",
            "Рассеянность",
            "Забывчивость",
            "Замедленная реакция",
            "Нарушение фокуса",
            "Паническая дрожь",
            "Беспокойный сон",
            "Кошмарный синдром",
            "Сенсорная перегрузка",
            "Звон в голове",
            "Костная ломота",
            "Суставная скованность",
            "Отёк конечностей",
            "Слабость коленей",
            "Боль в ступнях",
            "Боль в кистях",
            "Судороги икр",
            "Мышечный спазм",
            "Покалывание пальцев",
            "Онемение",
            "Пятнистая сыпь",
            "Красная сыпь",
            "Пузырчатое раздражение",
            "Сухая кожа",
            "Трещины кожи",
            "Воспаление кожи",
            "Повышенная чувствительность",
            "Реакция на пыль",
            "Реакция на споры",
            "Реакция на шерсть",
            "Синдром болотного газа",
            "Синдром пещерной пыли",
            "Синдром ледяного ветра",
            "Синдром жаркого песка",
            "Синдром тёмной шахты",
            "Синдром долгого плавания",
            "Синдром высотной усталости",
            "Синдром долгого бега",
            "Синдром ночного бодрствования",
            "Синдром голодного странника",
            "Неизвестная хворь I",
            "Неизвестная хворь II",
            "Неизвестная хворь III",
            "Неизвестная хворь IV",
            "Неизвестная хворь V",
            "Смешанная инфекция",
            "Сезонная хворь",
            "Редкая лихорадка",
            "Хроническая слабость",
            "Загадочный недуг"
    };
    private static final MobEffect[] EFFECTS = {
        MobEffects.MOVEMENT_SLOWDOWN, MobEffects.WEAKNESS, MobEffects.DIG_SLOWDOWN,
        MobEffects.HUNGER, MobEffects.CONFUSION, MobEffects.BLINDNESS, MobEffects.POISON,
        MobEffects.MOVEMENT_SLOWDOWN, MobEffects.DIG_SLOWDOWN, MobEffects.WEAKNESS,
        MobEffects.DAMAGE_BOOST, MobEffects.JUMP, MobEffects.HUNGER, MobEffects.CONFUSION,
        MobEffects.WEAKNESS, MobEffects.MOVEMENT_SLOWDOWN
    };
    public static int diseaseCount() { return NAMES.length; }
    public static String diseaseName(String id) {
        try { return NAMES[Integer.parseInt(id)]; } catch (Exception ignored) { return "Неизвестное заболевание"; }
    }
    private static CompoundTag data(ServerPlayer player) {
        CompoundTag persistent = player.getPersistentData();
        if (!persistent.contains(ROOT)) persistent.put(ROOT, new CompoundTag());
        return persistent.getCompound(ROOT);
    }
    private static ListTag active(CompoundTag data) {
        if (!data.contains(ACTIVE, 9)) data.put(ACTIVE, new ListTag());
        return data.getList(ACTIVE, 8);
    }
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player) || player.isSpectator()) return;
        CompoundTag data = data(player);
        long now = player.level().getGameTime();
        if (!data.contains(NEXT)) data.putLong(NEXT, now + 3600 + player.getRandom().nextInt(1201));
        ListTag diseases = active(data);
        if (now >= data.getLong(NEXT)) {
            if (diseases.size() < NAMES.length) {
                Set<Integer> used = new HashSet<>();
                for (int i = 0; i < diseases.size(); i++) { try { used.add(Integer.parseInt(diseases.getString(i))); } catch (Exception ignored) {} }
                List<Integer> choices = new ArrayList<>();
                for (int i = 0; i < NAMES.length; i++) if (!used.contains(i)) choices.add(i);
                if (!choices.isEmpty()) {
                    int selected = choices.get(player.getRandom().nextInt(choices.size()));
                    diseases.add(StringTag.valueOf(Integer.toString(selected)));
                    player.sendSystemMessage(Component.literal("§c[ DiseaseCraft ] §fВы заболели: §e" + NAMES[selected] + "§f. Используйте §b/diseasecraft status§f для списка заболеваний."));
                }
            }
            data.putLong(NEXT, now + 3600 + player.getRandom().nextInt(1201));
        }
        if (player.tickCount % 60 == 0) {
            for (int i = 0; i < diseases.size(); i++) {
                try {
                    int id = Integer.parseInt(diseases.getString(i));
                    MobEffect effect = EFFECTS[id % EFFECTS.length];
                    int amplifier = (id % 11 == 0) ? 1 : 0;
                    player.addEffect(new MobEffectInstance(effect, 100, amplifier, false, false, true));
                } catch (Exception ignored) {}
            }
        }
    }
    public static List<String> getActive(ServerPlayer player) {
        List<String> result = new ArrayList<>();
        ListTag list = active(data(player));
        for (int i = 0; i < list.size(); i++) result.add(diseaseName(list.getString(i)));
        return result;
    }
    public static void cureAll(ServerPlayer player) {
        data(player).put(ACTIVE, new ListTag());
    }
}
