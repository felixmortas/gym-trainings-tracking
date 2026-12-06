package androidx.lifecycle;

import android.content.Context;
import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements M1.a {
    @Override // M1.a
    public List a() {
        return AbstractC2399p.k();
    }

    @Override // M1.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1211o b(Context context) {
        kotlin.jvm.internal.q.g(context, "context");
        androidx.startup.a aVarE = androidx.startup.a.e(context);
        kotlin.jvm.internal.q.f(aVarE, "getInstance(context)");
        if (!aVarE.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        C1206j.a(context);
        ProcessLifecycleOwner.b bVar = ProcessLifecycleOwner.f14091i;
        bVar.b(context);
        return bVar.a();
    }
}
