package Wb;

import kotlin.jvm.functions.Function2;
import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
final class E implements B {

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ G f9094c;

        /* JADX INFO: renamed from: Wb.E$a$a, reason: collision with other inner class name */
        static final class C0186a implements InterfaceC1025e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlin.jvm.internal.G f9095a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC1025e f9096b;

            /* JADX INFO: renamed from: Wb.E$a$a$a, reason: collision with other inner class name */
            static final class C0187a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f9097a;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f9099c;

                C0187a(Ab.d dVar) {
                    super(dVar);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f9097a = obj;
                    this.f9099c |= androidx.customview.widget.a.INVALID_ID;
                    return C0186a.this.a(0, this);
                }
            }

            C0186a(kotlin.jvm.internal.G g10, InterfaceC1025e interfaceC1025e) {
                this.f9095a = g10;
                this.f9096b = interfaceC1025e;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object a(int i10, Ab.d dVar) {
                C0187a c0187a;
                if (dVar instanceof C0187a) {
                    c0187a = (C0187a) dVar;
                    int i11 = c0187a.f9099c;
                    if ((i11 & androidx.customview.widget.a.INVALID_ID) != 0) {
                        c0187a.f9099c = i11 - androidx.customview.widget.a.INVALID_ID;
                    } else {
                        c0187a = new C0187a(dVar);
                    }
                } else {
                    c0187a = new C0187a(dVar);
                }
                Object obj = c0187a.f9097a;
                Object objE = Bb.b.e();
                int i12 = c0187a.f9099c;
                if (i12 == 0) {
                    p293vb.s.b(obj);
                    if (i10 > 0) {
                        kotlin.jvm.internal.G g10 = this.f9095a;
                        if (!g10.f30991a) {
                            g10.f30991a = true;
                            InterfaceC1025e interfaceC1025e = this.f9096b;
                            z zVar = z.START;
                            c0187a.f9099c = 1;
                            if (interfaceC1025e.m(zVar, c0187a) == objE) {
                                return objE;
                            }
                        }
                    }
                    return p293vb.H.f36859a;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
                return p293vb.H.f36859a;
            }

            @Override // Wb.InterfaceC1025e
            public /* bridge */ /* synthetic */ Object m(Object obj, Ab.d dVar) {
                return a(((Number) obj).intValue(), dVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(G g10, Ab.d dVar) {
            super(2, dVar);
            this.f9094c = g10;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            return ((a) create(interfaceC1025e, dVar)).invokeSuspend(p293vb.H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = new a(this.f9094c, dVar);
            aVar.f9093b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f9092a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                InterfaceC1025e interfaceC1025e = (InterfaceC1025e) this.f9093b;
                kotlin.jvm.internal.G g10 = new kotlin.jvm.internal.G();
                G g11 = this.f9094c;
                C0186a c0186a = new C0186a(g10, interfaceC1025e);
                this.f9092a = 1;
                if (g11.a(c0186a, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj);
            }
            throw new C2330h();
        }
    }

    @Override // Wb.B
    public InterfaceC1024d a(G g10) {
        return AbstractC1026f.o(new a(g10, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
