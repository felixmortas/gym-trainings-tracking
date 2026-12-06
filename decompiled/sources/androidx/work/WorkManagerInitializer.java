package androidx.work;

import T1.k;
import T1.v;
import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements M1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f16441a = k.i("WrkMgrInitializer");

    @Override // M1.a
    public List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // M1.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(Context context) {
        k.e().a(f16441a, "Initializing WorkManager with default configuration.");
        v.i(context, new a.b().a());
        return v.h(context);
    }
}
