package p216q;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p014b.b f34586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ComponentName f34587b;

    b(p014b.b bVar, ComponentName componentName) {
        this.f34586a = bVar;
        this.f34587b = componentName;
    }

    public static boolean a(Context context, String str, d dVar) {
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        return context.bindService(intent, dVar, 33);
    }

    public static boolean b(Context context, String str) {
        if (str == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            return a(applicationContext, str, new a(applicationContext));
        } catch (SecurityException unused) {
            return false;
        }
    }

    public e c(p216q.a aVar) {
        BinderC0609b binderC0609b = new BinderC0609b(aVar);
        try {
            if (this.f34586a.W(binderC0609b)) {
                return new e(this.f34586a, binderC0609b, this.f34587b);
            }
            return null;
        } catch (RemoteException unused) {
            return null;
        }
    }

    public boolean d(long j10) {
        try {
            return this.f34586a.U(j10);
        } catch (RemoteException unused) {
            return false;
        }
    }

    static class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f34588a;

        a(Context context) {
            this.f34588a = context;
        }

        @Override // p216q.d
        public final void a(ComponentName componentName, b bVar) {
            bVar.d(0L);
            this.f34588a.unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: q.b$b, reason: collision with other inner class name */
    class BinderC0609b extends p014b.a.AbstractBinderC0296a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f34589a = new Handler(Looper.getMainLooper());

        BinderC0609b(p216q.a aVar) {
        }

        @Override // p014b.a
        public void f0(Bundle bundle) {
        }

        @Override // p014b.a
        public void Z(int i10, Bundle bundle) {
        }

        @Override // p014b.a
        public void d0(String str, Bundle bundle) {
        }

        @Override // p014b.a
        public void z(String str, Bundle bundle) {
        }

        @Override // p014b.a
        public void h0(int i10, Uri uri, boolean z10, Bundle bundle) {
        }
    }
}
