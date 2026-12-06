package R8;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public enum c {
    IAM("iam"),
    NOTIFICATION("notification");

    private final String nameValue;
    private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());
    public static final a Companion = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a(String str) {
            c cVar;
            if (str != null) {
                c[] cVarArrValues = c.values();
                int length = cVarArrValues.length - 1;
                if (length < 0) {
                    cVar = null;
                    break;
                }
                while (true) {
                    int i10 = length - 1;
                    cVar = cVarArrValues[length];
                    if (cVar.b(str)) {
                        break;
                    }
                    if (i10 < 0) {
                        cVar = null;
                        break;
                    }
                    length = i10;
                }
                if (cVar != null) {
                    return cVar;
                }
            }
            return c.NOTIFICATION;
        }

        private a() {
        }
    }

    c(String str) {
        this.nameValue = str;
    }

    public final boolean b(String otherName) {
        q.g(otherName, "otherName");
        return q.b(this.nameValue, otherName);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.nameValue;
    }
}
