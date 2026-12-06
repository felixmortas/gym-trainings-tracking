package p230r0;

import K6.d;
import android.net.Uri;
import android.util.Base64;
import com.amazon.a.a.o.b.f;
import java.net.URLDecoder;
import p152l0.C;
import p191o0.AbstractC2240a;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class e extends AbstractC2287b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f34920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f34921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f34922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f34923h;

    public e() {
        super(false);
    }

    @Override // p230r0.g
    public long a(k kVar) throws C, h {
        q(kVar);
        this.f34920e = kVar;
        Uri uriNormalizeScheme = kVar.f34931a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        AbstractC2240a.b("data".equals(scheme), "Unsupported scheme: " + scheme);
        String[] strArrR1 = N.r1(uriNormalizeScheme.getSchemeSpecificPart(), f.f17904a);
        if (strArrR1.length != 2) {
            throw C.b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrR1[1];
        if (strArrR1[0].contains(";base64")) {
            try {
                this.f34921f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e10) {
                throw C.b("Error while parsing Base64 encoded string: " + str, e10);
            }
        } else {
            this.f34921f = N.z0(URLDecoder.decode(str, d.f4282a.name()));
        }
        long j10 = kVar.f34937g;
        byte[] bArr = this.f34921f;
        if (j10 > bArr.length) {
            this.f34921f = null;
            throw new h(2008);
        }
        int i10 = (int) j10;
        this.f34922g = i10;
        int length = bArr.length - i10;
        this.f34923h = length;
        long j11 = kVar.f34938h;
        if (j11 != -1) {
            this.f34923h = (int) Math.min(length, j11);
        }
        r(kVar);
        long j12 = kVar.f34938h;
        return j12 != -1 ? j12 : this.f34923h;
    }

    @Override // p230r0.g
    public void close() {
        if (this.f34921f != null) {
            this.f34921f = null;
            p();
        }
        this.f34920e = null;
    }

    @Override // p230r0.g
    public Uri l() {
        k kVar = this.f34920e;
        if (kVar != null) {
            return kVar.f34931a;
        }
        return null;
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f34923h;
        if (i12 == 0) {
            return -1;
        }
        int iMin = Math.min(i11, i12);
        System.arraycopy(N.i(this.f34921f), this.f34922g, bArr, i10, iMin);
        this.f34922g += iMin;
        this.f34923h -= iMin;
        o(iMin);
        return iMin;
    }
}
