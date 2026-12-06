package com.google.android.gms.auth.api.signin;

import L5.q;
import L5.r;
import S5.AbstractC0890b;
import S5.AbstractC0905q;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import p197o6.AbstractC2263i;
import p197o6.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static b a(Context context, GoogleSignInOptions googleSignInOptions) {
        return new b(context, (GoogleSignInOptions) AbstractC0905q.l(googleSignInOptions));
    }

    public static GoogleSignInAccount b(Context context) {
        return r.c(context).a();
    }

    public static AbstractC2263i c(Intent intent) {
        K5.b bVarD = q.d(intent);
        GoogleSignInAccount googleSignInAccountA = bVarD.a();
        return (!bVarD.getStatus().x() || googleSignInAccountA == null) ? l.d(AbstractC0890b.a(bVarD.getStatus())) : l.e(googleSignInAccountA);
    }

    public static void d(Activity activity, int i10, GoogleSignInAccount googleSignInAccount, Scope... scopeArr) {
        AbstractC0905q.m(activity, "Please provide a non-null Activity");
        AbstractC0905q.m(scopeArr, "Please provide at least one scope");
        activity.startActivityForResult(e(activity, googleSignInAccount, scopeArr), i10);
    }

    private static Intent e(Activity activity, GoogleSignInAccount googleSignInAccount, Scope... scopeArr) {
        GoogleSignInOptions.a aVar = new GoogleSignInOptions.a();
        if (scopeArr.length > 0) {
            aVar.e(scopeArr[0], scopeArr);
        }
        if (googleSignInAccount != null && !TextUtils.isEmpty(googleSignInAccount.j())) {
            aVar.g((String) AbstractC0905q.l(googleSignInAccount.j()));
        }
        return new b(activity, aVar.a()).y();
    }
}
