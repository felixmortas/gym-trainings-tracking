package U6;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: U6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0994c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f8417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f8418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f8420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g f8421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f8422g;

    public static /* synthetic */ Object a(Object obj, InterfaceC0995d interfaceC0995d) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, InterfaceC0995d interfaceC0995d) {
        return obj;
    }

    public static b c(D d10) {
        return new b(d10, new D[0]);
    }

    public static b d(D d10, D... dArr) {
        return new b(d10, dArr);
    }

    public static b e(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b f(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static C0994c l(final Object obj, Class cls) {
        return m(cls).e(new g() { // from class: U6.a
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return C0994c.b(obj, interfaceC0995d);
            }
        }).d();
    }

    public static b m(Class cls) {
        return e(cls).f();
    }

    public static C0994c q(final Object obj, Class cls, Class... clsArr) {
        return f(cls, clsArr).e(new g() { // from class: U6.b
            @Override // U6.g
            public final Object a(InterfaceC0995d interfaceC0995d) {
                return C0994c.a(obj, interfaceC0995d);
            }
        }).d();
    }

    public Set g() {
        return this.f8418c;
    }

    public g h() {
        return this.f8421f;
    }

    public String i() {
        return this.f8416a;
    }

    public Set j() {
        return this.f8417b;
    }

    public Set k() {
        return this.f8422g;
    }

    public boolean n() {
        return this.f8419d == 1;
    }

    public boolean o() {
        return this.f8419d == 2;
    }

    public boolean p() {
        return this.f8420e == 0;
    }

    public C0994c r(g gVar) {
        return new C0994c(this.f8416a, this.f8417b, this.f8418c, this.f8419d, this.f8420e, gVar, this.f8422g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f8417b.toArray()) + ">{" + this.f8419d + ", type=" + this.f8420e + ", deps=" + Arrays.toString(this.f8418c.toArray()) + "}";
    }

    /* JADX INFO: renamed from: U6.c$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f8423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f8424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f8425c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8426d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f8427e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private g f8428f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Set f8429g;

        /* JADX INFO: Access modifiers changed from: private */
        public b f() {
            this.f8427e = 1;
            return this;
        }

        private b h(int i10) {
            C.d(this.f8426d == 0, "Instantiation type has already been set.");
            this.f8426d = i10;
            return this;
        }

        private void i(D d10) {
            C.a(!this.f8424b.contains(d10), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b b(q qVar) {
            C.c(qVar, "Null dependency");
            i(qVar.b());
            this.f8425c.add(qVar);
            return this;
        }

        public b c() {
            return h(1);
        }

        public C0994c d() {
            C.d(this.f8428f != null, "Missing required property: factory.");
            return new C0994c(this.f8423a, new HashSet(this.f8424b), new HashSet(this.f8425c), this.f8426d, this.f8427e, this.f8428f, this.f8429g);
        }

        public b e(g gVar) {
            this.f8428f = (g) C.c(gVar, "Null factory");
            return this;
        }

        public b g(String str) {
            this.f8423a = str;
            return this;
        }

        private b(Class cls, Class... clsArr) {
            this.f8423a = null;
            HashSet hashSet = new HashSet();
            this.f8424b = hashSet;
            this.f8425c = new HashSet();
            this.f8426d = 0;
            this.f8427e = 0;
            this.f8429g = new HashSet();
            C.c(cls, "Null interface");
            hashSet.add(D.b(cls));
            for (Class cls2 : clsArr) {
                C.c(cls2, "Null interface");
                this.f8424b.add(D.b(cls2));
            }
        }

        private b(D d10, D... dArr) {
            this.f8423a = null;
            HashSet hashSet = new HashSet();
            this.f8424b = hashSet;
            this.f8425c = new HashSet();
            this.f8426d = 0;
            this.f8427e = 0;
            this.f8429g = new HashSet();
            C.c(d10, "Null interface");
            hashSet.add(d10);
            for (D d11 : dArr) {
                C.c(d11, "Null interface");
            }
            Collections.addAll(this.f8424b, dArr);
        }
    }

    private C0994c(String str, Set set, Set set2, int i10, int i11, g gVar, Set set3) {
        this.f8416a = str;
        this.f8417b = Collections.unmodifiableSet(set);
        this.f8418c = Collections.unmodifiableSet(set2);
        this.f8419d = i10;
        this.f8420e = i11;
        this.f8421f = gVar;
        this.f8422g = Collections.unmodifiableSet(set3);
    }
}
