package Na;

import X9.g;

/* JADX INFO: loaded from: classes2.dex */
public interface b {

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f5179a = false;

        protected a() {
        }

        private void b() {
            if (this.f5179a) {
                throw new IllegalStateException("Recording already ended");
            }
            this.f5179a = true;
        }

        protected abstract void a(String str, g gVar);

        public final void c(String str, g gVar) {
            b();
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("The export failed but no failure reason was provided");
            }
            a(str, gVar);
        }

        public final void d(g gVar) {
            b();
            a(null, gVar);
        }
    }

    a a(int i10);
}
