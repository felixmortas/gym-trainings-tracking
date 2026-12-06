package com.android.billingclient.api;

import android.app.Activity;
import android.content.Context;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import p167m2.C2213a;
import p167m2.C2218f;
import p167m2.C2220h;
import p167m2.InterfaceC2214b;
import p167m2.InterfaceC2216d;
import p167m2.InterfaceC2217e;
import p167m2.InterfaceC2219g;
import p167m2.InterfaceC2221i;
import p167m2.InterfaceC2223k;

/* JADX INFO: renamed from: com.android.billingclient.api.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1328a {

    /* JADX INFO: renamed from: com.android.billingclient.api.a$a, reason: collision with other inner class name */
    public static final class C0337a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile C1334g f18561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Context f18562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private volatile p167m2.m f18563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile boolean f18564d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private volatile boolean f18565e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f18566f;

        /* synthetic */ C0337a(Context context, p167m2.K k10) {
            this.f18562b = context;
        }

        private final boolean d() {
            try {
                Context context = this.f18562b;
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH).metaData.getBoolean("com.google.android.play.billingclient.enableBillingOverridesTesting", false);
            } catch (Exception e10) {
                com.google.android.gms.internal.play_billing.V.n("BillingClient", "Unable to retrieve metadata value for enableBillingOverridesTesting.", e10);
                return false;
            }
        }

        public AbstractC1328a a() {
            Context context = this.f18562b;
            if (context == null) {
                throw new IllegalArgumentException("Please provide a valid Context.");
            }
            if (this.f18563c == null) {
                if (this.f18564d || this.f18565e) {
                    return d() ? new T(null, context, null, null, this) : new C1329b(null, context, null, null, this);
                }
                throw new IllegalArgumentException("Please provide a valid listener for purchases updates.");
            }
            if (this.f18561a == null || !this.f18561a.a()) {
                throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
            }
            if (this.f18563c == null) {
                C1334g c1334g = this.f18561a;
                return d() ? new T(null, c1334g, context, null, null, null, this) : new C1329b(null, c1334g, context, null, null, null, this);
            }
            C1334g c1334g2 = this.f18561a;
            p167m2.m mVar = this.f18563c;
            return d() ? new T(null, c1334g2, context, mVar, null, null, null, this) : new C1329b(null, c1334g2, context, mVar, null, null, null, this);
        }

        public C0337a b(C1334g c1334g) {
            this.f18561a = c1334g;
            return this;
        }

        public C0337a c(p167m2.m mVar) {
            this.f18563c = mVar;
            return this;
        }
    }

    public static C0337a h(Context context) {
        return new C0337a(context, null);
    }

    public abstract void a(C2213a c2213a, InterfaceC2214b interfaceC2214b);

    public abstract void b(C2218f c2218f, InterfaceC2219g interfaceC2219g);

    public abstract void c();

    public abstract void d(C2220h c2220h, InterfaceC2217e interfaceC2217e);

    public abstract C1332e e(String str);

    public abstract boolean f();

    public abstract C1332e g(Activity activity, C1331d c1331d);

    public abstract void i(C1336i c1336i, InterfaceC2223k interfaceC2223k);

    public abstract void j(p167m2.o oVar, p167m2.l lVar);

    public abstract C1332e k(Activity activity, C1333f c1333f, InterfaceC2221i interfaceC2221i);

    public abstract void l(InterfaceC2216d interfaceC2216d);
}
