package Wb;

import Tb.AbstractC0928g;
import Tb.InterfaceC0956u0;
import Tb.L;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class p {

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9210a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ B f9211b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1024d f9212c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ q f9213d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f9214e;

        /* JADX INFO: renamed from: Wb.p$a$a, reason: collision with other inner class name */
        static final class C0190a extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f9215a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ int f9216b;

            C0190a(Ab.d dVar) {
                super(2, dVar);
            }

            public final Object a(int i10, Ab.d dVar) {
                return ((C0190a) create(Integer.valueOf(i10), dVar)).invokeSuspend(p293vb.H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                C0190a c0190a = new C0190a(dVar);
                c0190a.f9216b = ((Number) obj).intValue();
                return c0190a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Number) obj).intValue(), (Ab.d) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Bb.b.e();
                if (this.f9215a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                return kotlin.coroutines.jvm.internal.b.a(this.f9216b > 0);
            }
        }

        static final class b extends kotlin.coroutines.jvm.internal.l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f9217a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f9218b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ InterfaceC1024d f9219c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ q f9220d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Object f9221e;

            /* JADX INFO: renamed from: Wb.p$a$b$a, reason: collision with other inner class name */
            public /* synthetic */ class C0191a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f9222a;

                static {
                    int[] iArr = new int[z.values().length];
                    try {
                        iArr[z.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[z.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[z.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f9222a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(InterfaceC1024d interfaceC1024d, q qVar, Object obj, Ab.d dVar) {
                super(2, dVar);
                this.f9219c = interfaceC1024d;
                this.f9220d = qVar;
                this.f9221e = obj;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(z zVar, Ab.d dVar) {
                return ((b) create(zVar, dVar)).invokeSuspend(p293vb.H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                b bVar = new b(this.f9219c, this.f9220d, this.f9221e, dVar);
                bVar.f9218b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Bb.b.e();
                int i10 = this.f9217a;
                if (i10 == 0) {
                    p293vb.s.b(obj);
                    int i11 = C0191a.f9222a[((z) this.f9218b).ordinal()];
                    if (i11 == 1) {
                        InterfaceC1024d interfaceC1024d = this.f9219c;
                        q qVar = this.f9220d;
                        this.f9217a = 1;
                        if (interfaceC1024d.a(qVar, this) == objE) {
                            return objE;
                        }
                    } else if (i11 == 3) {
                        Object obj2 = this.f9221e;
                        if (obj2 == x.f9248a) {
                            this.f9220d.k();
                        } else {
                            this.f9220d.c(obj2);
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p293vb.s.b(obj);
                }
                return p293vb.H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(B b10, InterfaceC1024d interfaceC1024d, q qVar, Object obj, Ab.d dVar) {
            super(2, dVar);
            this.f9211b = b10;
            this.f9212c = interfaceC1024d;
            this.f9213d = qVar;
            this.f9214e = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new a(this.f9211b, this.f9212c, this.f9213d, this.f9214e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Tb.J j10, Ab.d dVar) {
            return ((a) create(j10, dVar)).invokeSuspend(p293vb.H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (Wb.AbstractC1026f.f(r8, r1, r7) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r7.f9210a
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L25
                if (r1 == r5) goto L21
                if (r1 == r4) goto L1d
                if (r1 == r3) goto L21
                if (r1 != r2) goto L15
                goto L21
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                p293vb.s.b(r8)
                goto L5c
            L21:
                p293vb.s.b(r8)
                goto L8d
            L25:
                p293vb.s.b(r8)
                Wb.B r8 = r7.f9211b
                Wb.B$a r1 = Wb.B.f9088a
                Wb.B r6 = r1.a()
                if (r8 != r6) goto L3f
                Wb.d r8 = r7.f9212c
                Wb.q r1 = r7.f9213d
                r7.f9210a = r5
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L3f:
                Wb.B r8 = r7.f9211b
                Wb.B r1 = r1.b()
                r5 = 0
                if (r8 != r1) goto L69
                Wb.q r8 = r7.f9213d
                Wb.G r8 = r8.d()
                Wb.p$a$a r1 = new Wb.p$a$a
                r1.<init>(r5)
                r7.f9210a = r4
                java.lang.Object r8 = Wb.AbstractC1026f.n(r8, r1, r7)
                if (r8 != r0) goto L5c
                goto L8c
            L5c:
                Wb.d r8 = r7.f9212c
                Wb.q r1 = r7.f9213d
                r7.f9210a = r3
                java.lang.Object r8 = r8.a(r1, r7)
                if (r8 != r0) goto L8d
                goto L8c
            L69:
                Wb.B r8 = r7.f9211b
                Wb.q r1 = r7.f9213d
                Wb.G r1 = r1.d()
                Wb.d r8 = r8.a(r1)
                Wb.d r8 = Wb.AbstractC1026f.h(r8)
                Wb.p$a$b r1 = new Wb.p$a$b
                Wb.d r3 = r7.f9212c
                Wb.q r4 = r7.f9213d
                java.lang.Object r6 = r7.f9214e
                r1.<init>(r3, r4, r6, r5)
                r7.f9210a = r2
                java.lang.Object r8 = Wb.AbstractC1026f.f(r8, r1, r7)
                if (r8 != r0) goto L8d
            L8c:
                return r0
            L8d:
                vb.H r8 = p293vb.H.f36859a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: Wb.p.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final G a(r rVar) {
        return new t(rVar, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    private static final A b(InterfaceC1024d interfaceC1024d, int i10) {
        Xb.e eVar;
        InterfaceC1024d interfaceC1024dI;
        int iD = Ob.k.d(i10, Vb.d.f8848O.a()) - i10;
        if (!(interfaceC1024d instanceof Xb.e) || (interfaceC1024dI = (eVar = (Xb.e) interfaceC1024d).i()) == null) {
            return new A(interfaceC1024d, iD, Vb.a.SUSPEND, Ab.h.f580a);
        }
        int i11 = eVar.f9556b;
        if (i11 != -3 && i11 != -2 && i11 != 0) {
            iD = i11;
        } else if (eVar.f9557c == Vb.a.SUSPEND) {
            if (i11 == 0) {
                iD = 0;
            }
        } else if (i10 == 0) {
            iD = 1;
        } else {
            iD = 0;
        }
        return new A(interfaceC1024dI, iD, eVar.f9557c, eVar.f9555a);
    }

    private static final InterfaceC0956u0 c(Tb.J j10, Ab.g gVar, InterfaceC1024d interfaceC1024d, q qVar, B b10, Object obj) {
        return AbstractC0928g.c(j10, gVar, kotlin.jvm.internal.q.b(b10, B.f9088a.a()) ? L.DEFAULT : L.UNDISPATCHED, new a(b10, interfaceC1024d, qVar, obj, null));
    }

    public static final v d(InterfaceC1024d interfaceC1024d, Tb.J j10, B b10, int i10) {
        A aB = b(interfaceC1024d, i10);
        q qVarA = x.a(i10, aB.f9085b, aB.f9086c);
        return new s(qVarA, c(j10, aB.f9087d, aB.f9084a, qVarA, b10, x.f9248a));
    }
}
