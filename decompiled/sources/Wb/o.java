package Wb;

import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC2193o;

/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class o {

    public static final class a implements InterfaceC1025e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f9193a;

        public a(kotlin.jvm.internal.J j10) {
            this.f9193a = j10;
        }

        @Override // Wb.InterfaceC1025e
        public Object m(Object obj, Ab.d dVar) {
            this.f9193a.f30994a = obj;
            throw new Xb.a(this);
        }
    }

    public static final class b implements InterfaceC1025e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2 f9194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f9195b;

        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f9196a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f9197b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f9198c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f9200e;

            public a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f9197b = obj;
                this.f9198c |= androidx.customview.widget.a.INVALID_ID;
                return b.this.m(null, this);
            }
        }

        public b(Function2 function2, kotlin.jvm.internal.J j10) {
            this.f9194a = function2;
            this.f9195b = j10;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Wb.InterfaceC1025e
        public Object m(Object obj, Ab.d dVar) {
            a aVar;
            b bVar;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i10 = aVar.f9198c;
                if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    aVar.f9198c = i10 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    aVar = new a(dVar);
                }
            } else {
                aVar = new a(dVar);
            }
            Object objInvoke = aVar.f9197b;
            Object objE = Bb.b.e();
            int i11 = aVar.f9198c;
            if (i11 == 0) {
                p293vb.s.b(objInvoke);
                Function2 function2 = this.f9194a;
                aVar.f9196a = this;
                aVar.f9200e = obj;
                aVar.f9198c = 1;
                AbstractC2193o.c(6);
                objInvoke = function2.invoke(obj, aVar);
                AbstractC2193o.c(7);
                if (objInvoke == objE) {
                    return objE;
                }
                bVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.f9200e;
                bVar = (b) aVar.f9196a;
                p293vb.s.b(objInvoke);
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return p293vb.H.f36859a;
            }
            bVar.f9195b.f30994a = obj;
            throw new Xb.a(bVar);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9201a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9203c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9204d;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9203c = obj;
            this.f9204d |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1026f.m(null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f9208d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9209e;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9208d = obj;
            this.f9209e |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1026f.n(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(InterfaceC1024d interfaceC1024d, Ab.d dVar) {
        c cVar;
        kotlin.jvm.internal.J j10;
        Xb.a e10;
        InterfaceC1025e interfaceC1025e;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f9204d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f9204d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object obj = cVar.f9203c;
        Object objE = Bb.b.e();
        int i11 = cVar.f9204d;
        if (i11 == 0) {
            p293vb.s.b(obj);
            kotlin.jvm.internal.J j11 = new kotlin.jvm.internal.J();
            j11.f30994a = Xb.p.f9593a;
            InterfaceC1025e aVar = new a(j11);
            try {
                cVar.f9201a = j11;
                cVar.f9202b = aVar;
                cVar.f9204d = 1;
                if (interfaceC1024d.a(aVar, cVar) == objE) {
                    return objE;
                }
                j10 = j11;
            } catch (Xb.a e11) {
                j10 = j11;
                e10 = e11;
                interfaceC1025e = aVar;
                Xb.l.a(e10, interfaceC1025e);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1025e = (a) cVar.f9202b;
            j10 = (kotlin.jvm.internal.J) cVar.f9201a;
            try {
                p293vb.s.b(obj);
            } catch (Xb.a e12) {
                e10 = e12;
                Xb.l.a(e10, interfaceC1025e);
            }
        }
        Object obj2 = j10.f30994a;
        if (obj2 != Xb.p.f9593a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(InterfaceC1024d interfaceC1024d, Function2 function2, Ab.d dVar) {
        d dVar2;
        Function2 function3;
        kotlin.jvm.internal.J j10;
        Xb.a e10;
        InterfaceC1025e interfaceC1025e;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f9209e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f9209e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object obj = dVar2.f9208d;
        Object objE = Bb.b.e();
        int i11 = dVar2.f9209e;
        if (i11 == 0) {
            p293vb.s.b(obj);
            kotlin.jvm.internal.J j11 = new kotlin.jvm.internal.J();
            j11.f30994a = Xb.p.f9593a;
            InterfaceC1025e bVar = new b(function2, j11);
            try {
                dVar2.f9205a = function2;
                dVar2.f9206b = j11;
                dVar2.f9207c = bVar;
                dVar2.f9209e = 1;
                if (interfaceC1024d.a(bVar, dVar2) == objE) {
                    return objE;
                }
                function3 = function2;
                j10 = j11;
            } catch (Xb.a e11) {
                function3 = function2;
                j10 = j11;
                e10 = e11;
                interfaceC1025e = bVar;
                Xb.l.a(e10, interfaceC1025e);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1025e = (b) dVar2.f9207c;
            j10 = (kotlin.jvm.internal.J) dVar2.f9206b;
            function3 = (Function2) dVar2.f9205a;
            try {
                p293vb.s.b(obj);
            } catch (Xb.a e12) {
                e10 = e12;
                Xb.l.a(e10, interfaceC1025e);
            }
        }
        Object obj2 = j10.f30994a;
        if (obj2 != Xb.p.f9593a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + function3);
    }
}
