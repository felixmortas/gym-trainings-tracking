package p309x1;

import K6.b;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38051f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38053h;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f38060o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38046a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38047b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f38048c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f38049d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38050e = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f38052g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f38054i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38055j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38056k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38057l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f38058m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38059n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f38061p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f38062q = false;

    private static int B(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    public c A(boolean z10) {
        this.f38056k = z10 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f38054i) {
            return this.f38053h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f38062q;
    }

    public int c() {
        if (this.f38052g) {
            return this.f38051f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String d() {
        return this.f38050e;
    }

    public float e() {
        return this.f38060o;
    }

    public int f() {
        return this.f38059n;
    }

    public int g() {
        return this.f38061p;
    }

    public int h(String str, String str2, Set set, String str3) {
        if (this.f38046a.isEmpty() && this.f38047b.isEmpty() && this.f38048c.isEmpty() && this.f38049d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iB = B(B(B(0, this.f38046a, str, 1073741824), this.f38047b, str2, 2), this.f38049d, str3, 4);
        if (iB == -1 || !set.containsAll(this.f38048c)) {
            return 0;
        }
        return iB + (this.f38048c.size() * 4);
    }

    public int i() {
        int i10 = this.f38057l;
        if (i10 == -1 && this.f38058m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f38058m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f38054i;
    }

    public boolean k() {
        return this.f38052g;
    }

    public boolean l() {
        return this.f38055j == 1;
    }

    public boolean m() {
        return this.f38056k == 1;
    }

    public c n(int i10) {
        this.f38053h = i10;
        this.f38054i = true;
        return this;
    }

    public c o(boolean z10) {
        this.f38057l = z10 ? 1 : 0;
        return this;
    }

    public c p(boolean z10) {
        this.f38062q = z10;
        return this;
    }

    public c q(int i10) {
        this.f38051f = i10;
        this.f38052g = true;
        return this;
    }

    public c r(String str) {
        this.f38050e = str == null ? null : b.e(str);
        return this;
    }

    public c s(float f10) {
        this.f38060o = f10;
        return this;
    }

    public c t(int i10) {
        this.f38059n = i10;
        return this;
    }

    public c u(boolean z10) {
        this.f38058m = z10 ? 1 : 0;
        return this;
    }

    public c v(int i10) {
        this.f38061p = i10;
        return this;
    }

    public void w(String[] strArr) {
        this.f38048c = new HashSet(Arrays.asList(strArr));
    }

    public void x(String str) {
        this.f38046a = str;
    }

    public void y(String str) {
        this.f38047b = str;
    }

    public void z(String str) {
        this.f38049d = str;
    }
}
