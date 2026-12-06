package L7;

import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes2.dex */
public enum b {
    NOTIFICATION_CLICK,
    APP_OPEN,
    APP_CLOSE;

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());

    public final boolean b() {
        return this == APP_CLOSE;
    }

    public final boolean c() {
        return this == APP_OPEN;
    }

    public final boolean e() {
        return this == NOTIFICATION_CLICK;
    }
}
