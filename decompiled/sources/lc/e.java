package lc;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ p069ec.b c(e eVar, Pb.c cVar, List list, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i10 & 2) != 0) {
            list = AbstractC2399p.k();
        }
        return eVar.b(cVar, list);
    }

    public abstract void a(h hVar);

    public abstract p069ec.b b(Pb.c cVar, List list);

    public abstract p069ec.a d(Pb.c cVar, String str);

    public abstract p069ec.h e(Pb.c cVar, Object obj);

    private e() {
    }
}
