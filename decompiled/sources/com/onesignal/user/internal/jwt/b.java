package com.onesignal.user.internal.jwt;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public enum b {
    UNKNOWN,
    NOT_REQUIRED,
    REQUIRED;

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    public static final a Companion = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(Boolean bool) {
            if (bool == null) {
                return b.UNKNOWN;
            }
            if (q.b(bool, Boolean.FALSE)) {
                return b.NOT_REQUIRED;
            }
            if (q.b(bool, Boolean.TRUE)) {
                return b.REQUIRED;
            }
            throw new o();
        }

        private a() {
        }
    }
}
