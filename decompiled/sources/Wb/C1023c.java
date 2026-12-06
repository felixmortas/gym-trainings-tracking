package Wb;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Wb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C1023c implements InterfaceC1024d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1024d f9127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f9128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f9129c;

    /* JADX INFO: renamed from: Wb.c$a */
    static final class a implements InterfaceC1025e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.J f9131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1025e f9132c;

        /* JADX INFO: renamed from: Wb.c$a$a, reason: collision with other inner class name */
        static final class C0189a extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            /* synthetic */ Object f9133a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f9135c;

            C0189a(Ab.d dVar) {
                super(dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f9133a = obj;
                this.f9135c |= androidx.customview.widget.a.INVALID_ID;
                return a.this.m(null, this);
            }
        }

        a(kotlin.jvm.internal.J j10, InterfaceC1025e interfaceC1025e) {
            this.f9131b = j10;
            this.f9132c = interfaceC1025e;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // Wb.InterfaceC1025e
        public final Object m(Object obj, Ab.d dVar) {
            C0189a c0189a;
            if (dVar instanceof C0189a) {
                c0189a = (C0189a) dVar;
                int i10 = c0189a.f9135c;
                if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                    c0189a.f9135c = i10 - androidx.customview.widget.a.INVALID_ID;
                } else {
                    c0189a = new C0189a(dVar);
                }
            } else {
                c0189a = new C0189a(dVar);
            }
            Object obj2 = c0189a.f9133a;
            Object objE = Bb.b.e();
            int i11 = c0189a.f9135c;
            if (i11 == 0) {
                p293vb.s.b(obj2);
                Object objInvoke = C1023c.this.f9128b.invoke(obj);
                Object obj3 = this.f9131b.f30994a;
                if (obj3 != Xb.p.f9593a && ((Boolean) C1023c.this.f9129c.invoke(obj3, objInvoke)).booleanValue()) {
                    return p293vb.H.f36859a;
                }
                this.f9131b.f30994a = objInvoke;
                InterfaceC1025e interfaceC1025e = this.f9132c;
                c0189a.f9135c = 1;
                if (interfaceC1025e.m(obj, c0189a) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p293vb.s.b(obj2);
            }
            return p293vb.H.f36859a;
        }
    }

    public C1023c(InterfaceC1024d interfaceC1024d, Function1 function1, Function2 function2) {
        this.f9127a = interfaceC1024d;
        this.f9128b = function1;
        this.f9129c = function2;
    }

    @Override // Wb.InterfaceC1024d
    public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        kotlin.jvm.internal.J j10 = new kotlin.jvm.internal.J();
        j10.f30994a = Xb.p.f9593a;
        Object objA = this.f9127a.a(new a(j10, interfaceC1025e), dVar);
        return objA == Bb.b.e() ? objA : p293vb.H.f36859a;
    }
}
