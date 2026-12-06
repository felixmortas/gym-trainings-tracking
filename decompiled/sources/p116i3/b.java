package p116i3;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;
import p306wb.U;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f29494m = new a(null);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f29495n = L.j(w.a("embedding.weight", "embed.weight"), w.a("dense1.weight", "fc1.weight"), w.a("dense2.weight", "fc2.weight"), w.a("dense3.weight", "fc3.weight"), w.a("dense1.bias", "fc1.bias"), w.a("dense2.bias", "fc2.bias"), w.a("dense3.bias", "fc3.bias"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p116i3.a f29496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p116i3.a f29497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p116i3.a f29498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p116i3.a f29499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p116i3.a f29500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p116i3.a f29501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p116i3.a f29502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p116i3.a f29503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p116i3.a f29504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p116i3.a f29505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p116i3.a f29506k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f29507l;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map b(File file) {
            Map mapC = j.c(file);
            if (mapC == null) {
                return null;
            }
            HashMap map = new HashMap();
            Map mapA = b.a();
            for (Map.Entry entry : mapC.entrySet()) {
                String str = (String) entry.getKey();
                if (mapA.containsKey(entry.getKey()) && (str = (String) mapA.get(entry.getKey())) == null) {
                    return null;
                }
                map.put(str, entry.getValue());
            }
            return map;
        }

        public final b a(File file) {
            q.g(file, "file");
            Map mapB = b(file);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (mapB == null) {
                return null;
            }
            try {
                return new b(mapB, defaultConstructorMarker);
            } catch (Exception unused) {
                return null;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ b(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    public static final /* synthetic */ Map a() {
        if (A4.a.c(b.class)) {
            return null;
        }
        try {
            return f29495n;
        } catch (Throwable th) {
            A4.a.b(th, b.class);
            return null;
        }
    }

    public final p116i3.a b(p116i3.a dense, String[] texts, String task) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            q.g(dense, "dense");
            q.g(texts, "texts");
            q.g(task, "task");
            p116i3.a aVarC = i.c(i.e(texts, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, this.f29496a), this.f29497b);
            i.a(aVarC, this.f29500e);
            i.i(aVarC);
            p116i3.a aVarC2 = i.c(aVarC, this.f29498c);
            i.a(aVarC2, this.f29501f);
            i.i(aVarC2);
            p116i3.a aVarG = i.g(aVarC2, 2);
            p116i3.a aVarC3 = i.c(aVarG, this.f29499d);
            i.a(aVarC3, this.f29502g);
            i.i(aVarC3);
            p116i3.a aVarG2 = i.g(aVarC, aVarC.b(1));
            p116i3.a aVarG3 = i.g(aVarG, aVarG.b(1));
            p116i3.a aVarG4 = i.g(aVarC3, aVarC3.b(1));
            i.f(aVarG2, 1);
            i.f(aVarG3, 1);
            i.f(aVarG4, 1);
            p116i3.a aVarD = i.d(i.b(new p116i3.a[]{aVarG2, aVarG3, aVarG4, dense}), this.f29503h, this.f29505j);
            i.i(aVarD);
            p116i3.a aVarD2 = i.d(aVarD, this.f29504i, this.f29506k);
            i.i(aVarD2);
            p116i3.a aVar = (p116i3.a) this.f29507l.get(task + ".weight");
            p116i3.a aVar2 = (p116i3.a) this.f29507l.get(task + ".bias");
            if (aVar != null && aVar2 != null) {
                p116i3.a aVarD3 = i.d(aVarD2, aVar, aVar2);
                i.j(aVarD3);
                return aVarD3;
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private b(Map map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29496a = (p116i3.a) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29497b = i.l((p116i3.a) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29498c = i.l((p116i3.a) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29499d = i.l((p116i3.a) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29500e = (p116i3.a) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29501f = (p116i3.a) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29502g = (p116i3.a) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29503h = i.k((p116i3.a) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29504i = i.k((p116i3.a) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29505j = (p116i3.a) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f29506k = (p116i3.a) obj11;
        this.f29507l = new HashMap();
        for (String str : U.i(f.a.MTML_INTEGRITY_DETECT.b(), f.a.MTML_APP_EVENT_PREDICTION.b())) {
            String str2 = str + ".weight";
            String str3 = str + ".bias";
            p116i3.a aVar = (p116i3.a) map.get(str2);
            p116i3.a aVar2 = (p116i3.a) map.get(str3);
            if (aVar != null) {
                this.f29507l.put(str2, i.k(aVar));
            }
            if (aVar2 != null) {
                this.f29507l.put(str3, aVar2);
            }
        }
    }
}
