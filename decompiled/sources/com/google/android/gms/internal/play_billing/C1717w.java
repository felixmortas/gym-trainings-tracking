package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1717w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f21818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1713v f21819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C1713v f21820c;

    /* synthetic */ C1717w(String str, AbstractC1721x abstractC1721x) {
        C1713v c1713v = new C1713v();
        this.f21819b = c1713v;
        this.f21820c = c1713v;
        str.getClass();
        this.f21818a = str;
    }

    public final C1717w a(Object obj) {
        C1713v c1713v = new C1713v();
        this.f21820c.f21813b = c1713v;
        this.f21820c = c1713v;
        c1713v.f21812a = obj;
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(this.f21818a);
        sb2.append('{');
        C1713v c1713v = this.f21819b.f21813b;
        String str = "";
        while (c1713v != null) {
            Object obj = c1713v.f21812a;
            sb2.append(str);
            if (obj == null || !obj.getClass().isArray()) {
                sb2.append(obj);
            } else {
                String strDeepToString = Arrays.deepToString(new Object[]{obj});
                sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
            }
            c1713v = c1713v.f21813b;
            str = ", ";
        }
        sb2.append('}');
        return sb2.toString();
    }
}
