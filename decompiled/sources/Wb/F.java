package Wb;

import java.util.List;
import kotlin.jvm.functions.Function2;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
final class F implements B {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9101c;

    static final class a extends kotlin.coroutines.jvm.internal.l implements Jb.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ int f9104c;

        a(Ab.d dVar) {
            super(3, dVar);
        }

        public final Object a(InterfaceC1025e interfaceC1025e, int i10, Ab.d dVar) {
            a aVar = F.this.new a(dVar);
            aVar.f9103b = interfaceC1025e;
            aVar.f9104c = i10;
            return aVar.invokeSuspend(p293vb.H.f36859a);
        }

        @Override // Jb.n
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((InterfaceC1025e) obj, ((Number) obj2).intValue(), (Ab.d) obj3);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0070  */
        /* JADX WARN: Code duplicated, block: B:29:0x007d A[PHI: r1
          0x007d: PHI (r1v4 Wb.e) = (r1v3 Wb.e), (r1v9 Wb.e) binds: [B:27:0x007a, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:32:0x008e A[PHI: r1
          0x008e: PHI (r1v5 Wb.e) = (r1v3 Wb.e), (r1v4 Wb.e), (r1v11 Wb.e) binds: [B:25:0x006e, B:30:0x008b, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
        
            if (r1.m(r10, r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        
            if (r1.m(r10, r9) == r0) goto L34;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r9.f9102a
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L3c
                if (r1 == r6) goto L38
                if (r1 == r5) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L38
            L18:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L20:
                java.lang.Object r1 = r9.f9103b
                Wb.e r1 = (Wb.InterfaceC1025e) r1
                p293vb.s.b(r10)
                goto L8e
            L28:
                java.lang.Object r1 = r9.f9103b
                Wb.e r1 = (Wb.InterfaceC1025e) r1
                p293vb.s.b(r10)
                goto L7d
            L30:
                java.lang.Object r1 = r9.f9103b
                Wb.e r1 = (Wb.InterfaceC1025e) r1
                p293vb.s.b(r10)
                goto L64
            L38:
                p293vb.s.b(r10)
                goto L9c
            L3c:
                p293vb.s.b(r10)
                java.lang.Object r10 = r9.f9103b
                r1 = r10
                Wb.e r1 = (Wb.InterfaceC1025e) r1
                int r10 = r9.f9104c
                if (r10 <= 0) goto L53
                Wb.z r10 = Wb.z.START
                r9.f9102a = r6
                java.lang.Object r10 = r1.m(r10, r9)
                if (r10 != r0) goto L9c
                goto L9b
            L53:
                Wb.F r10 = Wb.F.this
                long r6 = Wb.F.c(r10)
                r9.f9103b = r1
                r9.f9102a = r5
                java.lang.Object r10 = Tb.U.a(r6, r9)
                if (r10 != r0) goto L64
                goto L9b
            L64:
                Wb.F r10 = Wb.F.this
                long r5 = Wb.F.b(r10)
                r7 = 0
                int r10 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r10 <= 0) goto L8e
                Wb.z r10 = Wb.z.STOP
                r9.f9103b = r1
                r9.f9102a = r4
                java.lang.Object r10 = r1.m(r10, r9)
                if (r10 != r0) goto L7d
                goto L9b
            L7d:
                Wb.F r10 = Wb.F.this
                long r4 = Wb.F.b(r10)
                r9.f9103b = r1
                r9.f9102a = r3
                java.lang.Object r10 = Tb.U.a(r4, r9)
                if (r10 != r0) goto L8e
                goto L9b
            L8e:
                Wb.z r10 = Wb.z.STOP_AND_RESET_REPLAY_CACHE
                r3 = 0
                r9.f9103b = r3
                r9.f9102a = r2
                java.lang.Object r10 = r1.m(r10, r9)
                if (r10 != r0) goto L9c
            L9b:
                return r0
            L9c:
                vb.H r10 = p293vb.H.f36859a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: Wb.F.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9107b;

        b(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(z zVar, Ab.d dVar) {
            return ((b) create(zVar, dVar)).invokeSuspend(p293vb.H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            b bVar = new b(dVar);
            bVar.f9107b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f9106a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p293vb.s.b(obj);
            return kotlin.coroutines.jvm.internal.b.a(((z) this.f9107b) != z.START);
        }
    }

    public F(long j10, long j11) {
        this.f9100b = j10;
        this.f9101c = j11;
        if (j10 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j10 + " ms) cannot be negative").toString());
        }
        if (j11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j11 + " ms) cannot be negative").toString());
    }

    @Override // Wb.B
    public InterfaceC1024d a(G g10) {
        return AbstractC1026f.h(AbstractC1026f.i(AbstractC1026f.v(g10, new a(null)), new b(null)));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        F f10 = (F) obj;
        return this.f9100b == f10.f9100b && this.f9101c == f10.f9101c;
    }

    public int hashCode() {
        return (Long.hashCode(this.f9100b) * 31) + Long.hashCode(this.f9101c);
    }

    public String toString() {
        List listD = AbstractC2399p.d(2);
        if (this.f9100b > 0) {
            listD.add("stopTimeout=" + this.f9100b + "ms");
        }
        if (this.f9101c < Long.MAX_VALUE) {
            listD.add("replayExpiration=" + this.f9101c + "ms");
        }
        return "SharingStarted.WhileSubscribed(" + AbstractC2399p.k0(AbstractC2399p.a(listD), null, null, null, 0, null, null, 63, null) + ')';
    }
}
