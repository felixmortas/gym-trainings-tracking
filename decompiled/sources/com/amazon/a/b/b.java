package com.amazon.a.b;

import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Date f17960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f17961e;

    public b(com.amazon.a.a.o.b.f fVar) {
        this.f17957a = a("checksum", fVar);
        this.f17958b = a("customerId", fVar);
        this.f17959c = a("deviceId", fVar);
        this.f17961e = a("packageName", fVar);
        this.f17960d = b("expiration", fVar);
    }

    private String a(String str, com.amazon.a.a.o.b.f fVar) throws com.amazon.a.a.o.b.a.b {
        String strA = fVar.a(str);
        if (com.amazon.a.a.o.e.a(strA)) {
            throw com.amazon.a.a.o.b.a.b.a(str);
        }
        return strA;
    }

    private Date b(String str, com.amazon.a.a.o.b.f fVar) throws com.amazon.a.a.o.b.a.b {
        String strA = a(str, fVar);
        try {
            return new Date(Long.parseLong(strA));
        } catch (NumberFormatException unused) {
            throw com.amazon.a.a.o.b.a.b.a(str, strA);
        }
    }

    public String c() {
        return this.f17959c;
    }

    public Date d() {
        return this.f17960d;
    }

    public String e() {
        return this.f17961e;
    }

    public String a() {
        return this.f17957a;
    }

    public String b() {
        return this.f17958b;
    }
}
