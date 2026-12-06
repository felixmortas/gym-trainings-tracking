package vc;

import Cc.C0717h;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f36953a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0717h f36954b = C0717h.f1452d.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f36955c = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f36956d = new String[64];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String[] f36957e;

    static {
        String[] strArr = new String[256];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            q.f(binaryString, "toBinaryString(it)");
            strArr[i10] = Rb.m.D(oc.e.t("%8s", binaryString), ' ', '0', false, 4, null);
        }
        f36957e = strArr;
        String[] strArr2 = f36956d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = strArr2[i11] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f36956d;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            strArr3[i15 | 8] = strArr3[i14] + '|' + strArr3[i13] + "|PADDED";
        }
        int length = f36956d.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = f36956d;
            if (strArr4[i16] == null) {
                strArr4[i16] = f36957e[i16];
            }
        }
    }

    private e() {
    }

    public final String a(int i10, int i11) {
        String str;
        if (i11 == 0) {
            return "";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4 || i10 == 6) {
                return i11 == 1 ? "ACK" : f36957e[i11];
            }
            if (i10 != 7 && i10 != 8) {
                String[] strArr = f36956d;
                if (i11 < strArr.length) {
                    str = strArr[i11];
                    q.d(str);
                } else {
                    str = f36957e[i11];
                }
                String str2 = str;
                if (i10 != 5 || (i11 & 4) == 0) {
                    return (i10 != 0 || (i11 & 32) == 0) ? str2 : Rb.m.E(str2, "PRIORITY", "COMPRESSED", false, 4, null);
                }
                return Rb.m.E(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return f36957e[i11];
    }

    public final String b(int i10) {
        String[] strArr = f36955c;
        return i10 < strArr.length ? strArr[i10] : oc.e.t("0x%02x", Integer.valueOf(i10));
    }

    public final String c(boolean z10, int i10, int i11, int i12, int i13) {
        return oc.e.t("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), b(i12), a(i12, i13));
    }
}
