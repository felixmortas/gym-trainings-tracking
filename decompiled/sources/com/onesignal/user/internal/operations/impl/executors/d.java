package com.onesignal.user.internal.operations.impl.executors;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f26047d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f26050c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(String onesignalId) {
            q.g(onesignalId, "onesignalId");
            return new d("onesignal_id", onesignalId, null);
        }

        private a() {
        }
    }

    public d(String aliasLabel, String aliasValue, String str) {
        q.g(aliasLabel, "aliasLabel");
        q.g(aliasValue, "aliasValue");
        this.f26048a = aliasLabel;
        this.f26049b = aliasValue;
        this.f26050c = str;
    }

    public final String a() {
        return this.f26048a;
    }

    public final String b() {
        return this.f26049b;
    }

    public final String c() {
        return this.f26050c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return q.b(this.f26048a, dVar.f26048a) && q.b(this.f26049b, dVar.f26049b) && q.b(this.f26050c, dVar.f26050c);
    }

    public int hashCode() {
        int iHashCode = ((this.f26048a.hashCode() * 31) + this.f26049b.hashCode()) * 31;
        String str = this.f26050c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "IvBackendParams(aliasLabel=" + this.f26048a + ", aliasValue=" + this.f26049b + ", jwt=" + this.f26050c + ')';
    }
}
