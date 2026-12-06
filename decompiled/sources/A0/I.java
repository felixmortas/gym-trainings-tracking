package A0;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.text.TextUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p152l0.AbstractC2202i;
import p152l0.C2208o;
import p191o0.AbstractC2240a;
import p295w0.x1;

/* JADX INFO: loaded from: classes.dex */
public final class I implements A {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final A.c f109d = new A.c() { // from class: A0.C
        @Override // A0.A.c
        public final A a(UUID uuid) {
            return I.n(uuid);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UUID f110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MediaDrm f111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f112c;

    private static class a {
        public static boolean a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }

        public static void b(MediaDrm mediaDrm, byte[] bArr, x1 x1Var) {
            LogSessionId logSessionIdA = x1Var.a();
            if (logSessionIdA.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            F.a(AbstractC2240a.e(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionIdA);
        }
    }

    private I(UUID uuid) {
        AbstractC2240a.e(uuid);
        AbstractC2240a.b(!AbstractC2202i.f31310b.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f110a = uuid;
        MediaDrm mediaDrm = new MediaDrm(u(uuid));
        this.f111b = mediaDrm;
        this.f112c = 1;
        if (AbstractC2202i.f31312d.equals(uuid) && A()) {
            w(mediaDrm);
        }
    }

    private static boolean A() {
        return "ASUS_Z00AD".equals(p191o0.N.f33112d);
    }

    public static I B(UUID uuid) throws N {
        try {
            return new I(uuid);
        } catch (UnsupportedSchemeException e10) {
            throw new N(1, e10);
        } catch (Exception e11) {
            throw new N(2, e11);
        }
    }

    private boolean D() {
        return p191o0.N.f33109a < 21 && AbstractC2202i.f31312d.equals(this.f110a) && "L3".equals(x("securityLevel"));
    }

    public static /* synthetic */ A n(UUID uuid) {
        try {
            return B(uuid);
        } catch (N unused) {
            p191o0.q.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new y();
        }
    }

    public static /* synthetic */ void o(I i10, A.b bVar, MediaDrm mediaDrm, byte[] bArr, int i11, int i12, byte[] bArr2) {
        i10.getClass();
        bVar.a(i10, bArr, i11, i12, bArr2);
    }

    private static byte[] p(byte[] bArr) {
        p191o0.B b10 = new p191o0.B(bArr);
        int iU = b10.u();
        short sW = b10.w();
        short sW2 = b10.w();
        if (sW != 1 || sW2 != 1) {
            p191o0.q.f("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short sW3 = b10.w();
        Charset charset = K6.d.f4286e;
        String strF = b10.F(sW3, charset);
        if (strF.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = strF.indexOf("</DATA>");
        if (iIndexOf == -1) {
            p191o0.q.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = strF.substring(0, iIndexOf) + "<LA_URL>https://x</LA_URL>" + strF.substring(iIndexOf);
        int i10 = iU + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i10);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i10);
        byteBufferAllocate.putShort(sW);
        byteBufferAllocate.putShort(sW2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private String q(String str) {
        if ("<LA_URL>https://x</LA_URL>".equals(str)) {
            return "";
        }
        if (p191o0.N.f33109a >= 33 && "https://default.url".equals(str)) {
            String strX = x("version");
            if (Objects.equals(strX, "1.2") || Objects.equals(strX, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] r(UUID uuid, byte[] bArr) {
        return AbstractC2202i.f31311c.equals(uuid) ? AbstractC0669a.a(bArr) : bArr;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
    private static byte[] s(UUID uuid, byte[] bArr) {
        byte[] bArrE;
        UUID uuid2 = AbstractC2202i.f31313e;
        if (uuid2.equals(uuid)) {
            byte[] bArrE2 = p166m1.o.e(bArr, uuid);
            if (bArrE2 != null) {
                bArr = bArrE2;
            }
            bArr = p166m1.o.a(uuid2, p(bArr));
        }
        if (p191o0.N.f33109a < 23 && AbstractC2202i.f31312d.equals(uuid)) {
            bArrE = p166m1.o.e(bArr, uuid);
            if (bArrE != null) {
                return bArrE;
            }
        } else if (uuid2.equals(uuid) && "Amazon".equals(p191o0.N.f33111c)) {
            String str = p191o0.N.f33112d;
            if ("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) {
                bArrE = p166m1.o.e(bArr, uuid);
                if (bArrE != null) {
                    return bArrE;
                }
            }
        }
        return bArr;
    }

    private static String t(UUID uuid, String str) {
        return (p191o0.N.f33109a < 26 && AbstractC2202i.f31311c.equals(uuid) && ("video/mp4".equals(str) || "audio/mp4".equals(str))) ? "cenc" : str;
    }

    private static UUID u(UUID uuid) {
        return (p191o0.N.f33109a >= 27 || !AbstractC2202i.f31311c.equals(uuid)) ? uuid : AbstractC2202i.f31310b;
    }

    private static void w(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static C2208o.b y(UUID uuid, List list) {
        if (!AbstractC2202i.f31312d.equals(uuid)) {
            return (C2208o.b) list.get(0);
        }
        if (p191o0.N.f33109a >= 28 && list.size() > 1) {
            C2208o.b bVar = (C2208o.b) list.get(0);
            int i10 = 0;
            int length = 0;
            while (true) {
                if (i10 >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i11 = 0;
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        byte[] bArr2 = (byte[]) AbstractC2240a.e(((C2208o.b) list.get(i12)).f31357e);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i11, length2);
                        i11 += length2;
                    }
                    return bVar.j(bArr);
                }
                C2208o.b bVar2 = (C2208o.b) list.get(i10);
                byte[] bArr3 = (byte[]) AbstractC2240a.e(bVar2.f31357e);
                if (!p191o0.N.c(bVar2.f31356d, bVar.f31356d) || !p191o0.N.c(bVar2.f31355c, bVar.f31355c) || !p166m1.o.c(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i10++;
            }
        }
        for (int i13 = 0; i13 < list.size(); i13++) {
            C2208o.b bVar3 = (C2208o.b) list.get(i13);
            int iG = p166m1.o.g((byte[]) AbstractC2240a.e(bVar3.f31357e));
            int i14 = p191o0.N.f33109a;
            if ((i14 < 23 && iG == 0) || (i14 >= 23 && iG == 1)) {
                return bVar3;
            }
        }
        return (C2208o.b) list.get(0);
    }

    private boolean z() {
        if (!this.f110a.equals(AbstractC2202i.f31312d)) {
            return this.f110a.equals(AbstractC2202i.f31311c);
        }
        String strX = x("version");
        return (strX.startsWith("v5.") || strX.startsWith("14.") || strX.startsWith("15.") || strX.startsWith("16.0")) ? false : true;
    }

    public void C(String str, String str2) {
        this.f111b.setPropertyString(str, str2);
    }

    @Override // A0.A
    public Map a(byte[] bArr) {
        return this.f111b.queryKeyStatus(bArr);
    }

    @Override // A0.A
    public A.d b() {
        MediaDrm.ProvisionRequest provisionRequest = this.f111b.getProvisionRequest();
        return new A.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // A0.A
    public void c(final A.b bVar) {
        this.f111b.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: A0.D
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i10, int i11, byte[] bArr2) {
                I.o(this.f107a, bVar, mediaDrm, bArr, i10, i11, bArr2);
            }
        });
    }

    @Override // A0.A
    public byte[] d() {
        return this.f111b.openSession();
    }

    @Override // A0.A
    public void e(byte[] bArr, byte[] bArr2) {
        this.f111b.restoreKeys(bArr, bArr2);
    }

    @Override // A0.A
    public void f(byte[] bArr) throws DeniedByServerException {
        this.f111b.provideProvisionResponse(bArr);
    }

    @Override // A0.A
    public int g() {
        return 2;
    }

    @Override // A0.A
    public void h(byte[] bArr, x1 x1Var) {
        if (p191o0.N.f33109a >= 31) {
            try {
                a.b(this.f111b, bArr, x1Var);
            } catch (UnsupportedOperationException unused) {
                p191o0.q.h("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // A0.A
    public boolean j(byte[] bArr, String str) throws Throwable {
        boolean zRequiresSecureDecoderComponent;
        if (p191o0.N.f33109a < 31 || !z()) {
            MediaCrypto mediaCrypto = null;
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(this.f110a, bArr);
                try {
                    zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    zRequiresSecureDecoderComponent = true;
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (MediaCryptoException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            zRequiresSecureDecoderComponent = a.a(this.f111b, str);
        }
        return zRequiresSecureDecoderComponent && !D();
    }

    @Override // A0.A
    public void k(byte[] bArr) {
        this.f111b.closeSession(bArr);
    }

    @Override // A0.A
    public byte[] l(byte[] bArr, byte[] bArr2) {
        if (AbstractC2202i.f31311c.equals(this.f110a)) {
            bArr2 = AbstractC0669a.b(bArr2);
        }
        return this.f111b.provideKeyResponse(bArr, bArr2);
    }

    @Override // A0.A
    public A.a m(byte[] bArr, List list, int i10, HashMap map) throws NotProvisionedException {
        C2208o.b bVarY;
        byte[] bArrS;
        String strT;
        if (list != null) {
            bVarY = y(this.f110a, list);
            bArrS = s(this.f110a, (byte[]) AbstractC2240a.e(bVarY.f31357e));
            strT = t(this.f110a, bVarY.f31356d);
        } else {
            bVarY = null;
            bArrS = null;
            strT = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f111b.getKeyRequest(bArr, bArrS, strT, i10, map);
        byte[] bArrR = r(this.f110a, keyRequest.getData());
        String strQ = q(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strQ) && bVarY != null && !TextUtils.isEmpty(bVarY.f31355c)) {
            strQ = bVarY.f31355c;
        }
        return new A.a(bArrR, strQ, p191o0.N.f33109a >= 23 ? keyRequest.getRequestType() : androidx.customview.widget.a.INVALID_ID);
    }

    @Override // A0.A
    public synchronized void release() {
        int i10 = this.f112c - 1;
        this.f112c = i10;
        if (i10 == 0) {
            this.f111b.release();
        }
    }

    @Override // A0.A
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public B i(byte[] bArr) {
        return new B(u(this.f110a), bArr, D());
    }

    public String x(String str) {
        return this.f111b.getPropertyString(str);
    }
}
