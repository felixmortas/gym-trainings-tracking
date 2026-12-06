package com.facebook.react.views.text;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum TextTransform {
    NONE,
    UPPERCASE,
    LOWERCASE,
    CAPITALIZE,
    UNSET;

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(values());
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String apply(String str, TextTransform textTransform) {
            if (str != null) {
                return TextTransformKt.applyTextTransform(str, textTransform);
            }
            return null;
        }

        private Companion() {
        }
    }

    public static final String apply(String str, TextTransform textTransform) {
        return Companion.apply(str, textTransform);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
