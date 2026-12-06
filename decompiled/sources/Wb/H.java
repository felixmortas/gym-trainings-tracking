package Wb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
final class H extends Xb.b implements r, InterfaceC1024d, Xb.m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9108f = AtomicReferenceFieldUpdater.newUpdater(H.class, Object.class, "_state");
    private volatile Object _state;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9109e;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9113d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f9114e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f9115f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9117h;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9115f = obj;
            this.f9117h |= androidx.customview.widget.a.INVALID_ID;
            return H.this.a(null, this);
        }
    }

    public H(Object obj) {
        this._state = obj;
    }

    private final boolean r(Object obj, Object obj2) {
        int i10;
        Xb.d[] dVarArrO;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9108f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.q.b(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.q.b(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.f9109e;
            if ((i11 & 1) != 0) {
                this.f9109e = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f9109e = i12;
            Xb.d[] dVarArrO2 = o();
            p293vb.H h10 = p293vb.H.f36859a;
            while (true) {
                J[] jArr = (J[]) dVarArrO2;
                if (jArr != null) {
                    for (J j10 : jArr) {
                        if (j10 != null) {
                            j10.g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f9109e;
                    if (i10 == i12) {
                        this.f9109e = i12 + 1;
                        return true;
                    }
                    dVarArrO = o();
                    p293vb.H h11 = p293vb.H.f36859a;
                }
                dVarArrO2 = dVarArrO;
                i12 = i10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[Catch: all -> 0x0042, PHI: r2 r6 r7 r8 r11
      0x008f: PHI (r2v4 Tb.u0) = (r2v2 Tb.u0), (r2v3 Tb.u0), (r2v3 Tb.u0), (r2v9 Tb.u0) binds: [B:28:0x0080, B:44:0x00c1, B:46:0x00d3, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r6v4 Wb.J) = (r6v2 Wb.J), (r6v3 Wb.J), (r6v3 Wb.J), (r6v10 Wb.J) binds: [B:28:0x0080, B:44:0x00c1, B:46:0x00d3, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r7v2 Wb.e) = (r7v0 Wb.e), (r7v1 Wb.e), (r7v1 Wb.e), (r7v6 Wb.e) binds: [B:28:0x0080, B:44:0x00c1, B:46:0x00d3, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r8v4 Wb.H) = (r8v2 Wb.H), (r8v3 Wb.H), (r8v3 Wb.H), (r8v10 Wb.H) binds: [B:28:0x0080, B:44:0x00c1, B:46:0x00d3, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r11v5 java.lang.Object) = (r11v3 java.lang.Object), (r11v4 java.lang.Object), (r11v4 java.lang.Object), (r11v18 java.lang.Object) binds: [B:28:0x0080, B:44:0x00c1, B:46:0x00d3, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0097, B:33:0x009c, B:43:0x00bd, B:45:0x00c3, B:35:0x00a2, B:39:0x00a9, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0097 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0097, B:33:0x009c, B:43:0x00bd, B:45:0x00c3, B:35:0x00a2, B:39:0x00a9, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x009c A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0097, B:33:0x009c, B:43:0x00bd, B:45:0x00c3, B:35:0x00a2, B:39:0x00a9, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c3 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0097, B:33:0x009c, B:43:0x00bd, B:45:0x00c3, B:35:0x00a2, B:39:0x00a9, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c1 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d3 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // Wb.v, Wb.InterfaceC1024d
    public java.lang.Object a(Wb.InterfaceC1025e r11, Ab.d r12) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Wb.H.a(Wb.e, Ab.d):java.lang.Object");
    }

    @Override // Xb.m
    public InterfaceC1024d b(Ab.g gVar, int i10, Vb.a aVar) {
        return I.d(this, gVar, i10, aVar);
    }

    @Override // Wb.q
    public boolean c(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // Wb.r
    public Object getValue() {
        Yb.F f10 = Xb.p.f9593a;
        Object obj = f9108f.get(this);
        if (obj == f10) {
            return null;
        }
        return obj;
    }

    @Override // Wb.r
    public boolean j(Object obj, Object obj2) {
        if (obj == null) {
            obj = Xb.p.f9593a;
        }
        if (obj2 == null) {
            obj2 = Xb.p.f9593a;
        }
        return r(obj, obj2);
    }

    @Override // Wb.q
    public void k() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // Wb.InterfaceC1025e
    public Object m(Object obj, Ab.d dVar) {
        setValue(obj);
        return p293vb.H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Xb.b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public J h() {
        return new J();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Xb.b
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public J[] i(int i10) {
        return new J[i10];
    }

    @Override // Wb.r
    public void setValue(Object obj) {
        if (obj == null) {
            obj = Xb.p.f9593a;
        }
        r(null, obj);
    }
}
