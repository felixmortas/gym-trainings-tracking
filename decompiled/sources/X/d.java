package X;

import androidx.datastore.preferences.protobuf.C1167v;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9263a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final f a(InputStream input) throws T.c {
            q.g(input, "input");
            try {
                f fVarU = f.U(input);
                q.f(fVarU, "{\n                Prefer…From(input)\n            }");
                return fVarU;
            } catch (C1167v e10) {
                throw new T.c("Unable to parse preferences proto.", e10);
            }
        }

        private a() {
        }
    }
}
