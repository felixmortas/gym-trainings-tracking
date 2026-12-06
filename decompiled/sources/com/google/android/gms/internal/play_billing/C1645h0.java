package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1645h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final C1645h0 f21704b = new C1645h0(new a("Failure occurred while trying to finish a future."));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C1645h0 f21705c = new C1645h0(new b("Failure.exception is unexpectedly null."));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Throwable f21706a;

    /* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h0$a */
    class a extends Throwable {
        a(String str) {
            super("Failure occurred while trying to finish a future.");
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h0$b */
    class b extends Throwable {
        b(String str) {
            super("Failure.exception is unexpectedly null.");
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            return this;
        }
    }

    C1645h0(Throwable th) {
        th.getClass();
        this.f21706a = th;
    }
}
