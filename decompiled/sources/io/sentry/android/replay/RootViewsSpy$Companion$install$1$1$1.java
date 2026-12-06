package io.sentry.android.replay;

import android.view.View;
import io.sentry.ISentryLifecycleToken;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;

/* JADX INFO: loaded from: classes3.dex */
final class RootViewsSpy$Companion$install$1$1$1 extends r implements Function1 {
    final /* synthetic */ RootViewsSpy $this_apply;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RootViewsSpy$Companion$install$1$1$1(RootViewsSpy rootViewsSpy) {
        super(1);
        this.$this_apply = rootViewsSpy;
    }

    @Override // kotlin.jvm.functions.Function1
    public final ArrayList<View> invoke(ArrayList<View> mViews) throws Exception {
        q.g(mViews, "mViews");
        ISentryLifecycleToken iSentryLifecycleTokenAcquire = this.$this_apply.viewListLock.acquire();
        try {
            ArrayList<View> arrayList = this.$this_apply.delegatingViewList;
            arrayList.addAll(mViews);
            Hb.a.a(iSentryLifecycleTokenAcquire, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Hb.a.a(iSentryLifecycleTokenAcquire, th);
                throw th2;
            }
        }
    }
}
