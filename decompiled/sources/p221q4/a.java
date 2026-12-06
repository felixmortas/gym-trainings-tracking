package p221q4;

import android.os.Trace;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b.c {
    @Override // q4.b.c
    public void a(String name) {
        q.g(name, "name");
        if (isTracing()) {
            Trace.beginSection(name);
        }
    }

    @Override // q4.b.c
    public void b() {
        if (isTracing()) {
            Trace.endSection();
        }
    }

    @Override // q4.b.c
    public boolean isTracing() {
        return false;
    }
}
