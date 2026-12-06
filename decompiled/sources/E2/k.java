package E2;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f1910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map f1911d;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String f1912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map f1913e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1914a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f1915b = f1913e;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1916c = true;

        static {
            String strG = g();
            f1912d = strG;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strG)) {
                map.put("User-Agent", Collections.singletonList(new b(strG)));
            }
            f1913e = Collections.unmodifiableMap(map);
        }

        private Map d() {
            HashMap map = new HashMap(this.f1915b.size());
            for (Map.Entry entry : this.f1915b.entrySet()) {
                map.put(entry.getKey(), new ArrayList((Collection) entry.getValue()));
            }
            return map;
        }

        private void e() {
            if (this.f1914a) {
                this.f1914a = false;
                this.f1915b = d();
            }
        }

        private List f(String str) {
            List list = (List) this.f1915b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f1915b.put(str, arrayList);
            return arrayList;
        }

        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb2 = new StringBuilder(property.length());
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = property.charAt(i10);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append('?');
                }
            }
            return sb2.toString();
        }

        public a a(String str, j jVar) {
            if (this.f1916c && "User-Agent".equalsIgnoreCase(str)) {
                return h(str, jVar);
            }
            e();
            f(str).add(jVar);
            return this;
        }

        public a b(String str, String str2) {
            return a(str, new b(str2));
        }

        public k c() {
            this.f1914a = true;
            return new k(this.f1915b);
        }

        public a h(String str, j jVar) {
            e();
            if (jVar == null) {
                this.f1915b.remove(str);
            } else {
                List listF = f(str);
                listF.clear();
                listF.add(jVar);
            }
            if (this.f1916c && "User-Agent".equalsIgnoreCase(str)) {
                this.f1916c = false;
            }
            return this;
        }
    }

    static final class b implements j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f1917a;

        b(String str) {
            this.f1917a = str;
        }

        @Override // E2.j
        public String a() {
            return this.f1917a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f1917a.equals(((b) obj).f1917a);
            }
            return false;
        }

        public int hashCode() {
            return this.f1917a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f1917a + "'}";
        }
    }

    k(Map map) {
        this.f1910c = Collections.unmodifiableMap(map);
    }

    private String b(List list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strA = ((j) list.get(i10)).a();
            if (!TextUtils.isEmpty(strA)) {
                sb2.append(strA);
                if (i10 != list.size() - 1) {
                    sb2.append(',');
                }
            }
        }
        return sb2.toString();
    }

    private Map c() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f1910c.entrySet()) {
            String strB = b((List) entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // E2.i
    public Map a() {
        if (this.f1911d == null) {
            synchronized (this) {
                try {
                    if (this.f1911d == null) {
                        this.f1911d = Collections.unmodifiableMap(c());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1911d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f1910c.equals(((k) obj).f1910c);
        }
        return false;
    }

    public int hashCode() {
        return this.f1910c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f1910c + '}';
    }
}
