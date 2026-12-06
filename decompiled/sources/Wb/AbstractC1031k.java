package Wb;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Wb.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC1031k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1 f9143a = b.f9146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function2 f9144b = a.f9145a;

    /* JADX INFO: renamed from: Wb.k$a */
    static final class a extends kotlin.jvm.internal.r implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9145a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(kotlin.jvm.internal.q.b(obj, obj2));
        }
    }

    public static final InterfaceC1024d a(InterfaceC1024d interfaceC1024d) {
        return interfaceC1024d instanceof G ? interfaceC1024d : b(interfaceC1024d, f9143a, f9144b);
    }

    private static final InterfaceC1024d b(InterfaceC1024d interfaceC1024d, Function1 function1, Function2 function2) {
        if (interfaceC1024d instanceof C1023c) {
            C1023c c1023c = (C1023c) interfaceC1024d;
            if (c1023c.f9128b == function1 && c1023c.f9129c == function2) {
                return interfaceC1024d;
            }
        }
        return new C1023c(interfaceC1024d, function1, function2);
    }

    /* JADX INFO: renamed from: Wb.k$b */
    static final class b extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9146a = new b();

        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return obj;
        }
    }
}
