package X0;

import S0.AbstractC0873e;
import S0.InterfaceC0885q;
import S0.v;
import S0.y;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class b extends AbstractC0873e {

    /* JADX INFO: renamed from: X0.b$b, reason: collision with other inner class name */
    private static final class C0193b implements AbstractC0873e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f9285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9286b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final v.a f9287c;

        private long c(InterfaceC0885q interfaceC0885q) {
            while (interfaceC0885q.g() < interfaceC0885q.getLength() - 6 && !v.h(interfaceC0885q, this.f9285a, this.f9286b, this.f9287c)) {
                interfaceC0885q.h(1);
            }
            if (interfaceC0885q.g() < interfaceC0885q.getLength() - 6) {
                return this.f9287c.f6772a;
            }
            interfaceC0885q.h((int) (interfaceC0885q.getLength() - interfaceC0885q.g()));
            return this.f9285a.f6785j;
        }

        @Override // S0.AbstractC0873e.f
        public AbstractC0873e.C0141e a(InterfaceC0885q interfaceC0885q, long j10) {
            long position = interfaceC0885q.getPosition();
            long jC = c(interfaceC0885q);
            long jG = interfaceC0885q.g();
            interfaceC0885q.h(Math.max(6, this.f9285a.f6778c));
            long jC2 = c(interfaceC0885q);
            long jG2 = interfaceC0885q.g();
            if (jC > j10 || jC2 <= j10) {
                return jC2 <= j10 ? AbstractC0873e.C0141e.f(jC2, jG2) : AbstractC0873e.C0141e.d(jC, position);
            }
            return AbstractC0873e.C0141e.e(jG);
        }

        private C0193b(y yVar, int i10) {
            this.f9285a = yVar;
            this.f9286b = i10;
            this.f9287c = new v.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(final y yVar, int i10, long j10, long j11) {
        super(new AbstractC0873e.d() { // from class: X0.a
            @Override // S0.AbstractC0873e.d
            public final long a(long j12) {
                return yVar.i(j12);
            }
        }, new C0193b(yVar, i10), yVar.f(), 0L, yVar.f6785j, j10, j11, yVar.d(), Math.max(6, yVar.f6778c));
        Objects.requireNonNull(yVar);
    }
}
