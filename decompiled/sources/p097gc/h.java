package p097gc;

import Rb.m;
import ic.i0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28833a = new a();

        a() {
            super(1);
        }

        public final void invoke(p097gc.a aVar) {
            q.g(aVar, "$this$null");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((p097gc.a) obj);
            return H.f36859a;
        }
    }

    public static final e a(String serialName, d kind) {
        q.g(serialName, "serialName");
        q.g(kind, "kind");
        if (m.b0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        return i0.a(serialName, kind);
    }

    public static final e b(String serialName, e[] typeParameters, Function1 builderAction) {
        q.g(serialName, "serialName");
        q.g(typeParameters, "typeParameters");
        q.g(builderAction, "builderAction");
        if (m.b0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        p097gc.a aVar = new p097gc.a(serialName);
        builderAction.invoke(aVar);
        return new f(serialName, j.a.f28836a, aVar.f().size(), AbstractC2392i.f0(typeParameters), aVar);
    }

    public static final e c(String serialName, i kind, e[] typeParameters, Function1 builder) {
        q.g(serialName, "serialName");
        q.g(kind, "kind");
        q.g(typeParameters, "typeParameters");
        q.g(builder, "builder");
        if (m.b0(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (q.b(kind, j.a.f28836a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        p097gc.a aVar = new p097gc.a(serialName);
        builder.invoke(aVar);
        return new f(serialName, kind, aVar.f().size(), AbstractC2392i.f0(typeParameters), aVar);
    }

    public static /* synthetic */ e d(String str, i iVar, e[] eVarArr, Function1 function1, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function1 = a.f28833a;
        }
        return c(str, iVar, eVarArr, function1);
    }
}
