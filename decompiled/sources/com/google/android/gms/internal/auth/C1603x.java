package com.google.android.gms.internal.auth;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1603x implements InterfaceC1597u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static C1603x f21353c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f21354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentObserver f21355b;

    private C1603x() {
        this.f21354a = null;
        this.f21355b = null;
    }

    static C1603x b(Context context) {
        C1603x c1603x;
        synchronized (C1603x.class) {
            try {
                if (f21353c == null) {
                    f21353c = androidx.core.content.g.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C1603x(context) : new C1603x();
                }
                c1603x = f21353c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1603x;
    }

    static synchronized void e() {
        Context context;
        try {
            C1603x c1603x = f21353c;
            if (c1603x != null && (context = c1603x.f21354a) != null && c1603x.f21355b != null) {
                context.getContentResolver().unregisterContentObserver(f21353c.f21355b);
            }
            f21353c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1597u
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.f21354a;
        if (context != null && !AbstractC1574m.a(context)) {
            try {
                return (String) AbstractC1591s.a(new InterfaceC1594t() { // from class: com.google.android.gms.internal.auth.v
                    @Override // com.google.android.gms.internal.auth.InterfaceC1594t
                    public final Object a() {
                        return this.f21351a.d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e10) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e10);
            }
        }
        return null;
    }

    final /* synthetic */ String d(String str) {
        return AbstractC1571l.a(this.f21354a.getContentResolver(), str, null);
    }

    private C1603x(Context context) {
        this.f21354a = context;
        C1601w c1601w = new C1601w(this, null);
        this.f21355b = c1601w;
        context.getContentResolver().registerContentObserver(AbstractC1571l.f21295a, true, c1601w);
    }
}
