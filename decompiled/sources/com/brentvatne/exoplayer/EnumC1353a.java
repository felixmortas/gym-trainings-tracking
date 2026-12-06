package com.brentvatne.exoplayer;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.brentvatne.exoplayer.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1353a {
    SPEAKER("speaker", 3),
    EARPIECE("earpiece", 0);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18896b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f18894g = Cb.a.a(a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0341a f18890c = new C0341a(null);

    /* JADX INFO: renamed from: com.brentvatne.exoplayer.a$a, reason: collision with other inner class name */
    public static final class C0341a {
        public /* synthetic */ C0341a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC1353a a(String name) {
            kotlin.jvm.internal.q.g(name, "name");
            for (EnumC1353a enumC1353a : EnumC1353a.values()) {
                if (Rb.m.x(enumC1353a.f18895a, name, true)) {
                    return enumC1353a;
                }
            }
            return EnumC1353a.SPEAKER;
        }

        private C0341a() {
        }
    }

    EnumC1353a(String str, int i10) {
        this.f18895a = str;
        this.f18896b = i10;
    }

    public final int c() {
        return this.f18896b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return EnumC1353a.class.getSimpleName() + "(" + this.f18895a + ", " + this.f18896b + ")";
    }
}
