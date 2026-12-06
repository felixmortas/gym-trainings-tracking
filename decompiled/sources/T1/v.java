package T1;

import android.content.Context;
import androidx.work.impl.E;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    public enum a {
        NOT_APPLIED,
        APPLIED_IMMEDIATELY,
        APPLIED_FOR_NEXT_RUN
    }

    protected v() {
    }

    public static v h(Context context) {
        return E.q(context);
    }

    public static void i(Context context, androidx.work.a aVar) {
        E.i(context, aVar);
    }

    public abstract n a(String str);

    public abstract n b(String str);

    public final n c(w wVar) {
        return d(Collections.singletonList(wVar));
    }

    public abstract n d(List list);

    public abstract n e(String str, d dVar, p pVar);

    public n f(String str, e eVar, m mVar) {
        return g(str, eVar, Collections.singletonList(mVar));
    }

    public abstract n g(String str, e eVar, List list);

    public abstract n j();
}
