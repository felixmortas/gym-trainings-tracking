package tc;

import Cc.C0725p;
import Cc.H;
import io.sentry.util.HttpUtils;
import java.util.List;
import kotlin.jvm.internal.q;
import nc.B;
import nc.C;
import nc.D;
import nc.E;
import nc.m;
import nc.n;
import nc.v;
import nc.x;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f36044a;

    public a(n cookieJar) {
        q.g(cookieJar, "cookieJar");
        this.f36044a = cookieJar;
    }

    private final String a(List list) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                AbstractC2399p.t();
            }
            m mVar = (m) obj;
            if (i10 > 0) {
                sb2.append("; ");
            }
            sb2.append(mVar.e());
            sb2.append('=');
            sb2.append(mVar.g());
            i10 = i11;
        }
        String string = sb2.toString();
        q.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // nc.v
    public D intercept(v.a chain) {
        E eA;
        q.g(chain, "chain");
        B bI = chain.i();
        B.a aVarI = bI.i();
        C cA = bI.a();
        if (cA != null) {
            x xVarContentType = cA.contentType();
            if (xVarContentType != null) {
                aVarI.e("Content-Type", xVarContentType.toString());
            }
            long jContentLength = cA.contentLength();
            if (jContentLength != -1) {
                aVarI.e("Content-Length", String.valueOf(jContentLength));
                aVarI.j("Transfer-Encoding");
            } else {
                aVarI.e("Transfer-Encoding", "chunked");
                aVarI.j("Content-Length");
            }
        }
        boolean z10 = false;
        if (bI.d("Host") == null) {
            aVarI.e("Host", oc.e.U(bI.l(), false, 1, null));
        }
        if (bI.d("Connection") == null) {
            aVarI.e("Connection", "Keep-Alive");
        }
        if (bI.d("Accept-Encoding") == null && bI.d("Range") == null) {
            aVarI.e("Accept-Encoding", "gzip");
            z10 = true;
        }
        List listLoadForRequest = this.f36044a.loadForRequest(bI.l());
        if (!listLoadForRequest.isEmpty()) {
            aVarI.e(HttpUtils.COOKIE_HEADER_NAME, a(listLoadForRequest));
        }
        if (bI.d("User-Agent") == null) {
            aVarI.e("User-Agent", "okhttp/4.12.0");
        }
        D dA = chain.a(aVarI.b());
        e.f(this.f36044a, bI.l(), dA.X());
        D.a aVarR = dA.b0().r(bI);
        if (z10 && Rb.m.x("gzip", D.V(dA, "Content-Encoding", null, 2, null), true) && e.b(dA) && (eA = dA.a()) != null) {
            C0725p c0725p = new C0725p(eA.source());
            aVarR.k(dA.X().f().h("Content-Encoding").h("Content-Length").e());
            aVarR.b(new h(D.V(dA, "Content-Type", null, 2, null), -1L, H.d(c0725p)));
        }
        return aVarR.c();
    }
}
