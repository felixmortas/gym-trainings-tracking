package R8;

import Rb.m;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public enum d {
    DIRECT,
    INDIRECT,
    UNATTRIBUTED,
    DISABLED;

    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    public static final a Companion = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final d a(String str) {
            d dVar;
            if (str != null) {
                d[] dVarArrValues = d.values();
                int length = dVarArrValues.length - 1;
                if (length < 0) {
                    dVar = null;
                    break;
                }
                while (true) {
                    int i10 = length - 1;
                    dVar = dVarArrValues[length];
                    if (m.x(dVar.name(), str, true)) {
                        break;
                    }
                    if (i10 < 0) {
                        dVar = null;
                        break;
                    }
                    length = i10;
                }
                if (dVar != null) {
                    return dVar;
                }
            }
            return d.UNATTRIBUTED;
        }

        private a() {
        }
    }

    public final boolean b() {
        return c() || f();
    }

    public final boolean c() {
        return this == DIRECT;
    }

    public final boolean e() {
        return this == DISABLED;
    }

    public final boolean f() {
        return this == INDIRECT;
    }

    public final boolean g() {
        return this == UNATTRIBUTED;
    }
}
