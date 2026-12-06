package Xb;

import Tb.AbstractC0932i;
import Tb.InterfaceC0956u0;
import Tb.K;
import Tb.L;
import Wb.InterfaceC1024d;
import Wb.InterfaceC1025e;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.J;
import p293vb.H;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Jb.n f9569e;

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9571b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC1025e f9573d;

        /* JADX INFO: renamed from: Xb.i$a$a, reason: collision with other inner class name */
        static final class C0198a implements InterfaceC1025e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ J f9574a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Tb.J f9575b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i f9576c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ InterfaceC1025e f9577d;

            /* JADX INFO: renamed from: Xb.i$a$a$a, reason: collision with other inner class name */
            static final class C0199a extends kotlin.coroutines.jvm.internal.l implements Function2 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f9578a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ i f9579b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ InterfaceC1025e f9580c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ Object f9581d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0199a(i iVar, InterfaceC1025e interfaceC1025e, Object obj, Ab.d dVar) {
                    super(2, dVar);
                    this.f9579b = iVar;
                    this.f9580c = interfaceC1025e;
                    this.f9581d = obj;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Ab.d create(Object obj, Ab.d dVar) {
                    return new C0199a(this.f9579b, this.f9580c, this.f9581d, dVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Tb.J j10, Ab.d dVar) {
                    return ((C0199a) create(j10, dVar)).invokeSuspend(H.f36859a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objE = Bb.b.e();
                    int i10 = this.f9578a;
                    if (i10 == 0) {
                        p293vb.s.b(obj);
                        Jb.n nVar = this.f9579b.f9569e;
                        InterfaceC1025e interfaceC1025e = this.f9580c;
                        Object obj2 = this.f9581d;
                        this.f9578a = 1;
                        if (nVar.invoke(interfaceC1025e, obj2, this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        p293vb.s.b(obj);
                    }
                    return H.f36859a;
                }
            }

            /* JADX INFO: renamed from: Xb.i$a$a$b */
            static final class b extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f9582a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f9583b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f9584c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                /* synthetic */ Object f9585d;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                int f9587f;

                b(Ab.d dVar) {
                    super(dVar);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f9585d = obj;
                    this.f9587f |= androidx.customview.widget.a.INVALID_ID;
                    return C0198a.this.m(null, this);
                }
            }

            C0198a(J j10, Tb.J j11, i iVar, InterfaceC1025e interfaceC1025e) {
                this.f9574a = j10;
                this.f9575b = j11;
                this.f9576c = iVar;
                this.f9577d = interfaceC1025e;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Wb.InterfaceC1025e
            public final Object m(Object obj, Ab.d dVar) {
                b bVar;
                C0198a c0198a;
                if (dVar instanceof b) {
                    bVar = (b) dVar;
                    int i10 = bVar.f9587f;
                    if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                        bVar.f9587f = i10 - androidx.customview.widget.a.INVALID_ID;
                    } else {
                        bVar = new b(dVar);
                    }
                } else {
                    bVar = new b(dVar);
                }
                Object obj2 = bVar.f9585d;
                Object objE = Bb.b.e();
                int i11 = bVar.f9587f;
                if (i11 == 0) {
                    p293vb.s.b(obj2);
                    InterfaceC0956u0 interfaceC0956u0 = (InterfaceC0956u0) this.f9574a.f30994a;
                    if (interfaceC0956u0 != null) {
                        interfaceC0956u0.a(new j());
                        bVar.f9582a = this;
                        bVar.f9583b = obj;
                        bVar.f9584c = interfaceC0956u0;
                        bVar.f9587f = 1;
                        if (interfaceC0956u0.d0(bVar) == objE) {
                            return objE;
                        }
                    }
                    c0198a = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = bVar.f9583b;
                    c0198a = (C0198a) bVar.f9582a;
                    p293vb.s.b(obj2);
                }
                c0198a.f9574a.f30994a = AbstractC0932i.d(c0198a.f9575b, null, L.UNDISPATCHED, new C0199a(c0198a.f9576c, c0198a.f9577d, obj, null), 1, null);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            super(2, dVar);
            this.f9573d = interfaceC1025e;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = i.this.new a(this.f9573d, dVar);
            aVar.f9571b = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Tb.J j10, Ab.d dVar) {
            return ((a) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f9570a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                Tb.J j10 = (Tb.J) this.f9571b;
                J j11 = new J();
                i iVar = i.this;
                InterfaceC1024d interfaceC1024d = iVar.f9565d;
                C0198a c0198a = new C0198a(j11, j10, iVar, this.f9573d);
                this.f9570a = 1;
                if (interfaceC1024d.a(c0198a, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
            }
            return H.f36859a;
        }
    }

    public /* synthetic */ i(Jb.n nVar, InterfaceC1024d interfaceC1024d, Ab.g gVar, int i10, Vb.a aVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, interfaceC1024d, (i11 & 4) != 0 ? Ab.h.f580a : gVar, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? Vb.a.SUSPEND : aVar);
    }

    @Override // Xb.e
    protected e h(Ab.g gVar, int i10, Vb.a aVar) {
        return new i(this.f9569e, this.f9565d, gVar, i10, aVar);
    }

    @Override // Xb.g
    protected Object r(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        Object objF = K.f(new a(interfaceC1025e, null), dVar);
        return objF == Bb.b.e() ? objF : H.f36859a;
    }

    public i(Jb.n nVar, InterfaceC1024d interfaceC1024d, Ab.g gVar, int i10, Vb.a aVar) {
        super(interfaceC1024d, gVar, i10, aVar);
        this.f9569e = nVar;
    }
}
