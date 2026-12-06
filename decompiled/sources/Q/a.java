package Q;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1111h0;
import androidx.core.view.AbstractC1113i0;
import java.util.Iterator;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f5897a = c.f5901b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f5898b = c.f5900a;

    public static final void a(View view) {
        q.g(view, "<this>");
        Iterator it = AbstractC1113i0.a(view).iterator();
        while (it.hasNext()) {
            c((View) it.next()).a();
        }
    }

    public static final void b(ViewGroup viewGroup) {
        q.g(viewGroup, "<this>");
        Iterator it = AbstractC1111h0.a(viewGroup).iterator();
        while (it.hasNext()) {
            c((View) it.next()).a();
        }
    }

    private static final b c(View view) {
        int i10 = f5897a;
        b bVar = (b) view.getTag(i10);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b();
        view.setTag(i10, bVar2);
        return bVar2;
    }

    public static final void d(View view, boolean z10) {
        q.g(view, "<this>");
        view.setTag(f5898b, Boolean.valueOf(z10));
    }
}
