package com.squareup.wire;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.squareup.wire.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1949e {
    VARINT(0),
    FIXED64(1),
    LENGTH_DELIMITED(2),
    FIXED32(5);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26573a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f26572h = Cb.a.a(a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f26566b = new a(null);

    /* JADX INFO: renamed from: com.squareup.wire.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.squareup.wire.e$b */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f26574a;

        static {
            int[] iArr = new int[EnumC1949e.values().length];
            try {
                iArr[EnumC1949e.VARINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1949e.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1949e.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1949e.LENGTH_DELIMITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26574a = iArr;
        }
    }

    EnumC1949e(int i10) {
        this.f26573a = i10;
    }

    public final int b() {
        return this.f26573a;
    }

    public final m c() {
        int i10 = b.f26574a[ordinal()];
        if (i10 == 1) {
            return m.f26629w;
        }
        if (i10 == 2) {
            return m.f26623q;
        }
        if (i10 == 3) {
            return m.f26589A;
        }
        if (i10 == 4) {
            return m.f26597I;
        }
        throw new p293vb.o();
    }
}
