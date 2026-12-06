package com.revenuecat.purchases.common;

import com.revenuecat.purchases.strings.Emojis;
import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public enum LogIntent {
    DEBUG(AbstractC2399p.e(Emojis.INFO)),
    GOOGLE_ERROR(AbstractC2399p.n(Emojis.ROBOT, Emojis.DOUBLE_EXCLAMATION)),
    GOOGLE_WARNING(AbstractC2399p.n(Emojis.ROBOT, Emojis.DOUBLE_EXCLAMATION)),
    INFO(AbstractC2399p.e(Emojis.INFO)),
    PURCHASE(AbstractC2399p.e(Emojis.MONEY_BAG)),
    RC_ERROR(AbstractC2399p.n(Emojis.SAD_CAT_EYES, Emojis.DOUBLE_EXCLAMATION)),
    RC_PURCHASE_SUCCESS(AbstractC2399p.n(Emojis.HEART_CAT_EYES, Emojis.MONEY_BAG)),
    RC_SUCCESS(AbstractC2399p.e(Emojis.HEART_CAT_EYES)),
    USER(AbstractC2399p.e(Emojis.PERSON)),
    WARNING(AbstractC2399p.e(Emojis.WARNING)),
    AMAZON_WARNING(AbstractC2399p.n(Emojis.BOX, Emojis.DOUBLE_EXCLAMATION)),
    AMAZON_ERROR(AbstractC2399p.n(Emojis.BOX, Emojis.DOUBLE_EXCLAMATION)),
    GALAXY_WARNING(AbstractC2399p.n(Emojis.STARS, Emojis.DOUBLE_EXCLAMATION)),
    GALAXY_ERROR(AbstractC2399p.n(Emojis.STARS, Emojis.DOUBLE_EXCLAMATION));

    private final List<String> emojiList;

    LogIntent(List list) {
        this.emojiList = list;
    }

    public final List<String> getEmojiList() {
        return this.emojiList;
    }
}
