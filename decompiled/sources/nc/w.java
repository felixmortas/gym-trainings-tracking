package nc;

import io.sentry.util.HttpUtils;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CookieHandler f32991c;

    public w(CookieHandler cookieHandler) {
        kotlin.jvm.internal.q.g(cookieHandler, "cookieHandler");
        this.f32991c = cookieHandler;
    }

    private final List a(u uVar, String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int iQ = oc.e.q(str, ";,", i10, length);
            int iP = oc.e.p(str, '=', i10, iQ);
            String strZ = oc.e.Z(str, i10, iP);
            if (!Rb.m.I(strZ, "$", false, 2, null)) {
                String strZ2 = iP < iQ ? oc.e.Z(str, iP + 1, iQ) : "";
                if (Rb.m.I(strZ2, "\"", false, 2, null) && Rb.m.w(strZ2, "\"", false, 2, null)) {
                    strZ2 = strZ2.substring(1, strZ2.length() - 1);
                    kotlin.jvm.internal.q.f(strZ2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(new m.a().d(strZ).e(strZ2).b(uVar.i()).a());
            }
            i10 = iQ + 1;
        }
        return arrayList;
    }

    @Override // nc.n
    public List loadForRequest(u url) {
        kotlin.jvm.internal.q.g(url, "url");
        try {
            Map<String, List<String>> cookieHeaders = this.f32991c.get(url.s(), L.h());
            kotlin.jvm.internal.q.f(cookieHeaders, "cookieHeaders");
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : cookieHeaders.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (Rb.m.x(HttpUtils.COOKIE_HEADER_NAME, key, true) || Rb.m.x("Cookie2", key, true)) {
                    kotlin.jvm.internal.q.f(value, "value");
                    if (!value.isEmpty()) {
                        for (String header : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            kotlin.jvm.internal.q.f(header, "header");
                            arrayList.addAll(a(url, header));
                        }
                    }
                }
            }
            if (arrayList == null) {
                return AbstractC2399p.k();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.q.f(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        } catch (IOException e10) {
            xc.j jVarG = xc.j.f38346a.g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Loading cookies failed for ");
            u uVarQ = url.q("/...");
            kotlin.jvm.internal.q.d(uVarQ);
            sb2.append(uVarQ);
            jVarG.k(sb2.toString(), 5, e10);
            return AbstractC2399p.k();
        }
    }

    @Override // nc.n
    public void saveFromResponse(u url, List cookies) {
        kotlin.jvm.internal.q.g(url, "url");
        kotlin.jvm.internal.q.g(cookies, "cookies");
        ArrayList arrayList = new ArrayList();
        Iterator it = cookies.iterator();
        while (it.hasNext()) {
            arrayList.add(oc.b.a((m) it.next(), true));
        }
        try {
            this.f32991c.put(url.s(), L.f(p293vb.w.a("Set-Cookie", arrayList)));
        } catch (IOException e10) {
            xc.j jVarG = xc.j.f38346a.g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Saving cookies failed for ");
            u uVarQ = url.q("/...");
            kotlin.jvm.internal.q.d(uVarQ);
            sb2.append(uVarQ);
            jVarG.k(sb2.toString(), 5, e10);
        }
    }
}
