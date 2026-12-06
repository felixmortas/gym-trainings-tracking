package com.google.android.gms.auth.api.signin;

import L5.q;
import P5.h;
import R5.C0848a;
import S5.AbstractC0904p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.dynamite.DynamiteModule;
import p197o6.AbstractC2263i;

/* JADX INFO: loaded from: classes2.dex */
public class b extends Q5.e {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final f f20829k = new f(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static int f20830l = 1;

    b(Activity activity, GoogleSignInOptions googleSignInOptions) {
        super(activity, H5.a.f3456c, googleSignInOptions, new C0848a());
    }

    private final synchronized int C() {
        int i10;
        try {
            i10 = f20830l;
            if (i10 == 1) {
                Context contextQ = q();
                h hVarP = h.p();
                int i11 = hVarP.i(contextQ, 12451000);
                if (i11 == 0) {
                    i10 = 4;
                    f20830l = 4;
                } else if (hVarP.c(contextQ, i11, null) != null || DynamiteModule.a(contextQ, "com.google.android.gms.auth.api.fallback") == 0) {
                    i10 = 2;
                    f20830l = 2;
                } else {
                    i10 = 3;
                    f20830l = 3;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return i10;
    }

    public AbstractC2263i A() {
        return AbstractC0904p.b(q.g(g(), q(), C() == 3));
    }

    public AbstractC2263i B() {
        return AbstractC0904p.a(q.e(g(), q(), (GoogleSignInOptions) p(), C() == 3), f20829k);
    }

    public Intent y() {
        Context contextQ = q();
        int iC = C();
        int i10 = iC - 1;
        if (iC == 0) {
            throw null;
        }
        if (i10 != 2) {
            return i10 != 3 ? q.b(contextQ, (GoogleSignInOptions) p()) : q.c(contextQ, (GoogleSignInOptions) p());
        }
        return q.a(contextQ, (GoogleSignInOptions) p());
    }

    public AbstractC2263i z() {
        return AbstractC0904p.b(q.f(g(), q(), C() == 3));
    }

    b(Context context, GoogleSignInOptions googleSignInOptions) {
        super(context, H5.a.f3456c, googleSignInOptions, new Q5.e.a.C0134a().c(new C0848a()).a());
    }
}
