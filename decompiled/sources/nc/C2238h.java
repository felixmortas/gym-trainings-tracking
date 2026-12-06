package nc;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: nc.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2238h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f32779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f32780b;

    public C2238h(String scheme, Map authParams) {
        String lowerCase;
        kotlin.jvm.internal.q.g(scheme, "scheme");
        kotlin.jvm.internal.q.g(authParams, "authParams");
        this.f32779a = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : authParams.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str != null) {
                Locale US = Locale.US;
                kotlin.jvm.internal.q.f(US, "US");
                lowerCase = str.toLowerCase(US);
                kotlin.jvm.internal.q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, str2);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.q.f(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f32780b = mapUnmodifiableMap;
    }

    public final Charset a() {
        String str = (String) this.f32780b.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                kotlin.jvm.internal.q.f(charsetForName, "forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        kotlin.jvm.internal.q.f(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    public final String b() {
        return (String) this.f32780b.get("realm");
    }

    public final String c() {
        return this.f32779a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2238h)) {
            return false;
        }
        C2238h c2238h = (C2238h) obj;
        return kotlin.jvm.internal.q.b(c2238h.f32779a, this.f32779a) && kotlin.jvm.internal.q.b(c2238h.f32780b, this.f32780b);
    }

    public int hashCode() {
        return ((899 + this.f32779a.hashCode()) * 31) + this.f32780b.hashCode();
    }

    public String toString() {
        return this.f32779a + " authParams=" + this.f32780b;
    }
}
