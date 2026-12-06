package p007a6;

import P5.m;
import S5.AbstractC0905q;
import android.content.Context;
import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f10284b;

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    protected c(String str) {
        this.f10283a = str;
    }

    protected abstract Object a(IBinder iBinder);

    protected final Object b(Context context) throws a {
        if (this.f10284b == null) {
            AbstractC0905q.l(context);
            Context contextD = m.d(context);
            if (contextD == null) {
                throw new a("Could not get remote context.");
            }
            try {
                this.f10284b = a((IBinder) contextD.getClassLoader().loadClass(this.f10283a).newInstance());
            } catch (ClassNotFoundException e10) {
                throw new a("Could not load creator class.", e10);
            } catch (IllegalAccessException e11) {
                throw new a("Could not access creator.", e11);
            } catch (InstantiationException e12) {
                throw new a("Could not instantiate creator.", e12);
            }
        }
        return this.f10284b;
    }
}
