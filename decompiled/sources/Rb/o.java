package Rb;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p306wb.AbstractC2399p;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o extends n {

    static final class a extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f6559a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            kotlin.jvm.internal.q.g(line, "line");
            return line;
        }
    }

    static final class b extends kotlin.jvm.internal.r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6560a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f6560a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            kotlin.jvm.internal.q.g(line, "line");
            return this.f6560a + line;
        }
    }

    private static final Function1 b(String str) {
        return str.length() == 0 ? a.f6559a : new b(str);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    private static final int c(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (!AbstractC0865b.c(str.charAt(i10))) {
                if (i10 == -1) {
                    return str.length();
                }
                return i10;
            }
            i10++;
        }
        i10 = -1;
        if (i10 == -1) {
            return str.length();
        }
        return i10;
    }

    public static final String d(String str, String newIndent) {
        String str2;
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(newIndent, "newIndent");
        List listI0 = w.i0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI0) {
            if (!w.b0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(c((String) it.next())));
        }
        Integer num = (Integer) AbstractC2399p.o0(arrayList2);
        int i10 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listI0.size());
        Function1 function1B = b(newIndent);
        int iM = AbstractC2399p.m(listI0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listI0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC2399p.t();
            }
            String str3 = (String) obj2;
            if ((i10 == 0 || i10 == iM) && w.b0(str3)) {
                str3 = null;
            } else {
                String strV0 = y.V0(str3, iIntValue);
                if (strV0 != null && (str2 = (String) function1B.invoke(strV0)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i10 = i11;
        }
        String string = ((StringBuilder) p306wb.z.h0(arrayList3, new StringBuilder(length), (124 & 2) != 0 ? ", " : ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    public static final String e(String str, String newIndent, String marginPrefix) {
        String str2;
        String str3;
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(newIndent, "newIndent");
        kotlin.jvm.internal.q.g(marginPrefix, "marginPrefix");
        if (w.b0(marginPrefix)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listI0 = w.i0(str);
        int length = str.length() + (newIndent.length() * listI0.size());
        Function1 function1B = b(newIndent);
        int iM = AbstractC2399p.m(listI0);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listI0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC2399p.t();
            }
            String str4 = (String) obj;
            String strSubstring = null;
            if ((i10 == 0 || i10 == iM) && w.b0(str4)) {
                str2 = marginPrefix;
                str4 = null;
            } else {
                int length2 = str4.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!AbstractC0865b.c(str4.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    str2 = marginPrefix;
                } else {
                    int i13 = i12;
                    str2 = marginPrefix;
                    if (v.H(str4, str2, i13, false, 4, null)) {
                        int length3 = str2.length() + i13;
                        kotlin.jvm.internal.q.e(str4, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str4.substring(length3);
                        kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str3 = (String) function1B.invoke(strSubstring)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
            i10 = i11;
            marginPrefix = str2;
        }
        String string = ((StringBuilder) p306wb.z.h0(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        kotlin.jvm.internal.q.f(string, "toString(...)");
        return string;
    }

    public static String f(String str) {
        kotlin.jvm.internal.q.g(str, "<this>");
        return d(str, "");
    }

    public static final String g(String str, String marginPrefix) {
        kotlin.jvm.internal.q.g(str, "<this>");
        kotlin.jvm.internal.q.g(marginPrefix, "marginPrefix");
        return e(str, "", marginPrefix);
    }

    public static /* synthetic */ String h(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = com.amazon.a.a.o.b.f.f17906c;
        }
        return g(str, str2);
    }
}
