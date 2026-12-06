package com.reactnativegooglesignin;

import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import io.sentry.SentryBaseEvent;
import java.util.Iterator;
import p197o6.AbstractC2263i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    static Scope[] a(ReadableArray readableArray) {
        int size = readableArray.size();
        Scope[] scopeArr = new Scope[size];
        for (int i10 = 0; i10 < size; i10++) {
            scopeArr[i10] = new Scope(readableArray.getString(i10));
        }
        return scopeArr;
    }

    public static int b(AbstractC2263i abstractC2263i) {
        Exception excJ = abstractC2263i.j();
        if (excJ instanceof Q5.b) {
            return ((Q5.b) excJ).b();
        }
        return 8;
    }

    static GoogleSignInOptions c(Scope[] scopeArr, String str, boolean z10, boolean z11, String str2, String str3) {
        GoogleSignInOptions.a aVarE = new GoogleSignInOptions.a(GoogleSignInOptions.f20798l).e(new Scope("email"), scopeArr);
        if (str != null && !str.isEmpty()) {
            aVarE.c(str);
            if (z10) {
                aVarE.f(str, z11);
            }
        }
        if (str2 != null && !str2.isEmpty()) {
            aVarE.g(str2);
        }
        if (str3 != null && !str3.isEmpty()) {
            aVarE.h(str3);
        }
        return aVarE.a();
    }

    static WritableMap d(GoogleSignInAccount googleSignInAccount) {
        Uri uriZ = googleSignInAccount.z();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", googleSignInAccount.x());
        writableMapCreateMap.putString("name", googleSignInAccount.d());
        writableMapCreateMap.putString("givenName", googleSignInAccount.v());
        writableMapCreateMap.putString("familyName", googleSignInAccount.o());
        writableMapCreateMap.putString("email", googleSignInAccount.j());
        writableMapCreateMap.putString("photo", uriZ != null ? uriZ.toString() : null);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap(SentryBaseEvent.JsonKeys.USER, writableMapCreateMap);
        writableMapCreateMap2.putString("idToken", googleSignInAccount.y());
        writableMapCreateMap2.putString("serverAuthCode", googleSignInAccount.B());
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = googleSignInAccount.w().iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(((Scope) it.next()).toString());
        }
        writableMapCreateMap2.putArray("scopes", writableArrayCreateArray);
        return writableMapCreateMap2;
    }

    static String e(ReadableArray readableArray) {
        StringBuilder sb2 = new StringBuilder("oauth2:");
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            sb2.append(readableArray.getString(i10));
            sb2.append(" ");
        }
        return sb2.toString().trim();
    }
}
