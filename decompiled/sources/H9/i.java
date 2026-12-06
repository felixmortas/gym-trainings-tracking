package H9;

import com.swmansion.rnscreens.r;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static final boolean a(r rVar) {
        q.g(rVar, "<this>");
        return rVar.getStackPresentation() == r.e.FORM_SHEET && rVar.getSheetDetents().size() == 1 && ((Number) AbstractC2399p.c0(rVar.getSheetDetents())).doubleValue() == -1.0d;
    }

    public static final boolean b(r rVar) {
        q.g(rVar, "<this>");
        return rVar.getStackPresentation() == r.e.FORM_SHEET;
    }
}
