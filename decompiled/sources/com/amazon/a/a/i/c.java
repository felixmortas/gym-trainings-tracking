package com.amazon.a.a.i;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f17589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a[] f17590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f17591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f17592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f17593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f17594i;

    public enum a {
        DEFAULT,
        HELP,
        DEEPLINK
    }

    public c(String str, String str2, String str3, boolean z10) {
        this(str, str2, str3, z10, false);
    }

    public String a() {
        return this.f17589d[this.f17593h];
    }

    public String[] b() {
        return this.f17589d;
    }

    public a[] c() {
        return this.f17590e;
    }

    public String d() {
        return this.f17588c;
    }

    public String e() {
        return this.f17587b;
    }

    public String f() {
        return this.f17586a;
    }

    public int g() {
        return this.f17594i;
    }

    public boolean h() {
        return this.f17591f;
    }

    public boolean i() {
        return this.f17592g;
    }

    public String toString() {
        return "PromptContent: [ title:" + this.f17586a + ", message: " + this.f17588c + ", label: " + this.f17589d[0] + ", visible: " + this.f17591f + ", shouldShowFixup: " + this.f17592g + "]";
    }

    public c(String str, String str2, String str3, boolean z10, boolean z11) {
        this(str, str2, new String[]{str3}, new a[]{a.DEFAULT}, z10, z11, 0);
    }

    public c(String str, String str2, String[] strArr, a[] aVarArr, boolean z10, boolean z11, int i10) {
        this(new String[]{str}, str2, strArr, aVarArr, z10, z11, i10);
    }

    public c(String[] strArr, String str, String[] strArr2, a[] aVarArr, boolean z10, boolean z11, int i10) {
        this(strArr, str, strArr2, aVarArr, z10, z11, i10, -1);
    }

    public c(String[] strArr, String str, String[] strArr2, a[] aVarArr, boolean z10, boolean z11, int i10, int i11) {
        String str2 = strArr[0];
        this.f17586a = str2;
        if (strArr.length > 1) {
            this.f17587b = strArr[1];
        } else {
            this.f17587b = str2;
        }
        this.f17588c = str;
        this.f17589d = strArr2;
        this.f17590e = aVarArr;
        this.f17591f = z10;
        this.f17592g = z11;
        this.f17593h = i10;
        this.f17594i = i11;
    }
}
