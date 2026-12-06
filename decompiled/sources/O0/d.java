package O0;

import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import p191o0.AbstractC2240a;
import p230r0.C;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    public interface a {

        /* JADX INFO: renamed from: O0.d$a$a, reason: collision with other inner class name */
        public static final class C0107a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CopyOnWriteArrayList f5222a = new CopyOnWriteArrayList();

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: O0.d$a$a$a, reason: collision with other inner class name */
            static final class C0108a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Handler f5223a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final a f5224b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f5225c;

                public C0108a(Handler handler, a aVar) {
                    this.f5223a = handler;
                    this.f5224b = aVar;
                }

                public void d() {
                    this.f5225c = true;
                }
            }

            public void b(Handler handler, a aVar) {
                AbstractC2240a.e(handler);
                AbstractC2240a.e(aVar);
                d(aVar);
                this.f5222a.add(new C0108a(handler, aVar));
            }

            public void c(int i10, long j10, long j11) {
                final int i11;
                final long j12;
                final long j13;
                for (final C0108a c0108a : this.f5222a) {
                    if (c0108a.f5225c) {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                    } else {
                        i11 = i10;
                        j12 = j10;
                        j13 = j11;
                        c0108a.f5223a.post(new Runnable() { // from class: O0.c
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0108a.f5224b.G(i11, j12, j13);
                            }
                        });
                    }
                    i10 = i11;
                    j10 = j12;
                    j11 = j13;
                }
            }

            public void d(a aVar) {
                for (C0108a c0108a : this.f5222a) {
                    if (c0108a.f5224b == aVar) {
                        c0108a.d();
                        this.f5222a.remove(c0108a);
                    }
                }
            }
        }

        void G(int i10, long j10, long j11);
    }

    default long b() {
        return -9223372036854775807L;
    }

    C c();

    long d();

    void h(a aVar);

    void i(Handler handler, a aVar);
}
