package H5;

import L5.i;
import S5.C0893e;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class e extends Q5.a.AbstractC0132a {
    e() {
    }

    @Override // Q5.a.e
    public final /* bridge */ /* synthetic */ List a(Object obj) {
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        return googleSignInOptions == null ? Collections.EMPTY_LIST : googleSignInOptions.v();
    }

    @Override // Q5.a.AbstractC0132a
    public final /* synthetic */ Q5.a.f c(Context context, Looper looper, C0893e c0893e, Object obj, Q5.f.b bVar, Q5.f.c cVar) {
        return new i(context, looper, c0893e, (GoogleSignInOptions) obj, bVar, cVar);
    }
}
