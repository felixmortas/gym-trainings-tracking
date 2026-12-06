package H1;

import F1.l;
import J1.g;
import Rb.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f3323e = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f3325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f3326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f3327d;

    public static final class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0068a f3328h = new C0068a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f3331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f3333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f3334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f3335g;

        /* JADX INFO: renamed from: H1.e$a$a, reason: collision with other inner class name */
        public static final class C0068a {
            public /* synthetic */ C0068a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final boolean a(String str) {
                if (str.length() == 0) {
                    return false;
                }
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i10 < str.length()) {
                    char cCharAt = str.charAt(i10);
                    int i13 = i12 + 1;
                    if (i12 == 0 && cCharAt != '(') {
                        return false;
                    }
                    if (cCharAt == '(') {
                        i11++;
                    } else if (cCharAt == ')' && (i11 = i11 - 1) == 0 && i12 != str.length() - 1) {
                        return false;
                    }
                    i10++;
                    i12 = i13;
                }
                return i11 == 0;
            }

            public final boolean b(String current, String str) {
                q.g(current, "current");
                if (q.b(current, str)) {
                    return true;
                }
                if (!a(current)) {
                    return false;
                }
                String strSubstring = current.substring(1, current.length() - 1);
                q.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return q.b(m.U0(strSubstring).toString(), str);
            }

            private C0068a() {
            }
        }

        public a(String name, String type, boolean z10, int i10, String str, int i11) {
            q.g(name, "name");
            q.g(type, "type");
            this.f3329a = name;
            this.f3330b = type;
            this.f3331c = z10;
            this.f3332d = i10;
            this.f3333e = str;
            this.f3334f = i11;
            this.f3335g = a(type);
        }

        private final int a(String str) {
            if (str == null) {
                return 5;
            }
            Locale US = Locale.US;
            q.f(US, "US");
            String upperCase = str.toUpperCase(US);
            q.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
            if (m.N(upperCase, "INT", false, 2, null)) {
                return 3;
            }
            if (m.N(upperCase, "CHAR", false, 2, null) || m.N(upperCase, "CLOB", false, 2, null) || m.N(upperCase, "TEXT", false, 2, null)) {
                return 2;
            }
            if (m.N(upperCase, "BLOB", false, 2, null)) {
                return 5;
            }
            return (m.N(upperCase, "REAL", false, 2, null) || m.N(upperCase, "FLOA", false, 2, null) || m.N(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a) || this.f3332d != ((a) obj).f3332d) {
                return false;
            }
            a aVar = (a) obj;
            if (!q.b(this.f3329a, aVar.f3329a) || this.f3331c != aVar.f3331c) {
                return false;
            }
            if (this.f3334f == 1 && aVar.f3334f == 2 && (str3 = this.f3333e) != null && !f3328h.b(str3, aVar.f3333e)) {
                return false;
            }
            if (this.f3334f == 2 && aVar.f3334f == 1 && (str2 = aVar.f3333e) != null && !f3328h.b(str2, this.f3333e)) {
                return false;
            }
            int i10 = this.f3334f;
            return (i10 == 0 || i10 != aVar.f3334f || ((str = this.f3333e) == null ? aVar.f3333e == null : f3328h.b(str, aVar.f3333e))) && this.f3335g == aVar.f3335g;
        }

        public int hashCode() {
            return (((((this.f3329a.hashCode() * 31) + this.f3335g) * 31) + (this.f3331c ? 1231 : 1237)) * 31) + this.f3332d;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Column{name='");
            sb2.append(this.f3329a);
            sb2.append("', type='");
            sb2.append(this.f3330b);
            sb2.append("', affinity='");
            sb2.append(this.f3335g);
            sb2.append("', notNull=");
            sb2.append(this.f3331c);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f3332d);
            sb2.append(", defaultValue='");
            String str = this.f3333e;
            if (str == null) {
                str = "undefined";
            }
            sb2.append(str);
            sb2.append("'}");
            return sb2.toString();
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(g database, String tableName) {
            q.g(database, "database");
            q.g(tableName, "tableName");
            return f.f(database, tableName);
        }

        private b() {
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f3337b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3338c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f3339d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f3340e;

        public c(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
            q.g(referenceTable, "referenceTable");
            q.g(onDelete, "onDelete");
            q.g(onUpdate, "onUpdate");
            q.g(columnNames, "columnNames");
            q.g(referenceColumnNames, "referenceColumnNames");
            this.f3336a = referenceTable;
            this.f3337b = onDelete;
            this.f3338c = onUpdate;
            this.f3339d = columnNames;
            this.f3340e = referenceColumnNames;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (q.b(this.f3336a, cVar.f3336a) && q.b(this.f3337b, cVar.f3337b) && q.b(this.f3338c, cVar.f3338c) && q.b(this.f3339d, cVar.f3339d)) {
                return q.b(this.f3340e, cVar.f3340e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f3336a.hashCode() * 31) + this.f3337b.hashCode()) * 31) + this.f3338c.hashCode()) * 31) + this.f3339d.hashCode()) * 31) + this.f3340e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f3336a + "', onDelete='" + this.f3337b + " +', onUpdate='" + this.f3338c + "', columnNames=" + this.f3339d + ", referenceColumnNames=" + this.f3340e + '}';
        }
    }

    public static final class d implements Comparable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f3341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3342b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f3343c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f3344d;

        public d(int i10, int i11, String from, String to) {
            q.g(from, "from");
            q.g(to, "to");
            this.f3341a = i10;
            this.f3342b = i11;
            this.f3343c = from;
            this.f3344d = to;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d other) {
            q.g(other, "other");
            int i10 = this.f3341a - other.f3341a;
            return i10 == 0 ? this.f3342b - other.f3342b : i10;
        }

        public final String b() {
            return this.f3343c;
        }

        public final int c() {
            return this.f3341a;
        }

        public final String e() {
            return this.f3344d;
        }
    }

    /* JADX INFO: renamed from: H1.e$e, reason: collision with other inner class name */
    public static final class C0069e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f3345e = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f3348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List f3349d;

        /* JADX INFO: renamed from: H1.e$e$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        public C0069e(String name, boolean z10, List columns, List orders) {
            q.g(name, "name");
            q.g(columns, "columns");
            q.g(orders, "orders");
            this.f3346a = name;
            this.f3347b = z10;
            this.f3348c = columns;
            this.f3349d = orders;
            if (orders.isEmpty()) {
                int size = columns.size();
                orders = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    orders.add(l.ASC.name());
                }
            }
            this.f3349d = orders;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0069e)) {
                return false;
            }
            C0069e c0069e = (C0069e) obj;
            if (this.f3347b == c0069e.f3347b && q.b(this.f3348c, c0069e.f3348c) && q.b(this.f3349d, c0069e.f3349d)) {
                return m.I(this.f3346a, "index_", false, 2, null) ? m.I(c0069e.f3346a, "index_", false, 2, null) : q.b(this.f3346a, c0069e.f3346a);
            }
            return false;
        }

        public int hashCode() {
            return ((((((m.I(this.f3346a, "index_", false, 2, null) ? -1184239155 : this.f3346a.hashCode()) * 31) + (this.f3347b ? 1 : 0)) * 31) + this.f3348c.hashCode()) * 31) + this.f3349d.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f3346a + "', unique=" + this.f3347b + ", columns=" + this.f3348c + ", orders=" + this.f3349d + "'}";
        }
    }

    public e(String name, Map columns, Set foreignKeys, Set set) {
        q.g(name, "name");
        q.g(columns, "columns");
        q.g(foreignKeys, "foreignKeys");
        this.f3324a = name;
        this.f3325b = columns;
        this.f3326c = foreignKeys;
        this.f3327d = set;
    }

    public static final e a(g gVar, String str) {
        return f3323e.a(gVar, str);
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!q.b(this.f3324a, eVar.f3324a) || !q.b(this.f3325b, eVar.f3325b) || !q.b(this.f3326c, eVar.f3326c)) {
            return false;
        }
        Set set2 = this.f3327d;
        if (set2 == null || (set = eVar.f3327d) == null) {
            return true;
        }
        return q.b(set2, set);
    }

    public int hashCode() {
        return (((this.f3324a.hashCode() * 31) + this.f3325b.hashCode()) * 31) + this.f3326c.hashCode();
    }

    public String toString() {
        return "TableInfo{name='" + this.f3324a + "', columns=" + this.f3325b + ", foreignKeys=" + this.f3326c + ", indices=" + this.f3327d + '}';
    }
}
