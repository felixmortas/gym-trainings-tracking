package Ia;

import La.o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends Exception {
    private static final long serialVersionUID = 6988924855140178789L;

    /* JADX INFO: renamed from: Ia.b$b, reason: collision with other inner class name */
    public static final class C0081b extends b {
        private static final long serialVersionUID = -6787390183017184775L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o.a f3649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Throwable f3650b;

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.f3650b;
        }

        private C0081b(o.a aVar, Throwable th) {
            super(th);
            this.f3649a = aVar;
            this.f3650b = th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0081b a(Throwable th) {
        return new C0081b(null, th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C0081b b(o.a aVar) {
        return new C0081b(aVar, null);
    }

    private b(Throwable th) {
        super(th);
    }
}
