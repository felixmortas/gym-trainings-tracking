package Wb;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC2193o;
import p293vb.AbstractC2327e;

/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class l {

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9149c;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9148b = obj;
            this.f9149c |= androidx.customview.widget.a.INVALID_ID;
            return l.c(null, null, null, this);
        }
    }

    public static final class b implements InterfaceC1024d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1024d f9150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Jb.n f9151b;

        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f9152a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f9153b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f9155d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f9156e;

            public a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f9152a = obj;
                this.f9153b |= androidx.customview.widget.a.INVALID_ID;
                return b.this.a(null, this);
            }
        }

        public b(InterfaceC1024d interfaceC1024d, Jb.n nVar) {
            this.f9150a = interfaceC1024d;
            this.f9151b = nVar;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0088  */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Wb.InterfaceC1024d
        public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) throws Throwable {
            a aVar;
            b bVar;
            K k10;
            Jb.n nVar;
            Xb.q qVar;
            Throwable th;
            Xb.q qVar2;
            Object objInvoke;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i10 = aVar.f9153b;
                if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    aVar.f9153b = i10 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    aVar = new a(dVar);
                }
            } else {
                aVar = new a(dVar);
            }
            Object obj = aVar.f9152a;
            Object objE = Bb.b.e();
            int i11 = aVar.f9153b;
            if (i11 == 0) {
                p293vb.s.b(obj);
                try {
                    InterfaceC1024d interfaceC1024d = this.f9150a;
                    aVar.f9155d = this;
                    aVar.f9156e = interfaceC1025e;
                    aVar.f9153b = 1;
                    if (interfaceC1024d.a(interfaceC1025e, aVar) != objE) {
                        bVar = this;
                        qVar = new Xb.q(interfaceC1025e, aVar.getContext());
                        Jb.n nVar2 = bVar.f9151b;
                        aVar.f9155d = qVar;
                        aVar.f9156e = null;
                        aVar.f9153b = 3;
                        AbstractC2193o.c(6);
                        objInvoke = nVar2.invoke(qVar, null, aVar);
                        AbstractC2193o.c(7);
                        if (objInvoke != objE) {
                            qVar2 = qVar;
                            qVar2.releaseIntercepted();
                            return p293vb.H.f36859a;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                    k10 = new K(th);
                    nVar = bVar.f9151b;
                    aVar.f9155d = th;
                    aVar.f9156e = null;
                    aVar.f9153b = 2;
                    if (l.c(k10, nVar, th, aVar) == objE) {
                        throw th;
                    }
                }
                return objE;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    Throwable th3 = (Throwable) aVar.f9155d;
                    p293vb.s.b(obj);
                    throw th3;
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar2 = (Xb.q) aVar.f9155d;
                try {
                    p293vb.s.b(obj);
                    qVar2.releaseIntercepted();
                    return p293vb.H.f36859a;
                } catch (Throwable th4) {
                    th = th4;
                    qVar2.releaseIntercepted();
                    throw th;
                }
            }
            interfaceC1025e = (InterfaceC1025e) aVar.f9156e;
            bVar = (b) aVar.f9155d;
            try {
                p293vb.s.b(obj);
                qVar = new Xb.q(interfaceC1025e, aVar.getContext());
                try {
                    Jb.n nVar3 = bVar.f9151b;
                    aVar.f9155d = qVar;
                    aVar.f9156e = null;
                    aVar.f9153b = 3;
                    AbstractC2193o.c(6);
                    objInvoke = nVar3.invoke(qVar, null, aVar);
                    AbstractC2193o.c(7);
                    if (objInvoke != objE) {
                        qVar2 = qVar;
                        qVar2.releaseIntercepted();
                        return p293vb.H.f36859a;
                    }
                    return objE;
                } catch (Throwable th5) {
                    th = th5;
                    qVar2 = qVar;
                    qVar2.releaseIntercepted();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                k10 = new K(th);
                nVar = bVar.f9151b;
                aVar.f9155d = th;
                aVar.f9156e = null;
                aVar.f9153b = 2;
                if (l.c(k10, nVar, th, aVar) == objE) {
                    throw th;
                }
            }
        }
    }

    public static final class c implements InterfaceC1024d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f9157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1024d f9158b;

        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f9159a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f9160b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f9162d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f9163e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            Object f9164f;

            public a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f9159a = obj;
                this.f9160b |= androidx.customview.widget.a.INVALID_ID;
                return c.this.a(null, this);
            }
        }

        public c(Function2 function2, InterfaceC1024d interfaceC1024d) {
            this.f9157a = function2;
            this.f9158b = interfaceC1024d;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r7.a(r2, r0) == r1) goto L27;
         */
        @Override // Wb.InterfaceC1024d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object a(Wb.InterfaceC1025e r7, Ab.d r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof Wb.l.c.a
                if (r0 == 0) goto L13
                r0 = r8
                Wb.l$c$a r0 = (Wb.l.c.a) r0
                int r1 = r0.f9160b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f9160b = r1
                goto L18
            L13:
                Wb.l$c$a r0 = new Wb.l$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f9159a
                java.lang.Object r1 = Bb.b.e()
                int r2 = r0.f9160b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                p293vb.s.b(r8)
                goto L83
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.f9164f
                Xb.q r7 = (Xb.q) r7
                java.lang.Object r2 = r0.f9163e
                Wb.e r2 = (Wb.InterfaceC1025e) r2
                java.lang.Object r4 = r0.f9162d
                Wb.l$c r4 = (Wb.l.c) r4
                p293vb.s.b(r8)     // Catch: java.lang.Throwable -> L44
                goto L6e
            L44:
                r8 = move-exception
                goto L8a
            L46:
                p293vb.s.b(r8)
                Xb.q r8 = new Xb.q
                Ab.g r2 = r0.getContext()
                r8.<init>(r7, r2)
                kotlin.jvm.functions.Function2 r2 = r6.f9157a     // Catch: java.lang.Throwable -> L86
                r0.f9162d = r6     // Catch: java.lang.Throwable -> L86
                r0.f9163e = r7     // Catch: java.lang.Throwable -> L86
                r0.f9164f = r8     // Catch: java.lang.Throwable -> L86
                r0.f9160b = r4     // Catch: java.lang.Throwable -> L86
                r4 = 6
                kotlin.jvm.internal.AbstractC2193o.c(r4)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L86
                r4 = 7
                kotlin.jvm.internal.AbstractC2193o.c(r4)     // Catch: java.lang.Throwable -> L86
                if (r2 != r1) goto L6b
                goto L82
            L6b:
                r4 = r6
                r2 = r7
                r7 = r8
            L6e:
                r7.releaseIntercepted()
                Wb.d r7 = r4.f9158b
                r8 = 0
                r0.f9162d = r8
                r0.f9163e = r8
                r0.f9164f = r8
                r0.f9160b = r3
                java.lang.Object r7 = r7.a(r2, r0)
                if (r7 != r1) goto L83
            L82:
                return r1
            L83:
                vb.H r7 = p293vb.H.f36859a
                return r7
            L86:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L8a:
                r7.releaseIntercepted()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: Wb.l.c.a(Wb.e, Ab.d):java.lang.Object");
        }
    }

    public static final void b(InterfaceC1025e interfaceC1025e) {
        if (interfaceC1025e instanceof K) {
            throw ((K) interfaceC1025e).f9121a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(InterfaceC1025e interfaceC1025e, Jb.n nVar, Throwable th, Ab.d dVar) {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f9149c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f9149c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f9148b;
        Object objE = Bb.b.e();
        int i11 = aVar.f9149c;
        try {
            if (i11 == 0) {
                p293vb.s.b(obj);
                aVar.f9147a = th;
                aVar.f9149c = 1;
                if (nVar.invoke(interfaceC1025e, th, aVar) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.f9147a;
                p293vb.s.b(obj);
            }
            return p293vb.H.f36859a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                AbstractC2327e.a(th2, th);
            }
            throw th2;
        }
    }

    public static final InterfaceC1024d d(InterfaceC1024d interfaceC1024d, Jb.n nVar) {
        return new b(interfaceC1024d, nVar);
    }

    public static final InterfaceC1024d e(InterfaceC1024d interfaceC1024d, Function2 function2) {
        return new c(function2, interfaceC1024d);
    }
}
