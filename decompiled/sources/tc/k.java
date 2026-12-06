package tc;

import Rb.m;
import java.net.ProtocolException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.A;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f36067d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f36068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36070c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k a(String statusLine) throws ProtocolException {
            A a10;
            int i10;
            String strSubstring;
            q.g(statusLine, "statusLine");
            if (m.I(statusLine, "HTTP/1.", false, 2, null)) {
                i10 = 9;
                if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + statusLine);
                }
                int iCharAt = statusLine.charAt(7) - '0';
                if (iCharAt == 0) {
                    a10 = A.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + statusLine);
                    }
                    a10 = A.HTTP_1_1;
                }
            } else {
                if (!m.I(statusLine, "ICY ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + statusLine);
                }
                a10 = A.HTTP_1_0;
                i10 = 4;
            }
            int i11 = i10 + 3;
            if (statusLine.length() < i11) {
                throw new ProtocolException("Unexpected status line: " + statusLine);
            }
            try {
                String strSubstring2 = statusLine.substring(i10, i11);
                q.f(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i12 = Integer.parseInt(strSubstring2);
                if (statusLine.length() <= i11) {
                    strSubstring = "";
                } else {
                    if (statusLine.charAt(i11) != ' ') {
                        throw new ProtocolException("Unexpected status line: " + statusLine);
                    }
                    strSubstring = statusLine.substring(i10 + 4);
                    q.f(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new k(a10, i12, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + statusLine);
            }
        }

        private a() {
        }
    }

    public k(A protocol, int i10, String message) {
        q.g(protocol, "protocol");
        q.g(message, "message");
        this.f36068a = protocol;
        this.f36069b = i10;
        this.f36070c = message;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f36068a == A.HTTP_1_0) {
            sb2.append("HTTP/1.0");
        } else {
            sb2.append("HTTP/1.1");
        }
        sb2.append(' ');
        sb2.append(this.f36069b);
        sb2.append(' ');
        sb2.append(this.f36070c);
        String string = sb2.toString();
        q.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
