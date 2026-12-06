package V2;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p286v4.C2299b;

/* JADX INFO: renamed from: V2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1002f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f8672a = new HashMap();

    private final synchronized V e(C0997a c0997a) {
        Context contextM;
        C2299b c2299bE;
        V v10 = (V) this.f8672a.get(c0997a);
        if (v10 == null && (c2299bE = C2299b.f36532f.e((contextM = com.facebook.M.m()))) != null) {
            v10 = new V(c2299bE, C1012p.f8694b.d(contextM));
        }
        if (v10 == null) {
            return null;
        }
        this.f8672a.put(c0997a, v10);
        return v10;
    }

    public final synchronized void a(C0997a accessTokenAppIdPair, C1001e appEvent) {
        kotlin.jvm.internal.q.g(accessTokenAppIdPair, "accessTokenAppIdPair");
        kotlin.jvm.internal.q.g(appEvent, "appEvent");
        V vE = e(accessTokenAppIdPair);
        if (vE != null) {
            vE.a(appEvent);
        }
    }

    public final synchronized void b(U u10) {
        if (u10 == null) {
            return;
        }
        for (Map.Entry entry : u10.b()) {
            V vE = e((C0997a) entry.getKey());
            if (vE != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    vE.a((C1001e) it.next());
                }
            }
        }
    }

    public final synchronized V c(C0997a accessTokenAppIdPair) {
        kotlin.jvm.internal.q.g(accessTokenAppIdPair, "accessTokenAppIdPair");
        return (V) this.f8672a.get(accessTokenAppIdPair);
    }

    public final synchronized int d() {
        int iC;
        Iterator it = this.f8672a.values().iterator();
        iC = 0;
        while (it.hasNext()) {
            iC += ((V) it.next()).c();
        }
        return iC;
    }

    public final synchronized Set f() {
        Set setKeySet;
        setKeySet = this.f8672a.keySet();
        kotlin.jvm.internal.q.f(setKeySet, "stateMap.keys");
        return setKeySet;
    }
}
