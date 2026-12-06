package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11624a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11625b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11626c = androidx.customview.widget.a.INVALID_ID;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11627d = androidx.customview.widget.a.INVALID_ID;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11628e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11629f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11630g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11631h = false;

    Y() {
    }

    public int a() {
        return this.f11630g ? this.f11624a : this.f11625b;
    }

    public int b() {
        return this.f11624a;
    }

    public int c() {
        return this.f11625b;
    }

    public int d() {
        return this.f11630g ? this.f11625b : this.f11624a;
    }

    public void e(int i10, int i11) {
        this.f11631h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f11628e = i10;
            this.f11624a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f11629f = i11;
            this.f11625b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f11630g) {
            return;
        }
        this.f11630g = z10;
        if (!this.f11631h) {
            this.f11624a = this.f11628e;
            this.f11625b = this.f11629f;
            return;
        }
        if (z10) {
            int i10 = this.f11627d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f11628e;
            }
            this.f11624a = i10;
            int i11 = this.f11626c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f11629f;
            }
            this.f11625b = i11;
            return;
        }
        int i12 = this.f11626c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f11628e;
        }
        this.f11624a = i12;
        int i13 = this.f11627d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f11629f;
        }
        this.f11625b = i13;
    }

    public void g(int i10, int i11) {
        this.f11626c = i10;
        this.f11627d = i11;
        this.f11631h = true;
        if (this.f11630g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f11624a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f11625b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f11624a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f11625b = i11;
        }
    }
}
