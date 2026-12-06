package Cb;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final EnumEntries a(Enum[] entries) {
        q.g(entries, "entries");
        return new b(entries);
    }
}
