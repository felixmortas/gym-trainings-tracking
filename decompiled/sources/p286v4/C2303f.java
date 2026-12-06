package p286v4;

import F4.C0750d;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.M;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p216q.c;

/* JADX INFO: renamed from: v4.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2303f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f36606b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f36607a;

    /* JADX INFO: renamed from: v4.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Uri a(String action, Bundle bundle) {
            q.g(action, "action");
            return Y.g(P.b(), M.x() + "/dialog/" + action, bundle);
        }

        private a() {
        }
    }

    public C2303f(String action, Bundle bundle) {
        q.g(action, "action");
        bundle = bundle == null ? new Bundle() : bundle;
        C[] cArrValues = C.values();
        ArrayList arrayList = new ArrayList(cArrValues.length);
        for (C c10 : cArrValues) {
            arrayList.add(c10.b());
        }
        this.f36607a = arrayList.contains(action) ? Y.g(P.g(), "/dialog/" + action, bundle) : f36606b.a(action, bundle);
    }

    public final boolean a(Activity activity, String str) {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            q.g(activity, "activity");
            c cVarA = new c.a(C0750d.f2464a.b()).a();
            cVarA.f34591a.setPackage(str);
            try {
                cVarA.a(activity, this.f36607a);
                return true;
            } catch (ActivityNotFoundException unused) {
                return false;
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    protected final void b(Uri uri) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            q.g(uri, "<set-?>");
            this.f36607a = uri;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
