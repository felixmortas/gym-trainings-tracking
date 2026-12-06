package p216q;

import android.content.ComponentName;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.List;
import p014b.a;
import p014b.b;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f34599a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f34600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f34601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ComponentName f34602d;

    e(b bVar, a aVar, ComponentName componentName) {
        this.f34600b = bVar;
        this.f34601c = aVar;
        this.f34602d = componentName;
    }

    IBinder a() {
        return this.f34601c.asBinder();
    }

    ComponentName b() {
        return this.f34602d;
    }

    public boolean c(Uri uri, Bundle bundle, List list) {
        try {
            return this.f34600b.Q(this.f34601c, uri, bundle, list);
        } catch (RemoteException unused) {
            return false;
        }
    }
}
