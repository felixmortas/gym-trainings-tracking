package p084g;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: g.a$a, reason: collision with other inner class name */
    public static final class C0543a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f28233a;

        public C0543a(Object obj) {
            this.f28233a = obj;
        }

        public final Object a() {
            return this.f28233a;
        }
    }

    public abstract Intent a(Context context, Object obj);

    public C0543a b(Context context, Object obj) {
        q.g(context, "context");
        return null;
    }

    public abstract Object c(int i10, Intent intent);
}
