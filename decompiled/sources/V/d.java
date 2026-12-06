package V;

import Cc.AbstractC0721l;
import Cc.N;
import T.n;
import T.w;
import T.x;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f8549f = new b(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f8550g = new LinkedHashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final h f8551h = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0721l f8552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final V.c f8553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function2 f8554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function0 f8555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Lazy f8556e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8557a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n invoke(N path, AbstractC0721l abstractC0721l) {
            q.g(path, "path");
            q.g(abstractC0721l, "<anonymous parameter 1>");
            return f.a(path);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Set a() {
            return d.f8550g;
        }

        public final h b() {
            return d.f8551h;
        }

        private b() {
        }
    }

    static final class c extends r implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final N invoke() {
            N n10 = (N) d.this.f8555d.invoke();
            boolean zF = n10.f();
            d dVar = d.this;
            if (zF) {
                return n10.i();
            }
            throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + dVar.f8555d + ", instead got " + n10).toString());
        }
    }

    /* JADX INFO: renamed from: V.d$d, reason: collision with other inner class name */
    static final class C0173d extends r implements Function0 {
        C0173d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m1invoke();
            return H.f36859a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m1invoke() {
            b bVar = d.f8549f;
            h hVarB = bVar.b();
            d dVar = d.this;
            synchronized (hVarB) {
                bVar.a().remove(dVar.f().toString());
                H h10 = H.f36859a;
            }
        }
    }

    public d(AbstractC0721l fileSystem, V.c serializer, Function2 coordinatorProducer, Function0 producePath) {
        q.g(fileSystem, "fileSystem");
        q.g(serializer, "serializer");
        q.g(coordinatorProducer, "coordinatorProducer");
        q.g(producePath, "producePath");
        this.f8552a = fileSystem;
        this.f8553b = serializer;
        this.f8554c = coordinatorProducer;
        this.f8555d = producePath;
        this.f8556e = k.a(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final N f() {
        return (N) this.f8556e.getValue();
    }

    @Override // T.w
    public x a() {
        String string = f().toString();
        synchronized (f8551h) {
            Set set = f8550g;
            if (set.contains(string)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + string + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            set.add(string);
        }
        return new e(this.f8552a, f(), this.f8553b, (n) this.f8554c.invoke(f(), this.f8552a), new C0173d());
    }

    public /* synthetic */ d(AbstractC0721l abstractC0721l, V.c cVar, Function2 function2, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0721l, cVar, (i10 & 4) != 0 ? a.f8557a : function2, function0);
    }
}
