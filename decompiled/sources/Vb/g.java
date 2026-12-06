package Vb;

import com.facebook.react.uimanager.ViewDefaults;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static final d a(int i10, a aVar, Function1 function1) {
        if (i10 == -2) {
            return aVar == a.SUSPEND ? new b(d.f8848O.a(), function1) : new o(1, aVar, function1);
        }
        if (i10 == -1) {
            if (aVar == a.SUSPEND) {
                return new o(1, a.DROP_OLDEST, function1);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return aVar == a.SUSPEND ? new b(0, function1) : new o(1, aVar, function1);
        }
        if (i10 != Integer.MAX_VALUE) {
            return aVar == a.SUSPEND ? new b(i10, function1) : new o(i10, aVar, function1);
        }
        return new b(ViewDefaults.NUMBER_OF_LINES, function1);
    }

    public static /* synthetic */ d b(int i10, a aVar, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        return a(i10, aVar, function1);
    }
}
