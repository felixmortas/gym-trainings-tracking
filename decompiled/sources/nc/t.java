package nc;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.jvm.internal.AbstractC2180b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements Iterable, Kb.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f32967b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f32968a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f32969a = new ArrayList(20);

        public final a a(String name, String value) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(value, "value");
            b bVar = t.f32967b;
            bVar.d(name);
            bVar.e(value, name);
            c(name, value);
            return this;
        }

        public final a b(String line) {
            kotlin.jvm.internal.q.g(line, "line");
            int iY = Rb.m.Y(line, ':', 1, false, 4, null);
            if (iY != -1) {
                String strSubstring = line.substring(0, iY);
                kotlin.jvm.internal.q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = line.substring(iY + 1);
                kotlin.jvm.internal.q.f(strSubstring2, "this as java.lang.String).substring(startIndex)");
                c(strSubstring, strSubstring2);
                return this;
            }
            if (line.charAt(0) != ':') {
                c("", line);
                return this;
            }
            String strSubstring3 = line.substring(1);
            kotlin.jvm.internal.q.f(strSubstring3, "this as java.lang.String).substring(startIndex)");
            c("", strSubstring3);
            return this;
        }

        public final a c(String name, String value) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(value, "value");
            this.f32969a.add(name);
            this.f32969a.add(Rb.m.U0(value).toString());
            return this;
        }

        public final a d(String name, String value) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(value, "value");
            t.f32967b.d(name);
            c(name, value);
            return this;
        }

        public final t e() {
            return new t((String[]) this.f32969a.toArray(new String[0]), null);
        }

        public final String f(String name) {
            kotlin.jvm.internal.q.g(name, "name");
            int size = this.f32969a.size() - 2;
            int iC = Db.c.c(size, 0, -2);
            if (iC > size) {
                return null;
            }
            while (!Rb.m.x(name, (String) this.f32969a.get(size), true)) {
                if (size == iC) {
                    return null;
                }
                size -= 2;
            }
            return (String) this.f32969a.get(size + 1);
        }

        public final List g() {
            return this.f32969a;
        }

        public final a h(String name) {
            kotlin.jvm.internal.q.g(name, "name");
            int i10 = 0;
            while (i10 < this.f32969a.size()) {
                if (Rb.m.x(name, (String) this.f32969a.get(i10), true)) {
                    this.f32969a.remove(i10);
                    this.f32969a.remove(i10);
                    i10 -= 2;
                }
                i10 += 2;
            }
            return this;
        }

        public final a i(String name, String value) {
            kotlin.jvm.internal.q.g(name, "name");
            kotlin.jvm.internal.q.g(value, "value");
            b bVar = t.f32967b;
            bVar.d(name);
            bVar.e(value, name);
            h(name);
            c(name, value);
            return this;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(oc.e.t("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i10), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str, String str2) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(oc.e.t("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i10), str2));
                    sb2.append(oc.e.H(str2) ? "" : ": " + str);
                    throw new IllegalArgumentException(sb2.toString().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(String[] strArr, String str) {
            int length = strArr.length - 2;
            int iC = Db.c.c(length, 0, -2);
            if (iC > length) {
                return null;
            }
            while (!Rb.m.x(str, strArr[length], true)) {
                if (length == iC) {
                    return null;
                }
                length -= 2;
            }
            return strArr[length + 1];
        }

        public final t g(Map map) {
            kotlin.jvm.internal.q.g(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i10 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                String string = Rb.m.U0(str).toString();
                String string2 = Rb.m.U0(str2).toString();
                d(string);
                e(string2, string);
                strArr[i10] = string;
                strArr[i10 + 1] = string2;
                i10 += 2;
            }
            return new t(strArr, null);
        }

        public final t h(String... namesAndValues) {
            kotlin.jvm.internal.q.g(namesAndValues, "namesAndValues");
            if (namesAndValues.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr = (String[]) namesAndValues.clone();
            int length = strArr.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr[i11];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr[i11] = Rb.m.U0(str).toString();
            }
            int iC = Db.c.c(0, strArr.length - 1, 2);
            if (iC >= 0) {
                while (true) {
                    String str2 = strArr[i10];
                    String str3 = strArr[i10 + 1];
                    d(str2);
                    e(str3, str2);
                    if (i10 == iC) {
                        break;
                    }
                    i10 += 2;
                }
            }
            return new t(strArr, null);
        }

        private b() {
        }
    }

    public /* synthetic */ t(String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr);
    }

    public static final t g(Map map) {
        return f32967b.g(map);
    }

    public final String b(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        return f32967b.f(this.f32968a, name);
    }

    public final String c(int i10) {
        return this.f32968a[i10 * 2];
    }

    public final Set e() {
        TreeSet treeSet = new TreeSet(Rb.m.y(N.f30998a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            treeSet.add(c(i10));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        kotlin.jvm.internal.q.f(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    public boolean equals(Object obj) {
        return (obj instanceof t) && Arrays.equals(this.f32968a, ((t) obj).f32968a);
    }

    public final a f() {
        a aVar = new a();
        AbstractC2399p.z(aVar.g(), this.f32968a);
        return aVar;
    }

    public final Map h() {
        TreeMap treeMap = new TreeMap(Rb.m.y(N.f30998a));
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strC = c(i10);
            Locale US = Locale.US;
            kotlin.jvm.internal.q.f(US, "US");
            String lowerCase = strC.toLowerCase(US);
            kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(i(i10));
        }
        return treeMap;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f32968a);
    }

    public final String i(int i10) {
        return this.f32968a[(i10 * 2) + 1];
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        p293vb.q[] qVarArr = new p293vb.q[size];
        for (int i10 = 0; i10 < size; i10++) {
            qVarArr[i10] = p293vb.w.a(c(i10), i(i10));
        }
        return AbstractC2180b.a(qVarArr);
    }

    public final List l(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i10 = 0; i10 < size; i10++) {
            if (Rb.m.x(name, c(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(i(i10));
            }
        }
        if (arrayList == null) {
            return AbstractC2399p.k();
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        kotlin.jvm.internal.q.f(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    public final int size() {
        return this.f32968a.length / 2;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            String strC = c(i10);
            String strI = i(i10);
            sb2.append(strC);
            sb2.append(": ");
            if (oc.e.H(strC)) {
                strI = "██";
            }
            sb2.append(strI);
            sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.q.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private t(String[] strArr) {
        this.f32968a = strArr;
    }
}
