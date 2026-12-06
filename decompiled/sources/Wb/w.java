package Wb;

import Tb.AbstractC0946p;
import Tb.C0942n;
import Tb.InterfaceC0917a0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class w extends Xb.b implements q, InterfaceC1024d, Xb.m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f9228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f9229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Vb.a f9230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object[] f9231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f9232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f9233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9234k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9235l;

    private static final class a implements InterfaceC0917a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w f9236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f9237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f9238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Ab.d f9239d;

        public a(w wVar, long j10, Object obj, Ab.d dVar) {
            this.f9236a = wVar;
            this.f9237b = j10;
            this.f9238c = obj;
            this.f9239d = dVar;
        }

        @Override // Tb.InterfaceC0917a0
        public void dispose() {
            this.f9236a.A(this);
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9240a;

        static {
            int[] iArr = new int[Vb.a.values().length];
            try {
                iArr[Vb.a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Vb.a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Vb.a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9240a = iArr;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9242b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9243c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9244d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f9245e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9247g;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9245e = obj;
            this.f9247g |= androidx.customview.widget.a.INVALID_ID;
            return w.C(w.this, null, this);
        }
    }

    public w(int i10, int i11, Vb.a aVar) {
        this.f9228e = i10;
        this.f9229f = i11;
        this.f9230g = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(a aVar) {
        synchronized (this) {
            if (aVar.f9237b < M()) {
                return;
            }
            Object[] objArr = this.f9231h;
            kotlin.jvm.internal.q.d(objArr);
            if (x.e(objArr, aVar.f9237b) != aVar) {
                return;
            }
            x.f(objArr, aVar.f9237b, x.f9248a);
            B();
            p293vb.H h10 = p293vb.H.f36859a;
        }
    }

    private final void B() {
        if (this.f9229f != 0 || this.f9235l > 1) {
            Object[] objArr = this.f9231h;
            kotlin.jvm.internal.q.d(objArr);
            while (this.f9235l > 0 && x.e(objArr, (M() + ((long) R())) - 1) == x.f9248a) {
                this.f9235l--;
                x.f(objArr, M() + ((long) R()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Wb.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [Xb.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [Wb.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [Wb.e] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [Xb.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [Wb.y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [Wb.y] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object C(Wb.w r8, Wb.InterfaceC1025e r9, Ab.d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof Wb.w.c
            if (r0 == 0) goto L13
            r0 = r10
            Wb.w$c r0 = (Wb.w.c) r0
            int r1 = r0.f9247g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9247g = r1
            goto L18
        L13:
            Wb.w$c r0 = new Wb.w$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f9245e
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f9247g
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L77
            r8 = 1
            if (r2 == r8) goto L61
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r8 = r0.f9244d
            Tb.u0 r8 = (Tb.InterfaceC0956u0) r8
            java.lang.Object r9 = r0.f9243c
            Wb.y r9 = (Wb.y) r9
            java.lang.Object r2 = r0.f9242b
            Wb.e r2 = (Wb.InterfaceC1025e) r2
            java.lang.Object r5 = r0.f9241a
            Wb.w r5 = (Wb.w) r5
            p293vb.s.b(r10)     // Catch: java.lang.Throwable -> L42
        L3e:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L8f
        L42:
            r8 = move-exception
            goto Lc4
        L45:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4d:
            java.lang.Object r8 = r0.f9244d
            Tb.u0 r8 = (Tb.InterfaceC0956u0) r8
            java.lang.Object r9 = r0.f9243c
            Wb.y r9 = (Wb.y) r9
            java.lang.Object r2 = r0.f9242b
            Wb.e r2 = (Wb.InterfaceC1025e) r2
            java.lang.Object r5 = r0.f9241a
            Wb.w r5 = (Wb.w) r5
            p293vb.s.b(r10)     // Catch: java.lang.Throwable -> L42
            goto L92
        L61:
            java.lang.Object r8 = r0.f9243c
            r9 = r8
            Wb.y r9 = (Wb.y) r9
            java.lang.Object r8 = r0.f9242b
            Wb.e r8 = (Wb.InterfaceC1025e) r8
            java.lang.Object r2 = r0.f9241a
            Wb.w r2 = (Wb.w) r2
            p293vb.s.b(r10)     // Catch: java.lang.Throwable -> L74
            r10 = r8
            r8 = r2
            goto L83
        L74:
            r8 = move-exception
            r5 = r2
            goto Lc4
        L77:
            p293vb.s.b(r10)
            Xb.d r10 = r8.g()
            Wb.y r10 = (Wb.y) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L83:
            Ab.g r2 = r0.getContext()     // Catch: java.lang.Throwable -> Lc1
            Tb.u0$b r5 = Tb.InterfaceC0956u0.f7773N     // Catch: java.lang.Throwable -> Lc1
            Ab.g$b r2 = r2.d(r5)     // Catch: java.lang.Throwable -> Lc1
            Tb.u0 r2 = (Tb.InterfaceC0956u0) r2     // Catch: java.lang.Throwable -> Lc1
        L8f:
            r5 = r8
            r8 = r2
            r2 = r10
        L92:
            java.lang.Object r10 = r5.W(r9)     // Catch: java.lang.Throwable -> L42
            Yb.F r6 = Wb.x.f9248a     // Catch: java.lang.Throwable -> L42
            if (r10 != r6) goto Lab
            r0.f9241a = r5     // Catch: java.lang.Throwable -> L42
            r0.f9242b = r2     // Catch: java.lang.Throwable -> L42
            r0.f9243c = r9     // Catch: java.lang.Throwable -> L42
            r0.f9244d = r8     // Catch: java.lang.Throwable -> L42
            r0.f9247g = r4     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r5.z(r9, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L92
            goto Lc0
        Lab:
            if (r8 == 0) goto Lb0
            Tb.AbstractC0964y0.h(r8)     // Catch: java.lang.Throwable -> L42
        Lb0:
            r0.f9241a = r5     // Catch: java.lang.Throwable -> L42
            r0.f9242b = r2     // Catch: java.lang.Throwable -> L42
            r0.f9243c = r9     // Catch: java.lang.Throwable -> L42
            r0.f9244d = r8     // Catch: java.lang.Throwable -> L42
            r0.f9247g = r3     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r2.m(r10, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L3e
        Lc0:
            return r1
        Lc1:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lc4:
            r5.l(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.w.C(Wb.w, Wb.e, Ab.d):java.lang.Object");
    }

    private final void D(long j10) {
        Xb.d[] dVarArr;
        if (((Xb.b) this).f9551b != 0 && (dVarArr = ((Xb.b) this).f9550a) != null) {
            for (Xb.d dVar : dVarArr) {
                if (dVar != null) {
                    y yVar = (y) dVar;
                    long j11 = yVar.f9249a;
                    if (j11 >= 0 && j11 < j10) {
                        yVar.f9249a = j10;
                    }
                }
            }
        }
        this.f9233j = j10;
    }

    private final void G() {
        Object[] objArr = this.f9231h;
        kotlin.jvm.internal.q.d(objArr);
        x.f(objArr, M(), null);
        this.f9234k--;
        long jM = M() + 1;
        if (this.f9232i < jM) {
            this.f9232i = jM;
        }
        if (this.f9233j < jM) {
            D(jM);
        }
    }

    static /* synthetic */ Object H(w wVar, Object obj, Ab.d dVar) throws Throwable {
        if (wVar.c(obj)) {
            return p293vb.H.f36859a;
        }
        Object objI = wVar.I(obj, dVar);
        return objI == Bb.b.e() ? objI : p293vb.H.f36859a;
    }

    private final Object I(Object obj, Ab.d dVar) throws Throwable {
        Throwable th;
        Ab.d[] dVarArrK;
        a aVar;
        C0942n c0942n = new C0942n(Bb.b.c(dVar), 1);
        c0942n.B();
        Ab.d[] dVarArrK2 = Xb.c.f9554a;
        synchronized (this) {
            try {
                if (T(obj)) {
                    try {
                        vb.r.a aVar2 = p293vb.r.f36884b;
                        c0942n.resumeWith(p293vb.r.b(p293vb.H.f36859a));
                        dVarArrK = K(dVarArrK2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        aVar = new a(this, M() + ((long) R()), obj, c0942n);
                        J(aVar);
                        this.f9235l++;
                        if (this.f9229f == 0) {
                            dVarArrK2 = K(dVarArrK2);
                        }
                        dVarArrK = dVarArrK2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    AbstractC0946p.a(c0942n, aVar);
                }
                for (Ab.d dVar2 : dVarArrK) {
                    if (dVar2 != null) {
                        vb.r.a aVar3 = p293vb.r.f36884b;
                        dVar2.resumeWith(p293vb.r.b(p293vb.H.f36859a));
                    }
                }
                Object objY = c0942n.y();
                if (objY == Bb.b.e()) {
                    kotlin.coroutines.jvm.internal.h.c(dVar);
                }
                return objY == Bb.b.e() ? objY : p293vb.H.f36859a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Object obj) {
        int iR = R();
        Object[] objArrS = this.f9231h;
        if (objArrS == null) {
            objArrS = S(null, 0, 2);
        } else if (iR >= objArrS.length) {
            objArrS = S(objArrS, iR, objArrS.length * 2);
        }
        x.f(objArrS, M() + ((long) iR), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [Ab.d[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Ab.d[] K(Ab.d[] dVarArr) {
        Xb.d[] dVarArr2;
        y yVar;
        Ab.d dVar;
        int length = dVarArr.length;
        if (((Xb.b) this).f9551b != 0 && (dVarArr2 = ((Xb.b) this).f9550a) != null) {
            int length2 = dVarArr2.length;
            int i10 = 0;
            dVarArr = dVarArr;
            while (i10 < length2) {
                Xb.d dVar2 = dVarArr2[i10];
                if (dVar2 != null && (dVar = (yVar = (y) dVar2).f9250b) != null && V(yVar) >= 0) {
                    int length3 = dVarArr.length;
                    dVarArr = dVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) dVarArr, Math.max(2, dVarArr.length * 2));
                        kotlin.jvm.internal.q.f(objArrCopyOf, "copyOf(this, newSize)");
                        dVarArr = objArrCopyOf;
                    }
                    ((Ab.d[]) dVarArr)[length] = dVar;
                    yVar.f9250b = null;
                    length++;
                }
                i10++;
                dVarArr = dVarArr;
            }
        }
        return (Ab.d[]) dVarArr;
    }

    private final long L() {
        return M() + ((long) this.f9234k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long M() {
        return Math.min(this.f9233j, this.f9232i);
    }

    private final Object O(long j10) {
        Object[] objArr = this.f9231h;
        kotlin.jvm.internal.q.d(objArr);
        Object objE = x.e(objArr, j10);
        return objE instanceof a ? ((a) objE).f9238c : objE;
    }

    private final long P() {
        return M() + ((long) this.f9234k) + ((long) this.f9235l);
    }

    private final int Q() {
        return (int) ((M() + ((long) this.f9234k)) - this.f9232i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int R() {
        return this.f9234k + this.f9235l;
    }

    private final Object[] S(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f9231h = objArr2;
        if (objArr != null) {
            long jM = M();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jM;
                x.f(objArr2, j10, x.e(objArr, j10));
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(Object obj) {
        if (n() == 0) {
            return U(obj);
        }
        if (this.f9234k >= this.f9229f && this.f9233j <= this.f9232i) {
            int i10 = b.f9240a[this.f9230g.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
        }
        J(obj);
        int i11 = this.f9234k + 1;
        this.f9234k = i11;
        if (i11 > this.f9229f) {
            G();
        }
        if (Q() > this.f9228e) {
            X(this.f9232i + 1, this.f9233j, L(), P());
        }
        return true;
    }

    private final boolean U(Object obj) {
        if (this.f9228e == 0) {
            return true;
        }
        J(obj);
        int i10 = this.f9234k + 1;
        this.f9234k = i10;
        if (i10 > this.f9228e) {
            G();
        }
        this.f9233j = M() + ((long) this.f9234k);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long V(y yVar) {
        long j10 = yVar.f9249a;
        if (j10 >= L() && (this.f9229f > 0 || j10 > M() || this.f9235l == 0)) {
            return -1L;
        }
        return j10;
    }

    private final Object W(y yVar) {
        Object obj;
        Ab.d[] dVarArrY = Xb.c.f9554a;
        synchronized (this) {
            try {
                long jV = V(yVar);
                if (jV < 0) {
                    obj = x.f9248a;
                } else {
                    long j10 = yVar.f9249a;
                    Object objO = O(jV);
                    yVar.f9249a = jV + 1;
                    dVarArrY = Y(j10);
                    obj = objO;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Ab.d dVar : dVarArrY) {
            if (dVar != null) {
                vb.r.a aVar = p293vb.r.f36884b;
                dVar.resumeWith(p293vb.r.b(p293vb.H.f36859a));
            }
        }
        return obj;
    }

    private final void X(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jM = M(); jM < jMin; jM++) {
            Object[] objArr = this.f9231h;
            kotlin.jvm.internal.q.d(objArr);
            x.f(objArr, jM, null);
        }
        this.f9232i = j10;
        this.f9233j = j11;
        this.f9234k = (int) (j12 - jMin);
        this.f9235l = (int) (j13 - j12);
    }

    private final Object z(y yVar, Ab.d dVar) {
        C0942n c0942n = new C0942n(Bb.b.c(dVar), 1);
        c0942n.B();
        synchronized (this) {
            try {
                if (V(yVar) < 0) {
                    yVar.f9250b = c0942n;
                } else {
                    vb.r.a aVar = p293vb.r.f36884b;
                    c0942n.resumeWith(p293vb.r.b(p293vb.H.f36859a));
                }
                p293vb.H h10 = p293vb.H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objY = c0942n.y();
        if (objY == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objY == Bb.b.e() ? objY : p293vb.H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Xb.b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public y h() {
        return new y();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Xb.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public y[] i(int i10) {
        return new y[i10];
    }

    protected final Object N() {
        Object[] objArr = this.f9231h;
        kotlin.jvm.internal.q.d(objArr);
        return x.e(objArr, (this.f9232i + ((long) Q())) - 1);
    }

    public final Ab.d[] Y(long j10) {
        long j11;
        long j12;
        long j13;
        Xb.d[] dVarArr;
        if (j10 > this.f9233j) {
            return Xb.c.f9554a;
        }
        long jM = M();
        long j14 = ((long) this.f9234k) + jM;
        if (this.f9229f == 0 && this.f9235l > 0) {
            j14++;
        }
        if (((Xb.b) this).f9551b != 0 && (dVarArr = ((Xb.b) this).f9550a) != null) {
            for (Xb.d dVar : dVarArr) {
                if (dVar != null) {
                    long j15 = ((y) dVar).f9249a;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.f9233j) {
            return Xb.c.f9554a;
        }
        long jL = L();
        int iMin = n() > 0 ? Math.min(this.f9235l, this.f9229f - ((int) (jL - j14))) : this.f9235l;
        Ab.d[] dVarArr2 = Xb.c.f9554a;
        long j16 = ((long) this.f9235l) + jL;
        if (iMin > 0) {
            dVarArr2 = new Ab.d[iMin];
            Object[] objArr = this.f9231h;
            kotlin.jvm.internal.q.d(objArr);
            j13 = 1;
            long j17 = jL;
            int i10 = 0;
            while (true) {
                if (jL >= j16) {
                    j11 = jM;
                    j12 = j14;
                    jL = j17;
                    break;
                }
                Object objE = x.e(objArr, jL);
                j11 = jM;
                Yb.F f10 = x.f9248a;
                if (objE != f10) {
                    kotlin.jvm.internal.q.e(objE, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objE;
                    int i11 = i10 + 1;
                    j12 = j14;
                    dVarArr2[i10] = aVar.f9239d;
                    x.f(objArr, jL, f10);
                    x.f(objArr, j17, aVar.f9238c);
                    long j18 = j17 + 1;
                    if (i11 >= iMin) {
                        jL = j18;
                        break;
                    }
                    i10 = i11;
                    j17 = j18;
                } else {
                    j12 = j14;
                }
                jL++;
                jM = j11;
                j14 = j12;
            }
        } else {
            j11 = jM;
            j12 = j14;
            j13 = 1;
        }
        Ab.d[] dVarArr3 = dVarArr2;
        int i12 = (int) (jL - j11);
        long j19 = n() == 0 ? jL : j12;
        long jMax = Math.max(this.f9232i, jL - ((long) Math.min(this.f9228e, i12)));
        if (this.f9229f == 0 && jMax < j16) {
            Object[] objArr2 = this.f9231h;
            kotlin.jvm.internal.q.d(objArr2);
            if (kotlin.jvm.internal.q.b(x.e(objArr2, jMax), x.f9248a)) {
                jL += j13;
                jMax += j13;
            }
        }
        X(jMax, j19, jL, j16);
        B();
        return !(dVarArr3.length == 0) ? K(dVarArr3) : dVarArr3;
    }

    public final long Z() {
        long j10 = this.f9232i;
        if (j10 < this.f9233j) {
            this.f9233j = j10;
        }
        return j10;
    }

    @Override // Wb.v, Wb.InterfaceC1024d
    public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        return C(this, interfaceC1025e, dVar);
    }

    @Override // Xb.m
    public InterfaceC1024d b(Ab.g gVar, int i10, Vb.a aVar) {
        return x.d(this, gVar, i10, aVar);
    }

    @Override // Wb.q
    public boolean c(Object obj) {
        int i10;
        boolean z10;
        Ab.d[] dVarArrK = Xb.c.f9554a;
        synchronized (this) {
            if (T(obj)) {
                dVarArrK = K(dVarArrK);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (Ab.d dVar : dVarArrK) {
            if (dVar != null) {
                vb.r.a aVar = p293vb.r.f36884b;
                dVar.resumeWith(p293vb.r.b(p293vb.H.f36859a));
            }
        }
        return z10;
    }

    @Override // Wb.q
    public void k() throws Throwable {
        synchronized (this) {
            try {
                try {
                    X(L(), this.f9233j, L(), P());
                    p293vb.H h10 = p293vb.H.f36859a;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // Wb.InterfaceC1025e
    public Object m(Object obj, Ab.d dVar) {
        return H(this, obj, dVar);
    }
}
