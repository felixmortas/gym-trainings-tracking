package Ma;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final AtomicInteger f4905n = new AtomicInteger();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f4908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4910e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Object[] f4911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f4913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f4914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f4915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final c f4916k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f4917l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Object[] f4918m;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f4919a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f4921c;

        a(int i10) {
            this.f4921c = i10;
        }

        byte[] a() {
            if (this.f4920b < this.f4919a.size()) {
                List list = this.f4919a;
                int i10 = this.f4920b;
                this.f4920b = i10 + 1;
                return (byte[]) list.get(i10);
            }
            byte[] bArr = new byte[this.f4921c];
            this.f4919a.add(bArr);
            this.f4920b++;
            return bArr;
        }

        void b() {
            this.f4920b = 0;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4922a = k.f4905n.getAndIncrement();
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f4923a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Supplier f4925c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Consumer f4926d;

        c(Supplier supplier, Consumer consumer) {
            this.f4925c = supplier;
            this.f4926d = consumer;
        }

        Object a() {
            if (this.f4924b < this.f4923a.size()) {
                List list = this.f4923a;
                int i10 = this.f4924b;
                this.f4924b = i10 + 1;
                return list.get(i10);
            }
            Object obj = this.f4925c.get();
            this.f4923a.add(obj);
            this.f4924b++;
            return obj;
        }

        void b() {
            for (int i10 = 0; i10 < this.f4924b; i10++) {
                this.f4926d.accept(this.f4923a.get(i10));
            }
            this.f4924b = 0;
        }
    }

    public k() {
        this(true, true);
    }

    private void l() {
        int i10 = this.f4913h;
        Object[] objArr = this.f4911f;
        if (i10 == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            this.f4911f = objArr2;
        }
    }

    private void m() {
        int i10 = this.f4910e;
        int[] iArr = this.f4908c;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[iArr.length * 2];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f4908c = iArr2;
        }
    }

    public static b n() {
        return new b();
    }

    public void b(Object obj) {
        l();
        Object[] objArr = this.f4911f;
        int i10 = this.f4913h;
        this.f4913h = i10 + 1;
        objArr[i10] = obj;
    }

    public int c() {
        m();
        int i10 = this.f4910e;
        this.f4910e = i10 + 1;
        return i10;
    }

    public void d(int i10) {
        m();
        int[] iArr = this.f4908c;
        int i11 = this.f4910e;
        this.f4910e = i11 + 1;
        iArr[i11] = i10;
    }

    public Object e(Class cls) {
        Object[] objArr = this.f4911f;
        int i10 = this.f4912g;
        this.f4912g = i10 + 1;
        return cls.cast(objArr[i10]);
    }

    public Map f() {
        return (Map) this.f4916k.a();
    }

    public Object g(b bVar, Supplier supplier) {
        int i10 = bVar.f4922a;
        Object[] objArr = this.f4918m;
        if (i10 >= objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            this.f4918m = objArr2;
        }
        Object obj = this.f4918m[bVar.f4922a];
        if (obj != null) {
            return obj;
        }
        Object obj2 = supplier.get();
        this.f4918m[bVar.f4922a] = obj2;
        return obj2;
    }

    public List h() {
        return (List) this.f4917l.a();
    }

    public int i() {
        int[] iArr = this.f4908c;
        int i10 = this.f4909d;
        this.f4909d = i10 + 1;
        return iArr[i10];
    }

    public byte[] j() {
        return this.f4915j.a();
    }

    public byte[] k() {
        return this.f4914i.a();
    }

    public boolean o() {
        return this.f4906a;
    }

    public boolean p() {
        return this.f4907b;
    }

    public void q() {
        this.f4909d = 0;
        this.f4910e = 0;
        for (int i10 = 0; i10 < this.f4913h; i10++) {
            this.f4911f[i10] = null;
        }
        this.f4912g = 0;
        this.f4913h = 0;
        this.f4914i.b();
        this.f4915j.b();
        this.f4916k.b();
        this.f4917l.b();
    }

    public void r() {
        this.f4909d = 0;
        this.f4912g = 0;
    }

    public void s(int i10, int i11) {
        this.f4908c[i10] = i11;
    }

    public k(boolean z10, boolean z11) {
        this.f4908c = new int[16];
        this.f4911f = new Object[16];
        this.f4914i = new a(p095ga.m.b() / 2);
        this.f4915j = new a(p095ga.k.b() / 2);
        this.f4916k = new c(new Supplier() { // from class: Ma.g
            @Override // java.util.function.Supplier
            public final Object get() {
                return new IdentityHashMap();
            }
        }, new Consumer() { // from class: Ma.h
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Map) obj).clear();
            }
        });
        this.f4917l = new c(new Supplier() { // from class: Ma.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        }, new Consumer() { // from class: Ma.j
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((List) obj).clear();
            }
        });
        this.f4918m = new Object[16];
        this.f4906a = z10;
        this.f4907b = z11;
    }
}
