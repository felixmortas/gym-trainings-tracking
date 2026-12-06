package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class a implements h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private L.e f15832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList f15833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f15834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0274a f15835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f15836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f15837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final h f15838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15839h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    interface InterfaceC0274a {
        void a(int i10, int i11);

        void b(b bVar);

        void c(b bVar);

        void d(int i10, int i11);

        void e(int i10, int i11, Object obj);

        RecyclerView.F f(int i10);

        void g(int i10, int i11);

        void h(int i10, int i11);
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f15842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15843d;

        b(int i10, int i11, int i12, Object obj) {
            this.f15840a = i10;
            this.f15841b = i11;
            this.f15843d = i12;
            this.f15842c = obj;
        }

        String a() {
            int i10 = this.f15840a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f15840a;
            if (i10 != bVar.f15840a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f15843d - this.f15841b) == 1 && this.f15843d == bVar.f15841b && this.f15841b == bVar.f15843d) {
                return true;
            }
            if (this.f15843d != bVar.f15843d || this.f15841b != bVar.f15841b) {
                return false;
            }
            Object obj2 = this.f15842c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f15842c)) {
                    return false;
                }
            } else if (bVar.f15842c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f15840a * 31) + this.f15841b) * 31) + this.f15843d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f15841b + "c:" + this.f15843d + ",p:" + this.f15842c + "]";
        }
    }

    a(InterfaceC0274a interfaceC0274a) {
        this(interfaceC0274a, false);
    }

    private void c(b bVar) {
        t(bVar);
    }

    private void d(b bVar) {
        t(bVar);
    }

    private void f(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f15841b;
        int i11 = bVar.f15843d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f15835d.f(i12) != null || h(i12)) {
                if (b11 == 0) {
                    k(a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    t(a(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f15843d) {
            b(bVar);
            bVar = a(2, i10, i13, null);
        }
        if (b11 == 0) {
            k(bVar);
        } else {
            t(bVar);
        }
    }

    private void g(b bVar) {
        int i10 = bVar.f15841b;
        int i11 = bVar.f15843d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f15835d.f(i10) != null || h(i10)) {
                if (b10 == 0) {
                    k(a(4, i13, i12, bVar.f15842c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    t(a(4, i13, i12, bVar.f15842c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f15843d) {
            Object obj = bVar.f15842c;
            b(bVar);
            bVar = a(4, i13, i12, obj);
        }
        if (b10 == 0) {
            k(bVar);
        } else {
            t(bVar);
        }
    }

    private boolean h(int i10) {
        int size = this.f15834c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f15834c.get(i11);
            int i12 = bVar.f15840a;
            if (i12 == 8) {
                if (n(bVar.f15843d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f15841b;
                int i14 = bVar.f15843d + i13;
                while (i13 < i14) {
                    if (n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i10;
        int i11 = bVar.f15840a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iX = x(bVar.f15841b, i11);
        int i12 = bVar.f15841b;
        int i13 = bVar.f15840a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f15843d; i15++) {
            int iX2 = x(bVar.f15841b + (i10 * i15), bVar.f15840a);
            int i16 = bVar.f15840a;
            if (i16 == 2 ? iX2 != iX : !(i16 == 4 && iX2 == iX + 1)) {
                b bVarA = a(i16, iX, i14, bVar.f15842c);
                l(bVarA, i12);
                b(bVarA);
                if (bVar.f15840a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iX = iX2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f15842c;
        b(bVar);
        if (i14 > 0) {
            b bVarA2 = a(bVar.f15840a, iX, i14, obj);
            l(bVarA2, i12);
            b(bVarA2);
        }
    }

    private void t(b bVar) {
        this.f15834c.add(bVar);
        int i10 = bVar.f15840a;
        if (i10 == 1) {
            this.f15835d.g(bVar.f15841b, bVar.f15843d);
            return;
        }
        if (i10 == 2) {
            this.f15835d.d(bVar.f15841b, bVar.f15843d);
            return;
        }
        if (i10 == 4) {
            this.f15835d.e(bVar.f15841b, bVar.f15843d, bVar.f15842c);
        } else {
            if (i10 == 8) {
                this.f15835d.a(bVar.f15841b, bVar.f15843d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int x(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f15834c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f15834c.get(size);
            int i14 = bVar.f15840a;
            if (i14 == 8) {
                int i15 = bVar.f15841b;
                int i16 = bVar.f15843d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f15841b = i15 + 1;
                            bVar.f15843d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f15841b = i15 - 1;
                            bVar.f15843d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f15843d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f15843d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f15841b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f15841b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f15841b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f15843d;
                    } else if (i14 == 2) {
                        i10 += bVar.f15843d;
                    }
                } else if (i11 == 1) {
                    bVar.f15841b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f15841b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f15834c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f15834c.get(size2);
            if (bVar2.f15840a == 8) {
                int i18 = bVar2.f15843d;
                if (i18 == bVar2.f15841b || i18 < 0) {
                    this.f15834c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f15843d <= 0) {
                this.f15834c.remove(size2);
                b(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.h.a
    public b a(int i10, int i11, int i12, Object obj) {
        b bVar = (b) this.f15832a.acquire();
        if (bVar == null) {
            return new b(i10, i11, i12, obj);
        }
        bVar.f15840a = i10;
        bVar.f15841b = i11;
        bVar.f15843d = i12;
        bVar.f15842c = obj;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.h.a
    public void b(b bVar) {
        if (this.f15837f) {
            return;
        }
        bVar.f15842c = null;
        this.f15832a.release(bVar);
    }

    public int e(int i10) {
        int size = this.f15833b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f15833b.get(i11);
            int i12 = bVar.f15840a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f15841b;
                    if (i13 <= i10) {
                        int i14 = bVar.f15843d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f15841b;
                    if (i15 == i10) {
                        i10 = bVar.f15843d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f15843d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f15841b <= i10) {
                i10 += bVar.f15843d;
            }
        }
        return i10;
    }

    void i() {
        int size = this.f15834c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f15835d.c((b) this.f15834c.get(i10));
        }
        v(this.f15834c);
        this.f15839h = 0;
    }

    void j() {
        i();
        int size = this.f15833b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f15833b.get(i10);
            int i11 = bVar.f15840a;
            if (i11 == 1) {
                this.f15835d.c(bVar);
                this.f15835d.g(bVar.f15841b, bVar.f15843d);
            } else if (i11 == 2) {
                this.f15835d.c(bVar);
                this.f15835d.h(bVar.f15841b, bVar.f15843d);
            } else if (i11 == 4) {
                this.f15835d.c(bVar);
                this.f15835d.e(bVar.f15841b, bVar.f15843d, bVar.f15842c);
            } else if (i11 == 8) {
                this.f15835d.c(bVar);
                this.f15835d.a(bVar.f15841b, bVar.f15843d);
            }
            Runnable runnable = this.f15836e;
            if (runnable != null) {
                runnable.run();
            }
        }
        v(this.f15833b);
        this.f15839h = 0;
    }

    void l(b bVar, int i10) {
        this.f15835d.b(bVar);
        int i11 = bVar.f15840a;
        if (i11 == 2) {
            this.f15835d.h(i10, bVar.f15843d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f15835d.e(i10, bVar.f15843d, bVar.f15842c);
        }
    }

    int m(int i10) {
        return n(i10, 0);
    }

    int n(int i10, int i11) {
        int size = this.f15834c.size();
        while (i11 < size) {
            b bVar = (b) this.f15834c.get(i11);
            int i12 = bVar.f15840a;
            if (i12 == 8) {
                int i13 = bVar.f15841b;
                if (i13 == i10) {
                    i10 = bVar.f15843d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f15843d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f15841b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f15843d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f15843d;
                }
            }
            i11++;
        }
        return i10;
    }

    boolean o(int i10) {
        return (i10 & this.f15839h) != 0;
    }

    boolean p() {
        return this.f15833b.size() > 0;
    }

    boolean q() {
        return (this.f15834c.isEmpty() || this.f15833b.isEmpty()) ? false : true;
    }

    boolean r(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f15833b.add(a(1, i10, i11, null));
        this.f15839h |= 1;
        return this.f15833b.size() == 1;
    }

    boolean s(int i10, int i11) {
        if (i11 < 1) {
            return false;
        }
        this.f15833b.add(a(2, i10, i11, null));
        this.f15839h |= 2;
        return this.f15833b.size() == 1;
    }

    void u() {
        this.f15838g.b(this.f15833b);
        int size = this.f15833b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f15833b.get(i10);
            int i11 = bVar.f15840a;
            if (i11 == 1) {
                c(bVar);
            } else if (i11 == 2) {
                f(bVar);
            } else if (i11 == 4) {
                g(bVar);
            } else if (i11 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f15836e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f15833b.clear();
    }

    void v(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b((b) list.get(i10));
        }
        list.clear();
    }

    void w() {
        v(this.f15833b);
        v(this.f15834c);
        this.f15839h = 0;
    }

    a(InterfaceC0274a interfaceC0274a, boolean z10) {
        this.f15832a = new Pools$SimplePool(30);
        this.f15833b = new ArrayList();
        this.f15834c = new ArrayList();
        this.f15839h = 0;
        this.f15835d = interfaceC0274a;
        this.f15837f = z10;
        this.f15838g = new h(this);
    }
}
