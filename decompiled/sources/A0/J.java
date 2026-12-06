package A0;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.collect.AbstractC1770z;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import p152l0.AbstractC2202i;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class J implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0.g.a f113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f116d;

    public J(String str, r0.g.a aVar) {
        this(str, false, aVar);
    }

    private static byte[] c(r0.g.a aVar, String str, byte[] bArr, Map map) throws M {
        p230r0.A a10 = new p230r0.A(aVar.a());
        p230r0.k kVarA = new r0.k.b().j(str).e(map).d(2).c(bArr).b(1).a();
        int i10 = 0;
        p230r0.k kVarA2 = kVarA;
        while (true) {
            try {
                p230r0.i iVar = new p230r0.i(a10, kVarA2);
                try {
                    try {
                        byte[] bArrB = L6.a.b(iVar);
                        p191o0.N.m(iVar);
                        return bArrB;
                    } catch (p230r0.u e10) {
                        String strD = d(e10, i10);
                        if (strD == null) {
                            throw e10;
                        }
                        i10++;
                        kVarA2 = kVarA2.a().j(strD).a();
                        p191o0.N.m(iVar);
                    }
                } catch (Throwable th) {
                    p191o0.N.m(iVar);
                    throw th;
                }
            } catch (Exception e11) {
                throw new M(kVarA, (Uri) AbstractC2240a.e(a10.p()), a10.d(), a10.o(), e11);
            }
        }
    }

    private static String d(p230r0.u uVar, int i10) {
        Map map;
        List list;
        int i11 = uVar.f35000d;
        if ((i11 != 307 && i11 != 308) || i10 >= 5 || (map = uVar.f35002f) == null || (list = (List) map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    @Override // A0.L
    public byte[] a(UUID uuid, A.a aVar) throws M {
        String str;
        String strB = aVar.b();
        if (this.f115c || TextUtils.isEmpty(strB)) {
            strB = this.f114b;
        }
        if (TextUtils.isEmpty(strB)) {
            r0.k.b bVar = new r0.k.b();
            Uri uri = Uri.EMPTY;
            throw new M(bVar.i(uri).a(), uri, AbstractC1770z.j(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = AbstractC2202i.f31313e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = AbstractC2202i.f31311c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f116d) {
            map.putAll(this.f116d);
        }
        return c(this.f113a, strB, aVar.a(), map);
    }

    @Override // A0.L
    public byte[] b(UUID uuid, A.d dVar) {
        return c(this.f113a, dVar.b() + "&signedRequest=" + p191o0.N.I(dVar.a()), null, Collections.EMPTY_MAP);
    }

    public void e(String str, String str2) {
        AbstractC2240a.e(str);
        AbstractC2240a.e(str2);
        synchronized (this.f116d) {
            this.f116d.put(str, str2);
        }
    }

    public J(String str, boolean z10, r0.g.a aVar) {
        AbstractC2240a.a((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f113a = aVar;
        this.f114b = str;
        this.f115c = z10;
        this.f116d = new HashMap();
    }
}
