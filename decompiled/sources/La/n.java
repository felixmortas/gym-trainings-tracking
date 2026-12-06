package La;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;
import p012ab.B;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Logger f4578n = Logger.getLogger(n.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private B.a f4579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f4581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f4582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f4583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f4584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Supplier f4585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Ia.e f4586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Za.f f4587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Supplier f4588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Ya.h f4589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private p109ha.a f4590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ExecutorService f4591m;

    public n(B.a aVar, String str) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f4581c = timeUnit.toNanos(10L);
        this.f4582d = timeUnit.toNanos(10L);
        this.f4583e = false;
        this.f4584f = new HashMap();
        this.f4585g = new Supplier() { // from class: La.h
            @Override // java.util.function.Supplier
            public final Object get() {
                return Collections.EMPTY_MAP;
            }
        };
        this.f4586h = new Ia.e();
        this.f4587i = Za.f.c();
        this.f4588j = new Supplier() { // from class: La.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return W9.b.b();
            }
        };
        this.f4589k = Ya.h.LEGACY;
        this.f4590l = p109ha.a.b(n.class.getClassLoader());
        this.f4579a = aVar;
        this.f4580b = str;
    }

    public static /* synthetic */ Map a(n nVar) {
        nVar.getClass();
        final HashMap map = new HashMap();
        Map map2 = (Map) nVar.f4585g.get();
        if (map2 != null) {
            map2.forEach(new BiConsumer() { // from class: La.k
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    map.put((String) obj, Collections.singletonList((String) obj2));
                }
            });
        }
        nVar.f4584f.forEach(new BiConsumer() { // from class: La.l
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                map.merge((String) obj, Collections.singletonList((String) obj2), new BiFunction() { // from class: La.m
                    @Override // java.util.function.BiFunction
                    public final Object apply(Object obj3, Object obj4) {
                        return n.f((List) obj3, (List) obj4);
                    }
                });
            }
        });
        return map;
    }

    public static /* synthetic */ List f(List list, List list2) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.addAll(list2);
        return arrayList;
    }

    private q i() {
        HashMap map = new HashMap();
        for (q qVar : this.f4590l.a(q.class)) {
            map.put(qVar.getClass().getName(), qVar);
        }
        if (map.isEmpty()) {
            throw new IllegalStateException("No HttpSenderProvider found on classpath. Please add dependency on opentelemetry-exporter-sender-okhttp or opentelemetry-exporter-sender-jdk");
        }
        if (map.size() == 1) {
            return (q) map.values().stream().findFirst().get();
        }
        String strD = p053da.g.d("io.opentelemetry.exporter.internal.http.HttpSenderProvider", "");
        if (strD.isEmpty()) {
            f4578n.log(Level.WARNING, "Multiple HttpSenderProvider found. Please include only one, or specify preference setting io.opentelemetry.exporter.internal.http.HttpSenderProvider to the FQCN of the preferred provider.");
            return (q) map.values().stream().findFirst().get();
        }
        if (map.containsKey(strD)) {
            return (q) map.get(strD);
        }
        throw new IllegalStateException("No HttpSenderProvider matched configured io.opentelemetry.exporter.internal.http.HttpSenderProvider: " + strD);
    }

    public n g(String str, String str2) {
        this.f4584f.put(str, str2);
        return this;
    }

    public d h() {
        Supplier supplier = new Supplier() { // from class: La.j
            @Override // java.util.function.Supplier
            public final Object get() {
                return n.a(this.f4575a);
            }
        };
        boolean zStartsWith = this.f4580b.startsWith("http://");
        q qVarI = i();
        String str = this.f4580b;
        boolean z10 = this.f4583e;
        o oVarA = qVarI.a(p.a(str, null, z10, z10 ? "application/json" : "application/x-protobuf", this.f4581c, this.f4582d, supplier, null, this.f4587i, zStartsWith ? null : this.f4586h.a(), zStartsWith ? null : this.f4586h.b(), this.f4591m));
        f4578n.log(Level.FINE, "Using HttpSender: " + oVarA.getClass().getName());
        return new d(p012ab.d.a(this.f4579a), oVarA, this.f4588j, this.f4589k, this.f4580b);
    }

    public n j(String str) {
        this.f4580b = Ia.a.a(str).toString();
        return this;
    }

    public n k(long j10, TimeUnit timeUnit) {
        this.f4581c = j10 == 0 ? Long.MAX_VALUE : timeUnit.toNanos(j10);
        return this;
    }

    public String l(boolean z10) {
        StringJoiner stringJoiner = z10 ? new StringJoiner(", ", "HttpExporterBuilder{", "}") : new StringJoiner(", ");
        stringJoiner.add("endpoint=" + this.f4580b);
        stringJoiner.add("timeoutNanos=" + this.f4581c);
        stringJoiner.add("proxyOptions=" + ((Object) null));
        stringJoiner.add("compressorEncoding=" + ((String) Optional.ofNullable(null).map(new Function() { // from class: La.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
        }).orElse(null)));
        stringJoiner.add("connectTimeoutNanos=" + this.f4582d);
        stringJoiner.add("exportAsJson=" + this.f4583e);
        final StringJoiner stringJoiner2 = new StringJoiner(", ", "Headers{", "}");
        this.f4584f.forEach(new BiConsumer() { // from class: La.f
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                stringJoiner2.add(((String) obj) + "=OBFUSCATED");
            }
        });
        Map map = (Map) this.f4585g.get();
        if (map != null) {
            map.forEach(new BiConsumer() { // from class: La.g
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    stringJoiner2.add(((String) obj) + "=OBFUSCATED");
                }
            });
        }
        stringJoiner.add("headers=" + stringJoiner2);
        if (this.f4587i != null) {
            stringJoiner.add("retryPolicy=" + this.f4587i);
        }
        stringJoiner.add("componentLoader=" + this.f4590l);
        if (this.f4591m != null) {
            stringJoiner.add("executorService=" + this.f4591m);
        }
        stringJoiner.add("exporterType=" + this.f4579a);
        stringJoiner.add("internalTelemetrySchemaVersion=" + this.f4589k);
        return stringJoiner.toString();
    }

    public String toString() {
        return l(true);
    }
}
