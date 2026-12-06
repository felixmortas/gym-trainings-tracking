package com.onesignal.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24860c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f24861d = new c(false, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Z7.b f24863b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(boolean z10, Z7.b bVar) {
        this.f24862a = z10;
        this.f24863b = bVar;
    }

    public final Z7.b a() {
        return this.f24863b;
    }

    public final boolean b() {
        return this.f24862a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24862a == cVar.f24862a && this.f24863b == cVar.f24863b;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f24862a) * 31;
        Z7.b bVar = this.f24863b;
        return iHashCode + (bVar == null ? 0 : bVar.hashCode());
    }

    public String toString() {
        return "OtelConfig(isEnabled=" + this.f24862a + ", logLevel=" + this.f24863b + ')';
    }
}
