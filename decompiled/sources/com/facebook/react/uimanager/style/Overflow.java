package com.facebook.react.uimanager.style;

import Cb.a;
import com.facebook.react.uimanager.ViewProps;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public enum Overflow {
    VISIBLE,
    HIDDEN,
    SCROLL;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Overflow fromString(String overflow) {
            q.g(overflow, "overflow");
            String lowerCase = overflow.toLowerCase(Locale.ROOT);
            q.f(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -1217487446) {
                if (lowerCase.equals(ViewProps.HIDDEN)) {
                    return Overflow.HIDDEN;
                }
                return null;
            }
            if (iHashCode == -907680051) {
                if (lowerCase.equals(ViewProps.SCROLL)) {
                    return Overflow.SCROLL;
                }
                return null;
            }
            if (iHashCode == 466743410 && lowerCase.equals(ViewProps.VISIBLE)) {
                return Overflow.VISIBLE;
            }
            return null;
        }

        private Companion() {
        }
    }

    public static final Overflow fromString(String str) {
        return Companion.fromString(str);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
