package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f15952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f15953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f15954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f15955e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f15958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f15959i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f15951a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f15956f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f15957g = 0;

    f() {
    }

    boolean a(RecyclerView.B b10) {
        int i10 = this.f15953c;
        return i10 >= 0 && i10 < b10.b();
    }

    View b(RecyclerView.w wVar) {
        View viewO = wVar.o(this.f15953c);
        this.f15953c += this.f15954d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f15952b + ", mCurrentPosition=" + this.f15953c + ", mItemDirection=" + this.f15954d + ", mLayoutDirection=" + this.f15955e + ", mStartLine=" + this.f15956f + ", mEndLine=" + this.f15957g + '}';
    }
}
