package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1586q implements InterfaceC1597u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f21328h = new p242s.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f21329i = {SubscriberAttributeKt.JSON_NAME_KEY, "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f21330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f21331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f21332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentObserver f21333d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f21334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Map f21335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f21336g;

    private C1586q(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C1583p c1583p = new C1583p(this, null);
        this.f21333d = c1583p;
        this.f21334e = new Object();
        this.f21336g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f21330a = contentResolver;
        this.f21331b = uri;
        this.f21332c = runnable;
        contentResolver.registerContentObserver(uri, false, c1583p);
    }

    public static C1586q b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C1586q c1586q;
        synchronized (C1586q.class) {
            Map map = f21328h;
            c1586q = (C1586q) map.get(uri);
            if (c1586q == null) {
                try {
                    C1586q c1586q2 = new C1586q(contentResolver, uri, runnable);
                    try {
                        map.put(uri, c1586q2);
                    } catch (SecurityException unused) {
                    }
                    c1586q = c1586q2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c1586q;
    }

    static synchronized void d() {
        try {
            for (C1586q c1586q : f21328h.values()) {
                c1586q.f21330a.unregisterContentObserver(c1586q.f21333d);
            }
            f21328h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // com.google.android.gms.internal.auth.InterfaceC1597u
    public final /* bridge */ /* synthetic */ Object a(String str) {
        ?? r10;
        Map map;
        Map map2 = this.f21335f;
        Map map3 = map2;
        if (map2 == null) {
            synchronized (this.f21334e) {
                Map map4 = this.f21335f;
                r10 = map4;
                if (map4 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) AbstractC1591s.a(new InterfaceC1594t() { // from class: com.google.android.gms.internal.auth.o
                                @Override // com.google.android.gms.internal.auth.InterfaceC1594t
                                public final Object a() {
                                    return this.f21317a.c();
                                }
                            });
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map = null;
                        }
                        this.f21335f = map;
                        threadPolicyAllowThreadDiskReads = map;
                        r10 = threadPolicyAllowThreadDiskReads;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                        throw th;
                    }
                }
            }
            map3 = r10;
        }
        if (map3 == 0) {
            map3 = Collections.EMPTY_MAP;
        }
        return (String) map3.get(str);
    }

    final /* synthetic */ Map c() {
        Cursor cursorQuery = this.f21330a.query(this.f21331b, f21329i, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            Map aVar = count <= 256 ? new p242s.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void e() {
        synchronized (this.f21334e) {
            this.f21335f = null;
            M.d();
        }
        synchronized (this) {
            try {
                Iterator it = this.f21336g.iterator();
                if (it.hasNext()) {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
