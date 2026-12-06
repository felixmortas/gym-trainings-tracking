package Wb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class m {

    public static final class a implements InterfaceC1024d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1024d f9165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f9166b;

        public a(InterfaceC1024d interfaceC1024d, Function2 function2) {
            this.f9165a = interfaceC1024d;
            this.f9166b = function2;
        }

        @Override // Wb.InterfaceC1024d
        public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            Object objA = this.f9165a.a(new b(new kotlin.jvm.internal.G(), interfaceC1025e, this.f9166b), dVar);
            return objA == Bb.b.e() ? objA : p293vb.H.f36859a;
        }
    }

    static final class b implements InterfaceC1025e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.G f9167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1025e f9168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2 f9169c;

        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f9170a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f9171b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f9172c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f9174e;

            a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f9172c = obj;
                this.f9174e |= androidx.customview.widget.a.INVALID_ID;
                return b.this.m(null, this);
            }
        }

        b(kotlin.jvm.internal.G g10, InterfaceC1025e interfaceC1025e, Function2 function2) {
            this.f9167a = g10;
            this.f9168b = interfaceC1025e;
            this.f9169c = function2;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.m(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.m(r7, r0) == r1) goto L33;
         */
        @Override // Wb.InterfaceC1025e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object m(java.lang.Object r7, Ab.d r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof Wb.m.b.a
                if (r0 == 0) goto L13
                r0 = r8
                Wb.m$b$a r0 = (Wb.m.b.a) r0
                int r1 = r0.f9174e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f9174e = r1
                goto L18
            L13:
                Wb.m$b$a r0 = new Wb.m$b$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f9172c
                java.lang.Object r1 = Bb.b.e()
                int r2 = r0.f9174e
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                p293vb.s.b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.f9171b
                java.lang.Object r2 = r0.f9170a
                Wb.m$b r2 = (Wb.m.b) r2
                p293vb.s.b(r8)
                goto L6c
            L41:
                p293vb.s.b(r8)
                goto L59
            L45:
                p293vb.s.b(r8)
                kotlin.jvm.internal.G r8 = r6.f9167a
                boolean r8 = r8.f30991a
                if (r8 == 0) goto L5c
                Wb.e r8 = r6.f9168b
                r0.f9174e = r5
                java.lang.Object r7 = r8.m(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                vb.H r7 = p293vb.H.f36859a
                return r7
            L5c:
                kotlin.jvm.functions.Function2 r8 = r6.f9169c
                r0.f9170a = r6
                r0.f9171b = r7
                r0.f9174e = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                kotlin.jvm.internal.G r8 = r2.f9167a
                r8.f30991a = r5
                Wb.e r8 = r2.f9168b
                r2 = 0
                r0.f9170a = r2
                r0.f9171b = r2
                r0.f9174e = r3
                java.lang.Object r7 = r8.m(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                vb.H r7 = p293vb.H.f36859a
                return r7
            L8b:
                vb.H r7 = p293vb.H.f36859a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: Wb.m.b.m(java.lang.Object, Ab.d):java.lang.Object");
        }
    }

    public static final class c implements InterfaceC1024d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1024d f9175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2 f9176b;

        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f9177a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f9178b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f9180d;

            public a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f9177a = obj;
                this.f9178b |= androidx.customview.widget.a.INVALID_ID;
                return c.this.a(null, this);
            }
        }

        public c(InterfaceC1024d interfaceC1024d, Function2 function2) {
            this.f9175a = interfaceC1024d;
            this.f9176b = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Wb.InterfaceC1024d
        public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            a aVar;
            d dVar2;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i10 = aVar.f9178b;
                if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    aVar.f9178b = i10 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    aVar = new a(dVar);
                }
            } else {
                aVar = new a(dVar);
            }
            Object obj = aVar.f9177a;
            Object objE = Bb.b.e();
            int i11 = aVar.f9178b;
            if (i11 == 0) {
                p293vb.s.b(obj);
                InterfaceC1024d interfaceC1024d = this.f9175a;
                d dVar3 = new d(this.f9176b, interfaceC1025e);
                try {
                    aVar.f9180d = dVar3;
                    aVar.f9178b = 1;
                    if (interfaceC1024d.a(dVar3, aVar) == objE) {
                        return objE;
                    }
                } catch (Xb.a e10) {
                    e = e10;
                    dVar2 = dVar3;
                    Xb.l.a(e, dVar2);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar2 = (d) aVar.f9180d;
                try {
                    p293vb.s.b(obj);
                } catch (Xb.a e11) {
                    e = e11;
                    Xb.l.a(e, dVar2);
                }
            }
            return p293vb.H.f36859a;
        }
    }

    public static final class d implements InterfaceC1025e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f9181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1025e f9182b;

        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f9183a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f9184b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f9185c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f9187e;

            public a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f9184b = obj;
                this.f9185c |= androidx.customview.widget.a.INVALID_ID;
                return d.this.m(null, this);
            }
        }

        public d(Function2 function2, InterfaceC1025e interfaceC1025e) {
            this.f9181a = function2;
            this.f9182b = interfaceC1025e;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.m(r9, r0) == r1) goto L24;
         */
        @Override // Wb.InterfaceC1025e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object m(java.lang.Object r8, Ab.d r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof Wb.m.d.a
                if (r0 == 0) goto L13
                r0 = r9
                Wb.m$d$a r0 = (Wb.m.d.a) r0
                int r1 = r0.f9185c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f9185c = r1
                goto L18
            L13:
                Wb.m$d$a r0 = new Wb.m$d$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f9184b
                java.lang.Object r1 = Bb.b.e()
                int r2 = r0.f9185c
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.f9183a
                Wb.m$d r8 = (Wb.m.d) r8
                p293vb.s.b(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.f9187e
                java.lang.Object r2 = r0.f9183a
                Wb.m$d r2 = (Wb.m.d) r2
                p293vb.s.b(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                p293vb.s.b(r9)
                kotlin.jvm.functions.Function2 r9 = r7.f9181a
                r0.f9183a = r7
                r0.f9187e = r8
                r0.f9185c = r4
                r2 = 6
                kotlin.jvm.internal.AbstractC2193o.c(r2)
                java.lang.Object r9 = r9.invoke(r8, r0)
                r2 = 7
                kotlin.jvm.internal.AbstractC2193o.c(r2)
                if (r9 != r1) goto L60
                goto L7a
            L60:
                r2 = r9
                r9 = r8
                r8 = r7
            L63:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L7b
                Wb.e r2 = r8.f9182b
                r0.f9183a = r8
                r5 = 0
                r0.f9187e = r5
                r0.f9185c = r3
                java.lang.Object r9 = r2.m(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                vb.H r8 = p293vb.H.f36859a
                return r8
            L81:
                Xb.a r9 = new Xb.a
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: Wb.m.d.m(java.lang.Object, Ab.d):java.lang.Object");
        }
    }

    public static final InterfaceC1024d a(InterfaceC1024d interfaceC1024d, Function2 function2) {
        return new a(interfaceC1024d, function2);
    }

    public static final InterfaceC1024d b(InterfaceC1024d interfaceC1024d, Function2 function2) {
        return new c(interfaceC1024d, function2);
    }
}
