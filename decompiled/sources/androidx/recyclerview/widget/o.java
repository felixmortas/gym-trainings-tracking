package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f15985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f15986b = new a();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15987a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15988b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15989c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15991e;

        a() {
        }

        void a(int i10) {
            this.f15987a = i10 | this.f15987a;
        }

        boolean b() {
            int i10 = this.f15987a;
            if ((i10 & 7) != 0 && (i10 & c(this.f15990d, this.f15988b)) == 0) {
                return false;
            }
            int i11 = this.f15987a;
            if ((i11 & 112) != 0 && (i11 & (c(this.f15990d, this.f15989c) << 4)) == 0) {
                return false;
            }
            int i12 = this.f15987a;
            if ((i12 & 1792) != 0 && (i12 & (c(this.f15991e, this.f15988b) << 8)) == 0) {
                return false;
            }
            int i13 = this.f15987a;
            return (i13 & 28672) == 0 || (i13 & (c(this.f15991e, this.f15989c) << 12)) != 0;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f15987a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f15988b = i10;
            this.f15989c = i11;
            this.f15990d = i12;
            this.f15991e = i13;
        }
    }

    interface b {
        int a(View view);

        int b();

        int c();

        int d(View view);

        View getChildAt(int i10);
    }

    o(b bVar) {
        this.f15985a = bVar;
    }

    View a(int i10, int i11, int i12, int i13) {
        int iB = this.f15985a.b();
        int iC = this.f15985a.c();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View childAt = this.f15985a.getChildAt(i10);
            this.f15986b.e(iB, iC, this.f15985a.a(childAt), this.f15985a.d(childAt));
            if (i12 != 0) {
                this.f15986b.d();
                this.f15986b.a(i12);
                if (this.f15986b.b()) {
                    return childAt;
                }
            }
            if (i13 != 0) {
                this.f15986b.d();
                this.f15986b.a(i13);
                if (this.f15986b.b()) {
                    view = childAt;
                }
            }
            i10 += i14;
        }
        return view;
    }

    boolean b(View view, int i10) {
        this.f15986b.e(this.f15985a.b(), this.f15985a.c(), this.f15985a.a(view), this.f15985a.d(view));
        if (i10 == 0) {
            return false;
        }
        this.f15986b.d();
        this.f15986b.a(i10);
        return this.f15986b.b();
    }
}
