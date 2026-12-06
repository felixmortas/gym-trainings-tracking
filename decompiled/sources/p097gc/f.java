package p097gc;

import ic.AbstractC2040c0;
import ic.InterfaceC2050l;
import ic.Z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.k;
import p293vb.w;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;
import p306wb.F;
import p306wb.L;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements e, InterfaceC2050l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f28814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f28815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f28816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f28817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f28818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e[] f28819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List[] f28820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean[] f28821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f28822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final e[] f28823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Lazy f28824l;

    static final class a extends r implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            f fVar = f.this;
            return Integer.valueOf(AbstractC2040c0.a(fVar, fVar.f28823k));
        }
    }

    static final class b extends r implements Function1 {
        b() {
            super(1);
        }

        public final CharSequence a(int i10) {
            return f.this.f(i10) + ": " + f.this.h(i10).i();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    public f(String serialName, i kind, int i10, List typeParameters, p097gc.a builder) {
        q.g(serialName, "serialName");
        q.g(kind, "kind");
        q.g(typeParameters, "typeParameters");
        q.g(builder, "builder");
        this.f28813a = serialName;
        this.f28814b = kind;
        this.f28815c = i10;
        this.f28816d = builder.c();
        this.f28817e = AbstractC2399p.D0(builder.f());
        String[] strArr = (String[]) builder.f().toArray(new String[0]);
        this.f28818f = strArr;
        this.f28819g = Z.b(builder.e());
        this.f28820h = (List[]) builder.d().toArray(new List[0]);
        this.f28821i = AbstractC2399p.A0(builder.g());
        Iterable<F> iterableI0 = AbstractC2392i.i0(strArr);
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(iterableI0, 10));
        for (F f10 : iterableI0) {
            arrayList.add(w.a(f10.b(), Integer.valueOf(f10.a())));
        }
        this.f28822j = L.v(arrayList);
        this.f28823k = Z.b(typeParameters);
        this.f28824l = k.a(new a());
    }

    private final int l() {
        return ((Number) this.f28824l.getValue()).intValue();
    }

    @Override // ic.InterfaceC2050l
    public Set a() {
        return this.f28817e;
    }

    @Override // p097gc.e
    public boolean b() {
        return e.a.c(this);
    }

    @Override // p097gc.e
    public int c(String name) {
        q.g(name, "name");
        Integer num = (Integer) this.f28822j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p097gc.e
    public i d() {
        return this.f28814b;
    }

    @Override // p097gc.e
    public int e() {
        return this.f28815c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        e eVar = (e) obj;
        if (!q.b(i(), eVar.i()) || !Arrays.equals(this.f28823k, ((f) obj).f28823k) || e() != eVar.e()) {
            return false;
        }
        int iE = e();
        for (int i10 = 0; i10 < iE; i10++) {
            if (!q.b(h(i10).i(), eVar.h(i10).i()) || !q.b(h(i10).d(), eVar.h(i10).d())) {
                return false;
            }
        }
        return true;
    }

    @Override // p097gc.e
    public String f(int i10) {
        return this.f28818f[i10];
    }

    @Override // p097gc.e
    public List g(int i10) {
        return this.f28820h[i10];
    }

    @Override // p097gc.e
    public List getAnnotations() {
        return this.f28816d;
    }

    @Override // p097gc.e
    public e h(int i10) {
        return this.f28819g[i10];
    }

    public int hashCode() {
        return l();
    }

    @Override // p097gc.e
    public String i() {
        return this.f28813a;
    }

    @Override // p097gc.e
    public boolean isInline() {
        return e.a.b(this);
    }

    @Override // p097gc.e
    public boolean j(int i10) {
        return this.f28821i[i10];
    }

    public String toString() {
        return AbstractC2399p.k0(Ob.k.q(0, e()), ", ", i() + '(', ")", 0, null, new b(), 24, null);
    }
}
