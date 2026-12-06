package com.onesignal.user.internal;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f25901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f25902c;

    public a(String str, boolean z10, boolean z11) {
        this.f25900a = str;
        this.f25901b = z10;
        this.f25902c = z11;
    }

    public final String a() {
        return this.f25900a;
    }

    public final boolean b() {
        return this.f25902c;
    }

    public final boolean c() {
        return this.f25901b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return q.b(this.f25900a, aVar.f25900a) && this.f25901b == aVar.f25901b && this.f25902c == aVar.f25902c;
    }

    public int hashCode() {
        String str = this.f25900a;
        return ((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.f25901b)) * 31) + Boolean.hashCode(this.f25902c);
    }

    public String toString() {
        return "AppIdResolution(appId=" + this.f25900a + ", forceCreateUser=" + this.f25901b + ", failed=" + this.f25902c + ')';
    }
}
