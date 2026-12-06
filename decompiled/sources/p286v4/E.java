package p286v4;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.M;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class E extends C2303f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f36452c = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Uri a(String action, Bundle bundle) {
            q.g(action, "action");
            if (q.b(action, "oauth")) {
                return Y.g(P.k(), "oauth/authorize", bundle);
            }
            return Y.g(P.k(), M.x() + "/dialog/" + action, bundle);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(String action, Bundle bundle) {
        super(action, bundle);
        q.g(action, "action");
        b(f36452c.a(action, bundle == null ? new Bundle() : bundle));
    }
}
