package com.onesignal.notifications.internal.badges.impl;

import D8.e;
import L7.f;
import O7.c;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p303w8.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0449a f25029f = new C0449a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E8.a f25031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f25032c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f25033d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25034e;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.badges.impl.a$a, reason: collision with other inner class name */
    public static final class C0449a {
        public /* synthetic */ C0449a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0449a() {
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ H f25035a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(H h10) {
            super(1);
            this.f25035a = h10;
        }

        public final void a(O7.a it) {
            q.g(it, "it");
            this.f25035a.f30992a = it.getCount();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((O7.a) obj);
            return p293vb.H.f36859a;
        }
    }

    public /* synthetic */ a(f fVar, E8.a aVar, c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, aVar, cVar, i10);
    }

    private final boolean b() {
        int i10 = this.f25034e;
        if (i10 != -1) {
            return i10 == 1;
        }
        try {
            ApplicationInfo applicationInfo = this.f25030a.g().getPackageManager().getApplicationInfo(this.f25030a.g().getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
            q.f(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                this.f25034e = !q.b("DISABLE", bundle.getString("com.onesignal.BadgeCount")) ? 1 : 0;
            } else {
                this.f25034e = 1;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            this.f25034e = 0;
            com.onesignal.debug.internal.logging.a.e("Error reading meta-data tag 'com.onesignal.BadgeCount'. Disabling badge setting.", e10);
        }
        return this.f25034e == 1;
    }

    private final boolean c() {
        return b() && e.b(e.f1614a, this.f25030a.g(), null, 2, null);
    }

    private final void d() {
        H h10 = new H();
        O7.b.a.a(this.f25032c.a(), "notification", null, this.f25031b.a().toString(), null, null, null, null, String.valueOf(I8.a.C0079a.f3603a.a()), new b(h10), 122, null);
        a(h10.f30992a);
    }

    private final void e() {
        int i10 = 0;
        for (StatusBarNotification statusBarNotification : e.f1614a.f(this.f25030a.g())) {
            if (!e.f1614a.m(statusBarNotification)) {
                i10++;
            }
        }
        a(i10);
    }

    @Override // p303w8.a
    public void a(int i10) {
        if (b() && this.f25033d < 26) {
            try {
                p316x8.c.a(this.f25030a.g(), i10);
            } catch (p316x8.b unused) {
            }
        }
    }

    @Override // p303w8.a
    public void update() {
        int i10;
        if (c() && (i10 = this.f25033d) < 26) {
            if (i10 >= 23) {
                e();
            } else {
                d();
            }
        }
    }

    private a(f fVar, E8.a aVar, c cVar, int i10) {
        this.f25030a = fVar;
        this.f25031b = aVar;
        this.f25032c = cVar;
        this.f25033d = i10;
        this.f25034e = -1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(f applicationService, E8.a queryHelper, c databaseProvider) {
        this(applicationService, queryHelper, databaseProvider, Build.VERSION.SDK_INT);
        q.g(applicationService, "applicationService");
        q.g(queryHelper, "queryHelper");
        q.g(databaseProvider, "databaseProvider");
    }
}
