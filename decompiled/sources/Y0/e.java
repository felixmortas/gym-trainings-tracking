package Y0;

import S0.O;
import p152l0.C;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final O f9654a;

    public static final class a extends C {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    protected e(O o10) {
        this.f9654a = o10;
    }

    public final boolean a(B b10, long j10) {
        return b(b10) && c(b10, j10);
    }

    protected abstract boolean b(B b10);

    protected abstract boolean c(B b10, long j10);
}
