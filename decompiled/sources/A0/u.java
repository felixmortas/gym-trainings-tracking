package A0;

import android.os.Looper;
import p152l0.C2212t;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f229a = new a();

    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f230a = new b() { // from class: A0.v
            @Override // A0.u.b
            public final void release() {
                u.b.a();
            }
        };

        static /* synthetic */ void a() {
        }

        void release();
    }

    default b b(t.a aVar, C2212t c2212t) {
        return b.f230a;
    }

    InterfaceC0681m c(t.a aVar, C2212t c2212t);

    void d(Looper looper, x1 x1Var);

    int e(C2212t c2212t);

    default void a() {
    }

    default void release() {
    }

    class a implements u {
        a() {
        }

        @Override // A0.u
        public InterfaceC0681m c(t.a aVar, C2212t c2212t) {
            if (c2212t.f31424r == null) {
                return null;
            }
            return new z(new InterfaceC0681m.a(new N(1), 6001));
        }

        @Override // A0.u
        public int e(C2212t c2212t) {
            return c2212t.f31424r != null ? 1 : 0;
        }

        @Override // A0.u
        public void d(Looper looper, x1 x1Var) {
        }
    }
}
