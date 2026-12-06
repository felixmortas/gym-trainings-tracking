package com.onesignal.core.internal.http.impl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f24019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f24020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f24021e;

    public e() {
        this(null, null, null, null, null, 31, null);
    }

    public final String a() {
        return this.f24017a;
    }

    public final String b() {
        return this.f24021e;
    }

    public final Integer c() {
        return this.f24019c;
    }

    public final String d() {
        return this.f24018b;
    }

    public final Long e() {
        return this.f24020d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return q.b(this.f24017a, eVar.f24017a) && q.b(this.f24018b, eVar.f24018b) && q.b(this.f24019c, eVar.f24019c) && q.b(this.f24020d, eVar.f24020d) && q.b(this.f24021e, eVar.f24021e);
    }

    public int hashCode() {
        String str = this.f24017a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f24018b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f24019c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Long l10 = this.f24020d;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str3 = this.f24021e;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "OptionalHeaders(cacheKey=" + this.f24017a + ", rywToken=" + this.f24018b + ", retryCount=" + this.f24019c + ", sessionDuration=" + this.f24020d + ", jwt=" + this.f24021e + ')';
    }

    public e(String str, String str2, Integer num, Long l10, String str3) {
        this.f24017a = str;
        this.f24018b = str2;
        this.f24019c = num;
        this.f24020d = l10;
        this.f24021e = str3;
    }

    public /* synthetic */ e(String str, String str2, Integer num, Long l10, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : str3);
    }
}
