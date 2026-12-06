package p270u1;

import K6.d;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.common.collect.AbstractC1768x;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p191o0.q;
import p205p1.e;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f36115d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f36116e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f36117a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList f36118b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f36119c = new B();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    private p178n0.a d(Spanned spanned, String str) {
        byte b10;
        byte b11;
        n0.a.b bVarO = new n0.a.b().o(spanned);
        if (str == null) {
            return bVarO.a();
        }
        switch (str) {
            case "{\an1}":
                b10 = 0;
                break;
            case "{\an2}":
                b10 = 6;
                break;
            case "{\an3}":
                b10 = 3;
                break;
            case "{\an4}":
                b10 = 1;
                break;
            case "{\an5}":
                b10 = 7;
                break;
            case "{\an6}":
                b10 = 4;
                break;
            case "{\an7}":
                b10 = 2;
                break;
            case "{\an8}":
                b10 = 8;
                break;
            case "{\an9}":
                b10 = 5;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0 || b10 == 1 || b10 == 2) {
            bVarO.l(0);
        } else if (b10 == 3 || b10 == 4 || b10 == 5) {
            bVarO.l(2);
        } else {
            bVarO.l(1);
        }
        switch (str) {
            case "{\an1}":
                b11 = 0;
                break;
            case "{\an2}":
                b11 = 1;
                break;
            case "{\an3}":
                b11 = 2;
                break;
            case "{\an4}":
                b11 = 6;
                break;
            case "{\an5}":
                b11 = 7;
                break;
            case "{\an6}":
                b11 = 8;
                break;
            case "{\an7}":
                b11 = 3;
                break;
            case "{\an8}":
                b11 = 4;
                break;
            case "{\an9}":
                b11 = 5;
                break;
            default:
                b11 = -1;
                break;
        }
        if (b11 == 0 || b11 == 1 || b11 == 2) {
            bVarO.i(2);
        } else if (b11 == 3 || b11 == 4 || b11 == 5) {
            bVarO.i(0);
        } else {
            bVarO.i(1);
        }
        return bVarO.k(f(bVarO.d())).h(f(bVarO.c()), 0).a();
    }

    private Charset e(B b10) {
        Charset charsetP = b10.P();
        return charsetP != null ? charsetP : d.f4284c;
    }

    public static float f(int i10) {
        if (i10 == 0) {
            return 0.08f;
        }
        if (i10 == 1) {
            return 0.5f;
        }
        if (i10 == 2) {
            return 0.92f;
        }
        throw new IllegalArgumentException();
    }

    private static long g(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) AbstractC2240a.e(matcher.group(i10 + 2))) * 60000) + (Long.parseLong((String) AbstractC2240a.e(matcher.group(i10 + 3))) * 1000);
        String strGroup2 = matcher.group(i10 + 4);
        if (strGroup2 != null) {
            j10 += Long.parseLong(strGroup2);
        }
        return j10 * 1000;
    }

    private String h(String str, ArrayList arrayList) {
        String strTrim = str.trim();
        StringBuilder sb2 = new StringBuilder(strTrim);
        Matcher matcher = f36116e.matcher(strTrim);
        int i10 = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i10;
            int length = strGroup.length();
            sb2.replace(iStart, iStart + length, "");
            i10 += length;
        }
        return sb2.toString();
    }

    @Override // p205p1.s
    public void a(byte[] bArr, int i10, int i11, s.b bVar, InterfaceC2247h interfaceC2247h) {
        long j10;
        String str;
        this.f36119c.S(bArr, i10 + i11);
        this.f36119c.U(i10);
        Charset charsetE = e(this.f36119c);
        long j11 = -9223372036854775807L;
        ArrayList arrayList = (bVar.f33611a == -9223372036854775807L || !bVar.f33612b) ? null : new ArrayList();
        while (true) {
            String strT = this.f36119c.t(charsetE);
            if (strT == null) {
                break;
            }
            if (strT.length() != 0) {
                try {
                    Integer.parseInt(strT);
                    String strT2 = this.f36119c.t(charsetE);
                    if (strT2 == null) {
                        q.h("SubripParser", "Unexpected end");
                        break;
                    }
                    Matcher matcher = f36115d.matcher(strT2);
                    if (matcher.matches()) {
                        long jG = g(matcher, 1);
                        long jG2 = g(matcher, 6);
                        int i12 = 0;
                        this.f36117a.setLength(0);
                        this.f36118b.clear();
                        String strT3 = this.f36119c.t(charsetE);
                        while (!TextUtils.isEmpty(strT3)) {
                            if (this.f36117a.length() > 0) {
                                this.f36117a.append("<br>");
                            }
                            this.f36117a.append(h(strT3, this.f36118b));
                            strT3 = this.f36119c.t(charsetE);
                        }
                        Spanned spannedFromHtml = Html.fromHtml(this.f36117a.toString());
                        while (true) {
                            if (i12 >= this.f36118b.size()) {
                                str = null;
                                break;
                            }
                            str = (String) this.f36118b.get(i12);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i12++;
                            }
                        }
                        j10 = j11;
                        long j12 = bVar.f33611a;
                        if (j12 == j10 || jG >= j12) {
                            interfaceC2247h.accept(new e(AbstractC1768x.x(d(spannedFromHtml, str)), jG, jG2 - jG));
                        } else if (arrayList != null) {
                            arrayList.add(new e(AbstractC1768x.x(d(spannedFromHtml, str)), jG, jG2 - jG));
                        }
                    } else {
                        j10 = j11;
                        q.h("SubripParser", "Skipping invalid timing: " + strT2);
                    }
                    j11 = j10;
                } catch (NumberFormatException unused) {
                    j10 = j11;
                    q.h("SubripParser", "Skipping invalid index: " + strT);
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC2247h.accept((e) it.next());
            }
        }
    }

    @Override // p205p1.s
    public int c() {
        return 1;
    }
}
