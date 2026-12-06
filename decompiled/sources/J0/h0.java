package J0;

import android.util.SparseArray;
import p191o0.AbstractC2240a;
import p191o0.InterfaceC2247h;

/* JADX INFO: loaded from: classes.dex */
final class h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC2247h f4031c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f4030b = new SparseArray();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4029a = -1;

    public h0(InterfaceC2247h interfaceC2247h) {
        this.f4031c = interfaceC2247h;
    }

    public void a(int i10, Object obj) {
        if (this.f4029a == -1) {
            AbstractC2240a.g(this.f4030b.size() == 0);
            this.f4029a = 0;
        }
        if (this.f4030b.size() > 0) {
            SparseArray sparseArray = this.f4030b;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            AbstractC2240a.a(i10 >= iKeyAt);
            if (iKeyAt == i10) {
                InterfaceC2247h interfaceC2247h = this.f4031c;
                SparseArray sparseArray2 = this.f4030b;
                interfaceC2247h.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f4030b.append(i10, obj);
    }

    public void b() {
        for (int i10 = 0; i10 < this.f4030b.size(); i10++) {
            this.f4031c.accept(this.f4030b.valueAt(i10));
        }
        this.f4029a = -1;
        this.f4030b.clear();
    }

    public void c(int i10) {
        for (int size = this.f4030b.size() - 1; size >= 0 && i10 < this.f4030b.keyAt(size); size--) {
            this.f4031c.accept(this.f4030b.valueAt(size));
            this.f4030b.removeAt(size);
        }
        this.f4029a = this.f4030b.size() > 0 ? Math.min(this.f4029a, this.f4030b.size() - 1) : -1;
    }

    public void d(int i10) {
        int i11 = 0;
        while (i11 < this.f4030b.size() - 1) {
            int i12 = i11 + 1;
            if (i10 < this.f4030b.keyAt(i12)) {
                return;
            }
            this.f4031c.accept(this.f4030b.valueAt(i11));
            this.f4030b.removeAt(i11);
            int i13 = this.f4029a;
            if (i13 > 0) {
                this.f4029a = i13 - 1;
            }
            i11 = i12;
        }
    }

    public Object e(int i10) {
        if (this.f4029a == -1) {
            this.f4029a = 0;
        }
        while (true) {
            int i11 = this.f4029a;
            if (i11 <= 0 || i10 >= this.f4030b.keyAt(i11)) {
                break;
            }
            this.f4029a--;
        }
        while (this.f4029a < this.f4030b.size() - 1 && i10 >= this.f4030b.keyAt(this.f4029a + 1)) {
            this.f4029a++;
        }
        return this.f4030b.valueAt(this.f4029a);
    }

    public Object f() {
        SparseArray sparseArray = this.f4030b;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public boolean g() {
        return this.f4030b.size() == 0;
    }
}
