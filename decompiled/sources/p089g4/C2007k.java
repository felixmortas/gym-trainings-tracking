package p089g4;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import p061e4.j;
import p061e4.t;
import p182n4.E;
import p207p3.d;
import p285v3.g;
import p285v3.n;
import p293vb.k;
import p306wb.L;
import p324y3.i;
import p324y3.l;

/* JADX INFO: renamed from: g4.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2007k implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2013q f28452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f28453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2012p f28454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f28455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f28456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f28457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f28458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f28459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Lazy f28460i;

    /* JADX INFO: renamed from: g4.k$a */
    public static final class a implements InterfaceC1999c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Lazy f28461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lazy f28462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Lazy f28463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Lazy f28464d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Lazy f28465e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final Lazy f28466f;

        a(final C2007k c2007k) {
            p293vb.n nVar = p293vb.n.SYNCHRONIZED;
            this.f28461a = k.b(nVar, new Function0() { // from class: g4.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C2007k.a.p(c2007k);
                }
            });
            this.f28462b = k.b(nVar, new Function0() { // from class: g4.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C2007k.a.o(this.f28443a, c2007k);
                }
            });
            this.f28463c = k.b(nVar, new Function0() { // from class: g4.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C2007k.a.r(c2007k);
                }
            });
            this.f28464d = k.b(nVar, new Function0() { // from class: g4.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C2007k.a.q(this.f28446a, c2007k);
                }
            });
            this.f28465e = k.b(nVar, new Function0() { // from class: g4.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C2007k.a.k(c2007k, this);
                }
            });
            this.f28466f = k.b(nVar, new Function0() { // from class: g4.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C2007k.a.j(this.f28450a, c2007k);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final g j(a this$0, C2007k this$1) {
            q.g(this$0, "this$0");
            q.g(this$1, "this$1");
            Map mapL = this$0.l();
            LinkedHashMap linkedHashMap = new LinkedHashMap(L.e(mapL.size()));
            for (Map.Entry entry : mapL.entrySet()) {
                Object key = entry.getKey();
                p207p3.k kVar = (p207p3.k) entry.getValue();
                i iVarG = this$1.f28453b.g(this$1.f28456e);
                q.f(iVarG, "getPooledByteBufferFactory(...)");
                l lVarH = this$1.f28453b.h();
                q.f(lVarH, "getPooledByteStreams(...)");
                Executor executorF = this$1.f28454c.f();
                q.f(executorF, "forLocalStorageRead(...)");
                Executor executorB = this$1.f28454c.b();
                q.f(executorB, "forLocalStorageWrite(...)");
                linkedHashMap.put(key, new j(kVar, iVarG, lVarH, executorF, executorB, this$1.f28455d));
            }
            return g.a(linkedHashMap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map k(C2007k this$0, a this$1) {
            q.g(this$0, "this$0");
            q.g(this$1, "this$1");
            Map map = this$0.f28459h;
            if (map == null) {
                return L.h();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(L.e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), this$0.f28452a.a((d) entry.getValue()));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j o(a this$0, C2007k this$1) {
            q.g(this$0, "this$0");
            q.g(this$1, "this$1");
            p207p3.k kVarM = this$0.m();
            i iVarG = this$1.f28453b.g(this$1.f28456e);
            q.f(iVarG, "getPooledByteBufferFactory(...)");
            l lVarH = this$1.f28453b.h();
            q.f(lVarH, "getPooledByteStreams(...)");
            Executor executorF = this$1.f28454c.f();
            q.f(executorF, "forLocalStorageRead(...)");
            Executor executorB = this$1.f28454c.b();
            q.f(executorB, "forLocalStorageWrite(...)");
            return new j(kVarM, iVarG, lVarH, executorF, executorB, this$1.f28455d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p207p3.k p(C2007k this$0) {
            q.g(this$0, "this$0");
            return this$0.f28452a.a(this$0.f28457f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j q(a this$0, C2007k this$1) {
            q.g(this$0, "this$0");
            q.g(this$1, "this$1");
            p207p3.k kVarN = this$0.n();
            i iVarG = this$1.f28453b.g(this$1.f28456e);
            q.f(iVarG, "getPooledByteBufferFactory(...)");
            l lVarH = this$1.f28453b.h();
            q.f(lVarH, "getPooledByteStreams(...)");
            Executor executorF = this$1.f28454c.f();
            q.f(executorF, "forLocalStorageRead(...)");
            Executor executorB = this$1.f28454c.b();
            q.f(executorB, "forLocalStorageWrite(...)");
            return new j(kVarN, iVarG, lVarH, executorF, executorB, this$1.f28455d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p207p3.k r(C2007k this$0) {
            q.g(this$0, "this$0");
            return this$0.f28452a.a(this$0.f28458g);
        }

        @Override // p089g4.InterfaceC1999c
        public j a() {
            return (j) this.f28464d.getValue();
        }

        @Override // p089g4.InterfaceC1999c
        public j b() {
            return (j) this.f28462b.getValue();
        }

        @Override // p089g4.InterfaceC1999c
        public g c() {
            Object value = this.f28466f.getValue();
            q.f(value, "getValue(...)");
            return (g) value;
        }

        public Map l() {
            return (Map) this.f28465e.getValue();
        }

        public p207p3.k m() {
            return (p207p3.k) this.f28461a.getValue();
        }

        public p207p3.k n() {
            return (p207p3.k) this.f28463c.getValue();
        }
    }

    public C2007k(InterfaceC2013q fileCacheFactory, E poolFactory, InterfaceC2012p executorSupplier, t imageCacheStatsTracker, int i10, d mainDiskCacheConfig, d smallImageDiskCacheConfig, Map map) {
        q.g(fileCacheFactory, "fileCacheFactory");
        q.g(poolFactory, "poolFactory");
        q.g(executorSupplier, "executorSupplier");
        q.g(imageCacheStatsTracker, "imageCacheStatsTracker");
        q.g(mainDiskCacheConfig, "mainDiskCacheConfig");
        q.g(smallImageDiskCacheConfig, "smallImageDiskCacheConfig");
        this.f28452a = fileCacheFactory;
        this.f28453b = poolFactory;
        this.f28454c = executorSupplier;
        this.f28455d = imageCacheStatsTracker;
        this.f28456e = i10;
        this.f28457f = mainDiskCacheConfig;
        this.f28458g = smallImageDiskCacheConfig;
        this.f28459h = map;
        this.f28460i = k.b(p293vb.n.SYNCHRONIZED, new Function0() { // from class: g4.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2007k.j(this.f28441a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a j(C2007k this$0) {
        q.g(this$0, "this$0");
        return new a(this$0);
    }

    private final InterfaceC1999c l() {
        return (InterfaceC1999c) this.f28460i.getValue();
    }

    @Override // p285v3.n
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public InterfaceC1999c get() {
        return l();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2007k(InterfaceC2013q fileCacheFactory, InterfaceC2017v config) {
        this(fileCacheFactory, config.t(), config.H(), config.B(), config.u(), config.d(), config.j(), config.i());
        q.g(fileCacheFactory, "fileCacheFactory");
        q.g(config, "config");
    }
}
