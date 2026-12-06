package com.facebook.react.uimanager;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum PointerEvents {
    NONE,
    BOX_NONE,
    BOX_ONLY,
    AUTO;

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(values());
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean canBeTouchTarget(PointerEvents pointerEvents) {
            kotlin.jvm.internal.q.g(pointerEvents, "pointerEvents");
            return pointerEvents == PointerEvents.AUTO || pointerEvents == PointerEvents.BOX_ONLY;
        }

        public final boolean canChildrenBeTouchTarget(PointerEvents pointerEvents) {
            kotlin.jvm.internal.q.g(pointerEvents, "pointerEvents");
            return pointerEvents == PointerEvents.AUTO || pointerEvents == PointerEvents.BOX_NONE;
        }

        public final PointerEvents parsePointerEvents(String str) {
            if (str == null) {
                return PointerEvents.AUTO;
            }
            Locale US = Locale.US;
            kotlin.jvm.internal.q.f(US, "US");
            String upperCase = str.toUpperCase(US);
            kotlin.jvm.internal.q.f(upperCase, "toUpperCase(...)");
            return PointerEvents.valueOf(Rb.m.E(upperCase, "-", "_", false, 4, null));
        }

        private Companion() {
        }
    }

    public static final boolean canBeTouchTarget(PointerEvents pointerEvents) {
        return Companion.canBeTouchTarget(pointerEvents);
    }

    public static final boolean canChildrenBeTouchTarget(PointerEvents pointerEvents) {
        return Companion.canChildrenBeTouchTarget(pointerEvents);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static final PointerEvents parsePointerEvents(String str) {
        return Companion.parsePointerEvents(str);
    }
}
