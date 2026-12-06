package ic;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: ic.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2038b0 implements p097gc.e, InterfaceC2050l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f29698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f29699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f29701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List[] f29702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f29703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f29704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f29705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Lazy f29706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Lazy f29707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Lazy f29708l;

    /* JADX INFO: renamed from: ic.b0$a */
    static final class a extends kotlin.jvm.internal.r implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            C2038b0 c2038b0 = C2038b0.this;
            return Integer.valueOf(AbstractC2040c0.a(c2038b0, c2038b0.p()));
        }
    }

    /* JADX INFO: renamed from: ic.b0$b */
    static final class b extends kotlin.jvm.internal.r implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p069ec.b[] invoke() {
            p069ec.b[] bVarArrChildSerializers;
            C c10 = C2038b0.this.f29698b;
            return (c10 == null || (bVarArrChildSerializers = c10.childSerializers()) == null) ? AbstractC2042d0.f29713a : bVarArrChildSerializers;
        }
    }

    /* JADX INFO: renamed from: ic.b0$c */
    static final class c extends kotlin.jvm.internal.r implements Function1 {
        c() {
            super(1);
        }

        public final CharSequence a(int i10) {
            return C2038b0.this.f(i10) + ": " + C2038b0.this.h(i10).i();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Number) obj).intValue());
        }
    }

    /* JADX INFO: renamed from: ic.b0$d */
    static final class d extends kotlin.jvm.internal.r implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p097gc.e[] invoke() {
            ArrayList arrayList;
            p069ec.b[] bVarArrTypeParametersSerializers;
            C c10 = C2038b0.this.f29698b;
            if (c10 == null || (bVarArrTypeParametersSerializers = c10.typeParametersSerializers()) == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(bVarArrTypeParametersSerializers.length);
                for (p069ec.b bVar : bVarArrTypeParametersSerializers) {
                    arrayList.add(bVar.getDescriptor());
                }
            }
            return Z.b(arrayList);
        }
    }

    public C2038b0(String serialName, C c10, int i10) {
        kotlin.jvm.internal.q.g(serialName, "serialName");
        this.f29697a = serialName;
        this.f29698b = c10;
        this.f29699c = i10;
        this.f29700d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f29701e = strArr;
        int i12 = this.f29699c;
        this.f29702f = new List[i12];
        this.f29704h = new boolean[i12];
        this.f29705i = p306wb.L.h();
        p293vb.n nVar = p293vb.n.PUBLICATION;
        this.f29706j = p293vb.k.b(nVar, new b());
        this.f29707k = p293vb.k.b(nVar, new d());
        this.f29708l = p293vb.k.b(nVar, new a());
    }

    public static /* synthetic */ void m(C2038b0 c2038b0, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addElement");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        c2038b0.l(str, z10);
    }

    private final Map n() {
        HashMap map = new HashMap();
        int length = this.f29701e.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.f29701e[i10], Integer.valueOf(i10));
        }
        return map;
    }

    private final p069ec.b[] o() {
        return (p069ec.b[]) this.f29706j.getValue();
    }

    private final int q() {
        return ((Number) this.f29708l.getValue()).intValue();
    }

    @Override // ic.InterfaceC2050l
    public Set a() {
        return this.f29705i.keySet();
    }

    @Override // p097gc.e
    public boolean b() {
        return gc.e.a.c(this);
    }

    @Override // p097gc.e
    public int c(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        Integer num = (Integer) this.f29705i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // p097gc.e
    public p097gc.i d() {
        return gc.j.a.f28836a;
    }

    @Override // p097gc.e
    public final int e() {
        return this.f29699c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2038b0)) {
            return false;
        }
        p097gc.e eVar = (p097gc.e) obj;
        if (!kotlin.jvm.internal.q.b(i(), eVar.i()) || !Arrays.equals(p(), ((C2038b0) obj).p()) || e() != eVar.e()) {
            return false;
        }
        int iE = e();
        for (int i10 = 0; i10 < iE; i10++) {
            if (!kotlin.jvm.internal.q.b(h(i10).i(), eVar.h(i10).i()) || !kotlin.jvm.internal.q.b(h(i10).d(), eVar.h(i10).d())) {
                return false;
            }
        }
        return true;
    }

    @Override // p097gc.e
    public String f(int i10) {
        return this.f29701e[i10];
    }

    @Override // p097gc.e
    public List g(int i10) {
        List list = this.f29702f[i10];
        return list == null ? AbstractC2399p.k() : list;
    }

    @Override // p097gc.e
    public List getAnnotations() {
        List list = this.f29703g;
        return list == null ? AbstractC2399p.k() : list;
    }

    @Override // p097gc.e
    public p097gc.e h(int i10) {
        return o()[i10].getDescriptor();
    }

    public int hashCode() {
        return q();
    }

    @Override // p097gc.e
    public String i() {
        return this.f29697a;
    }

    @Override // p097gc.e
    public boolean isInline() {
        return gc.e.a.b(this);
    }

    @Override // p097gc.e
    public boolean j(int i10) {
        return this.f29704h[i10];
    }

    public final void l(String name, boolean z10) {
        kotlin.jvm.internal.q.g(name, "name");
        String[] strArr = this.f29701e;
        int i10 = this.f29700d + 1;
        this.f29700d = i10;
        strArr[i10] = name;
        this.f29704h[i10] = z10;
        this.f29702f[i10] = null;
        if (i10 == this.f29699c - 1) {
            this.f29705i = n();
        }
    }

    public final p097gc.e[] p() {
        return (p097gc.e[]) this.f29707k.getValue();
    }

    public final void r(Annotation annotation) {
        kotlin.jvm.internal.q.g(annotation, "annotation");
        List arrayList = this.f29702f[this.f29700d];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.f29702f[this.f29700d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public final void s(Annotation a10) {
        kotlin.jvm.internal.q.g(a10, "a");
        if (this.f29703g == null) {
            this.f29703g = new ArrayList(1);
        }
        List list = this.f29703g;
        kotlin.jvm.internal.q.d(list);
        list.add(a10);
    }

    public String toString() {
        return AbstractC2399p.k0(Ob.k.q(0, this.f29699c), ", ", i() + '(', ")", 0, null, new c(), 24, null);
    }

    public /* synthetic */ C2038b0(String str, C c10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : c10, i10);
    }
}
