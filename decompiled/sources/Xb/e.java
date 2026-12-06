package Xb;

import Tb.J;
import Tb.K;
import Tb.L;
import Tb.N;
import Wb.AbstractC1026f;
import Wb.InterfaceC1024d;
import Wb.InterfaceC1025e;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ab.g f9555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Vb.a f9557c;

    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9558a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9559b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC1025e f9560c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f9561d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1025e interfaceC1025e, e eVar, Ab.d dVar) {
            super(2, dVar);
            this.f9560c = interfaceC1025e;
            this.f9561d = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            a aVar = new a(this.f9560c, this.f9561d, dVar);
            aVar.f9559b = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((a) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f9558a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                J j10 = (J) this.f9559b;
                InterfaceC1025e interfaceC1025e = this.f9560c;
                Vb.s sVarN = this.f9561d.n(j10);
                this.f9558a = 1;
                if (AbstractC1026f.j(interfaceC1025e, sVarN, this) == objE) {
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

    static final class b extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9563b;

        b(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Vb.r rVar, Ab.d dVar) {
            return ((b) create(rVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            b bVar = e.this.new b(dVar);
            bVar.f9563b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f9562a;
            if (i10 == 0) {
                p293vb.s.b(obj);
                Vb.r rVar = (Vb.r) this.f9563b;
                e eVar = e.this;
                this.f9562a = 1;
                if (eVar.g(rVar, this) == objE) {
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

    public e(Ab.g gVar, int i10, Vb.a aVar) {
        this.f9555a = gVar;
        this.f9556b = i10;
        this.f9557c = aVar;
    }

    static /* synthetic */ Object f(e eVar, InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        Object objF = K.f(new a(interfaceC1025e, eVar, null), dVar);
        return objF == Bb.b.e() ? objF : H.f36859a;
    }

    @Override // Wb.InterfaceC1024d
    public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
        return f(this, interfaceC1025e, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // Xb.m
    public InterfaceC1024d b(Ab.g gVar, int i10, Vb.a aVar) {
        Ab.g gVarI0 = gVar.i0(this.f9555a);
        if (aVar == Vb.a.SUSPEND) {
            int i11 = this.f9556b;
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = ViewDefaults.NUMBER_OF_LINES;
                        }
                    }
                }
            }
            aVar = this.f9557c;
        }
        return (kotlin.jvm.internal.q.b(gVarI0, this.f9555a) && i10 == this.f9556b && aVar == this.f9557c) ? this : h(gVarI0, i10, aVar);
    }

    protected String e() {
        return null;
    }

    protected abstract Object g(Vb.r rVar, Ab.d dVar);

    protected abstract e h(Ab.g gVar, int i10, Vb.a aVar);

    public InterfaceC1024d i() {
        return null;
    }

    public final Function2 l() {
        return new b(null);
    }

    public final int m() {
        int i10 = this.f9556b;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    public Vb.s n(J j10) {
        return Vb.p.b(j10, this.f9555a, m(), this.f9557c, L.ATOMIC, null, l(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strE = e();
        if (strE != null) {
            arrayList.add(strE);
        }
        if (this.f9555a != Ab.h.f580a) {
            arrayList.add("context=" + this.f9555a);
        }
        if (this.f9556b != -3) {
            arrayList.add("capacity=" + this.f9556b);
        }
        if (this.f9557c != Vb.a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f9557c);
        }
        return N.a(this) + '[' + AbstractC2399p.k0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
