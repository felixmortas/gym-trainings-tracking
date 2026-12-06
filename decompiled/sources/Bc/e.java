package Bc;

import Rb.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.t;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f831g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f837f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e a(t responseHeaders) {
            q.g(responseHeaders, "responseHeaders");
            int size = responseHeaders.size();
            boolean z10 = false;
            Integer numL = null;
            boolean z11 = false;
            Integer numL2 = null;
            boolean z12 = false;
            boolean z13 = false;
            for (int i10 = 0; i10 < size; i10++) {
                if (m.x(responseHeaders.c(i10), "Sec-WebSocket-Extensions", true)) {
                    String strI = responseHeaders.i(i10);
                    int i11 = 0;
                    while (i11 < strI.length()) {
                        int i12 = i11;
                        int iR = oc.e.r(strI, ',', i12, 0, 4, null);
                        int iP = oc.e.p(strI, ';', i12, iR);
                        String strZ = oc.e.Z(strI, i12, iP);
                        int i13 = iP + 1;
                        if (!m.x(strZ, "permessage-deflate", true)) {
                            i11 = i13;
                            z13 = true;
                        } else if (z10) {
                            z13 = true;
                        } else {
                            z13 = true;
                            while (i13 < iR) {
                                int iP2 = oc.e.p(strI, ';', i13, iR);
                                int iP3 = oc.e.p(strI, '=', i13, iP2);
                                String strZ2 = oc.e.Z(strI, i13, iP3);
                                String strS0 = iP3 < iP2 ? m.s0(oc.e.Z(strI, iP3 + 1, iP2), "\"") : null;
                                i13 = iP2 + 1;
                                if (m.x(strZ2, "client_max_window_bits", true)) {
                                    if (numL != null) {
                                        z13 = true;
                                    }
                                    numL = strS0 != null ? m.l(strS0) : null;
                                    if (numL == null) {
                                        z13 = true;
                                    }
                                } else if (m.x(strZ2, "client_no_context_takeover", true)) {
                                    if (z11) {
                                        z13 = true;
                                    }
                                    if (strS0 != null) {
                                        z13 = true;
                                    }
                                    z11 = true;
                                } else {
                                    if (m.x(strZ2, "server_max_window_bits", true)) {
                                        if (numL2 != null) {
                                            z13 = true;
                                        }
                                        numL2 = strS0 != null ? m.l(strS0) : null;
                                        if (numL2 == null) {
                                        }
                                    } else if (m.x(strZ2, "server_no_context_takeover", true)) {
                                        if (z12) {
                                            z13 = true;
                                        }
                                        if (strS0 != null) {
                                            z13 = true;
                                        }
                                        z12 = true;
                                    }
                                    z13 = true;
                                }
                            }
                            i11 = i13;
                            z10 = true;
                        }
                    }
                }
            }
            return new e(z10, numL, z11, numL2, z12, z13);
        }

        private a() {
        }
    }

    public e(boolean z10, Integer num, boolean z11, Integer num2, boolean z12, boolean z13) {
        this.f832a = z10;
        this.f833b = num;
        this.f834c = z11;
        this.f835d = num2;
        this.f836e = z12;
        this.f837f = z13;
    }

    public final boolean a(boolean z10) {
        return z10 ? this.f834c : this.f836e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f832a == eVar.f832a && q.b(this.f833b, eVar.f833b) && this.f834c == eVar.f834c && q.b(this.f835d, eVar.f835d) && this.f836e == eVar.f836e && this.f837f == eVar.f837f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean z10 = this.f832a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = r10 * 31;
        Integer num = this.f833b;
        int iHashCode = (i10 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z11 = this.f834c;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (iHashCode + r11) * 31;
        Integer num2 = this.f835d;
        int iHashCode2 = (i11 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z12 = this.f836e;
        ?? r12 = z12;
        if (z12) {
            r12 = 1;
        }
        int i12 = (iHashCode2 + r12) * 31;
        boolean z13 = this.f837f;
        return i12 + (z13 ? 1 : z13);
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f832a + ", clientMaxWindowBits=" + this.f833b + ", clientNoContextTakeover=" + this.f834c + ", serverMaxWindowBits=" + this.f835d + ", serverNoContextTakeover=" + this.f836e + ", unknownValues=" + this.f837f + ')';
    }
}
