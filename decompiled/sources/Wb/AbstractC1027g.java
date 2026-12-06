package Wb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Wb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC1027g {

    /* JADX INFO: renamed from: Wb.g$a */
    public static final class a implements InterfaceC1024d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f9136a;

        public a(Object obj) {
            this.f9136a = obj;
        }

        @Override // Wb.InterfaceC1024d
        public Object a(InterfaceC1025e interfaceC1025e, Ab.d dVar) {
            Object objM = interfaceC1025e.m(this.f9136a, dVar);
            return objM == Bb.b.e() ? objM : p293vb.H.f36859a;
        }
    }

    public static final InterfaceC1024d a(Function2 function2) {
        return new C1022b(function2, null, 0, null, 14, null);
    }

    public static final InterfaceC1024d b(Function2 function2) {
        return new u(function2);
    }

    public static final InterfaceC1024d c(Object obj) {
        return new a(obj);
    }
}
