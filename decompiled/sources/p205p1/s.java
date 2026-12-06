package p205p1;

import com.google.common.collect.AbstractC1768x;
import java.util.Objects;
import p152l0.C2212t;
import p191o0.InterfaceC2247h;

/* JADX INFO: loaded from: classes.dex */
public interface s {

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f33609a = new C0605a();

        /* JADX INFO: renamed from: p1.s$a$a, reason: collision with other inner class name */
        class C0605a implements a {
            C0605a() {
            }

            @Override // p1.s.a
            public boolean a(C2212t c2212t) {
                return false;
            }

            @Override // p1.s.a
            public int b(C2212t c2212t) {
                return 1;
            }

            @Override // p1.s.a
            public s c(C2212t c2212t) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        boolean a(C2212t c2212t);

        int b(C2212t c2212t);

        s c(C2212t c2212t);
    }

    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final b f33610c = new b(-9223372036854775807L, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f33611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f33612b;

        private b(long j10, boolean z10) {
            this.f33611a = j10;
            this.f33612b = z10;
        }

        public static b b() {
            return f33610c;
        }

        public static b c(long j10) {
            return new b(j10, true);
        }
    }

    void a(byte[] bArr, int i10, int i11, b bVar, InterfaceC2247h interfaceC2247h);

    default k b(byte[] bArr, int i10, int i11) {
        final AbstractC1768x.a aVarN = AbstractC1768x.n();
        b bVar = b.f33610c;
        Objects.requireNonNull(aVarN);
        a(bArr, i10, i11, bVar, new InterfaceC2247h() { // from class: p1.r
            @Override // p191o0.InterfaceC2247h
            public final void accept(Object obj) {
                aVarN.a((e) obj);
            }
        });
        return new g(aVarN.k());
    }

    int c();

    default void reset() {
    }
}
