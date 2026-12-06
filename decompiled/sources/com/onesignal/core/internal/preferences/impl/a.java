package com.onesignal.core.internal.preferences.impl;

import L7.f;
import Tb.InterfaceC0956u0;
import android.content.SharedPreferences;
import com.onesignal.common.threading.c;
import com.onesignal.common.threading.d;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements W7.a, com.onesignal.core.internal.startup.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0413a f24123f = new C0413a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f24124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X7.a f24125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f24126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f24127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f24128e;

    /* JADX INFO: renamed from: com.onesignal.core.internal.preferences.impl.a$a, reason: collision with other inner class name */
    public static final class C0413a {
        public /* synthetic */ C0413a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0413a() {
        }
    }

    static final class b extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f24129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24130b;

        b(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return a.this.new b(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((b) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x00a6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:20:0x004d A[Catch: all -> 0x0015, TryCatch #1 {all -> 0x0015, blocks: (B:7:0x0011, B:17:0x0039, B:18:0x0047, B:20:0x004d, B:22:0x006a, B:24:0x0072, B:25:0x007c, B:26:0x0086, B:28:0x008e, B:29:0x0099, B:30:0x009d, B:54:0x0101, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:58:0x0109, B:67:0x012d, B:14:0x0022, B:31:0x009e, B:32:0x00a6, B:34:0x00ac, B:36:0x00ba, B:39:0x00c2, B:41:0x00c6, B:42:0x00d0, B:44:0x00d4, B:45:0x00de, B:47:0x00e2, B:48:0x00ec, B:50:0x00f0, B:52:0x00f8, B:53:0x00fc), top: B:73:0x0009, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0072 A[Catch: all -> 0x0015, TryCatch #1 {all -> 0x0015, blocks: (B:7:0x0011, B:17:0x0039, B:18:0x0047, B:20:0x004d, B:22:0x006a, B:24:0x0072, B:25:0x007c, B:26:0x0086, B:28:0x008e, B:29:0x0099, B:30:0x009d, B:54:0x0101, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:58:0x0109, B:67:0x012d, B:14:0x0022, B:31:0x009e, B:32:0x00a6, B:34:0x00ac, B:36:0x00ba, B:39:0x00c2, B:41:0x00c6, B:42:0x00d0, B:44:0x00d4, B:45:0x00de, B:47:0x00e2, B:48:0x00ec, B:50:0x00f0, B:52:0x00f8, B:53:0x00fc), top: B:73:0x0009, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x008e A[Catch: all -> 0x0015, TryCatch #1 {all -> 0x0015, blocks: (B:7:0x0011, B:17:0x0039, B:18:0x0047, B:20:0x004d, B:22:0x006a, B:24:0x0072, B:25:0x007c, B:26:0x0086, B:28:0x008e, B:29:0x0099, B:30:0x009d, B:54:0x0101, B:55:0x0102, B:56:0x0107, B:57:0x0108, B:58:0x0109, B:67:0x012d, B:14:0x0022, B:31:0x009e, B:32:0x00a6, B:34:0x00ac, B:36:0x00ba, B:39:0x00c2, B:41:0x00c6, B:42:0x00d0, B:44:0x00d4, B:45:0x00de, B:47:0x00e2, B:48:0x00ec, B:50:0x00f0, B:52:0x00f8, B:53:0x00fc), top: B:73:0x0009, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00ac A[Catch: all -> 0x00c0, TryCatch #0 {all -> 0x00c0, blocks: (B:31:0x009e, B:32:0x00a6, B:34:0x00ac, B:36:0x00ba, B:39:0x00c2, B:41:0x00c6, B:42:0x00d0, B:44:0x00d4, B:45:0x00de, B:47:0x00e2, B:48:0x00ec, B:50:0x00f0, B:52:0x00f8, B:53:0x00fc), top: B:71:0x009e, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:75:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x012c A[EDGE_INSN: B:78:0x012c->B:66:0x012c BREAK  A[LOOP:0: B:17:0x0039->B:77:0x0039], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:? A[PHI: r5
          PHI (r5v2 long) = (r5v3 long), (r5v1 long), (r5v8 long), (r5v10 long) binds: [B:70:0x013e, B:68:0x013b, B:16:0x0027, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x0086 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x006a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:88:0x00c2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x00ba A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x00d0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x00c6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x00de A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x00d4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x00ec A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:95:0x00e2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:96:0x00f6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x00f0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:98:0x00f8 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x013b -> B:17:0x0039). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:97:0x00f0
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 327
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.preferences.impl.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public a(f _applicationService, X7.a _time) {
        q.g(_applicationService, "_applicationService");
        q.g(_time, "_time");
        this.f24124a = _applicationService;
        this.f24125b = _time;
        this.f24126c = L.k(w.a("OneSignal", new LinkedHashMap()), w.a("GTPlayerPurchases", new LinkedHashMap()));
        this.f24127d = new d();
    }

    private final InterfaceC0956u0 o() {
        return c.a(new b(null));
    }

    private final Object p(String str, String str2, Class cls, Object obj) throws Exception {
        if (!this.f24126c.containsKey(str)) {
            throw new Exception("Store not found: " + str);
        }
        Object obj2 = this.f24126c.get(str);
        q.d(obj2);
        Map map = (Map) obj2;
        synchronized (map) {
            Object obj3 = map.get(str2);
            if (obj3 == null && !map.containsKey(str2)) {
                H h10 = H.f36859a;
                SharedPreferences sharedPreferencesQ = q(str);
                if (sharedPreferencesQ != null) {
                    try {
                        if (q.b(cls, String.class)) {
                            return sharedPreferencesQ.getString(str2, (String) obj);
                        }
                        if (q.b(cls, Boolean.TYPE)) {
                            Boolean bool = (Boolean) obj;
                            return Boolean.valueOf(sharedPreferencesQ.getBoolean(str2, bool != null ? bool.booleanValue() : false));
                        }
                        if (q.b(cls, Integer.TYPE)) {
                            Integer num = (Integer) obj;
                            return Integer.valueOf(sharedPreferencesQ.getInt(str2, num != null ? num.intValue() : 0));
                        }
                        if (q.b(cls, Long.TYPE)) {
                            Long l10 = (Long) obj;
                            return Long.valueOf(sharedPreferencesQ.getLong(str2, l10 != null ? l10.longValue() : 0L));
                        }
                        if (q.b(cls, Set.class)) {
                            return sharedPreferencesQ.getStringSet(str2, (Set) obj);
                        }
                        return null;
                    } catch (Exception unused) {
                    }
                }
                if (q.b(cls, String.class)) {
                    return (String) obj;
                }
                if (q.b(cls, Boolean.TYPE)) {
                    Boolean bool2 = (Boolean) obj;
                    return Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                }
                if (q.b(cls, Integer.TYPE)) {
                    Integer num2 = (Integer) obj;
                    return Integer.valueOf(num2 != null ? num2.intValue() : 0);
                }
                if (q.b(cls, Long.TYPE)) {
                    Long l11 = (Long) obj;
                    return Long.valueOf(l11 != null ? l11.longValue() : 0L);
                }
                if (q.b(cls, Set.class)) {
                    return (Set) obj;
                }
                return null;
            }
            return obj3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized SharedPreferences q(String str) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = this.f24124a.g().getSharedPreferences(str, 0);
        } catch (Throwable unused) {
            sharedPreferences = null;
        }
        return sharedPreferences;
    }

    private final void r(String str, String str2, Object obj) throws Exception {
        if (!this.f24126c.containsKey(str)) {
            throw new Exception("Store not found: " + str);
        }
        Object obj2 = this.f24126c.get(str);
        q.d(obj2);
        Map map = (Map) obj2;
        synchronized (map) {
            map.put(str2, obj);
            H h10 = H.f36859a;
        }
        com.onesignal.debug.internal.logging.a.d("OneSignal: PreferencesService queued write for store=" + str + " key=" + str2, null, 2, null);
        this.f24127d.b();
    }

    @Override // W7.a
    public Set a(String store, String key, Set set) {
        q.g(store, "store");
        q.g(key, "key");
        return (Set) p(store, key, Set.class, set);
    }

    @Override // W7.a
    public Boolean b(String store, String key, Boolean bool) {
        q.g(store, "store");
        q.g(key, "key");
        return (Boolean) p(store, key, Boolean.TYPE, bool);
    }

    @Override // W7.a
    public String c(String store, String key, String str) {
        q.g(store, "store");
        q.g(key, "key");
        return (String) p(store, key, String.class, str);
    }

    @Override // W7.a
    public void d(String store, String key, Set set) throws Exception {
        q.g(store, "store");
        q.g(key, "key");
        r(store, key, set);
    }

    @Override // W7.a
    public void e(String store, String key, Long l10) throws Exception {
        q.g(store, "store");
        q.g(key, "key");
        r(store, key, l10);
    }

    @Override // W7.a
    public void f(String store, String key, String str) throws Exception {
        q.g(store, "store");
        q.g(key, "key");
        r(store, key, str);
    }

    @Override // W7.a
    public Long g(String store, String key, Long l10) {
        q.g(store, "store");
        q.g(key, "key");
        return (Long) p(store, key, Long.TYPE, l10);
    }

    @Override // W7.a
    public void h(String store, String key, Boolean bool) throws Exception {
        q.g(store, "store");
        q.g(key, "key");
        r(store, key, bool);
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        com.onesignal.debug.internal.logging.a.d("OneSignal: PreferencesService starting async write loop", null, 2, null);
        o();
    }
}
