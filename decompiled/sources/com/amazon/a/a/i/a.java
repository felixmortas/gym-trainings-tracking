package com.amazon.a.a.i;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class a extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f17570b = "a";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f17571e = "http://www.amazon.com/gp/mas/get-appstore/android/ref=mas_mx_mba_iap_dl";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f17572f = "Amazon Appstore required";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f17573g = "Amazon Appstore Update Required";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f17574j = 31536000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.amazon.a.a.k.a
    private com.amazon.a.a.a.a f17575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f17576i;

    public a(c cVar) {
        super(cVar);
        this.f17576i = cVar;
    }

    @Override // com.amazon.a.a.e.c
    protected long h() {
        return 31536000L;
    }

    @Override // com.amazon.a.a.i.h
    protected void i() {
        if (f17572f.equalsIgnoreCase(this.f17576i.e()) || f17573g.equalsIgnoreCase(this.f17576i.e())) {
            try {
                Activity activityB = this.f17575h.b();
                if (activityB == null) {
                    activityB = this.f17575h.a();
                }
                activityB.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(f17571e)));
            } catch (Exception unused) {
            }
        }
    }

    public String toString() {
        return f17570b;
    }
}
