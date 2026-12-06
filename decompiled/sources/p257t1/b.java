package p257t1;

import K6.d;
import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.amazon.a.a.o.b.f;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.revenuecat.purchases.common.Constants;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p178n0.a;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p191o0.N;
import p191o0.q;
import p205p1.e;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class b implements s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f35842g = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f35844b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map f35846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f35847e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f35848f = -3.4028235E38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B f35845c = new B();

    public b(List list) {
        if (list == null || list.isEmpty()) {
            this.f35843a = false;
            this.f35844b = null;
            return;
        }
        this.f35843a = true;
        String strI = N.I((byte[]) list.get(0));
        AbstractC2240a.a(strI.startsWith("Format:"));
        this.f35844b = (a) AbstractC2240a.e(a.a(strI));
        j(new B((byte[]) list.get(1)), d.f4284c);
    }

    private static int d(long j10, List list, List list2) {
        int i10;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j10) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j10) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        list.add(i10, Long.valueOf(j10));
        list2.add(i10, i10 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i10 - 1)));
        return i10;
    }

    private static float e(int i10) {
        if (i10 == 0) {
            return 0.05f;
        }
        if (i10 != 1) {
            return i10 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static a f(String str, c cVar, c.b bVar, float f10, float f11) {
        SpannableString spannableString = new SpannableString(str);
        a.b bVarO = new a.b().o(spannableString);
        if (cVar != null) {
            if (cVar.f35851c != null) {
                spannableString.setSpan(new ForegroundColorSpan(cVar.f35851c.intValue()), 0, spannableString.length(), 33);
            }
            if (cVar.f35858j == 3 && cVar.f35852d != null) {
                spannableString.setSpan(new BackgroundColorSpan(cVar.f35852d.intValue()), 0, spannableString.length(), 33);
            }
            float f12 = cVar.f35853e;
            if (f12 != -3.4028235E38f && f11 != -3.4028235E38f) {
                bVarO.q(f12 / f11, 1);
            }
            boolean z10 = cVar.f35854f;
            if (z10 && cVar.f35855g) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z10) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (cVar.f35855g) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (cVar.f35856h) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (cVar.f35857i) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i10 = bVar.f35874a;
        if (i10 == -1) {
            i10 = cVar != null ? cVar.f35850b : -1;
        }
        bVarO.p(p(i10)).l(o(i10)).i(n(i10));
        PointF pointF = bVar.f35875b;
        if (pointF == null || f11 == -3.4028235E38f || f10 == -3.4028235E38f) {
            bVarO.k(e(bVarO.d()));
            bVarO.h(e(bVarO.c()), 0);
        } else {
            bVarO.k(pointF.x / f10);
            bVarO.h(bVar.f35875b.y / f11, 0);
        }
        return bVarO.a();
    }

    private Charset g(B b10) {
        Charset charsetP = b10.P();
        return charsetP != null ? charsetP : d.f4284c;
    }

    private void h(String str, a aVar, List list, List list2) {
        int i10;
        AbstractC2240a.a(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(f.f17904a, aVar.f35841e);
        if (strArrSplit.length != aVar.f35841e) {
            q.h("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jM = m(strArrSplit[aVar.f35837a]);
        if (jM == -9223372036854775807L) {
            q.h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jM2 = m(strArrSplit[aVar.f35838b]);
        if (jM2 == -9223372036854775807L) {
            q.h("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f35846d;
        c cVar = (map == null || (i10 = aVar.f35839c) == -1) ? null : (c) map.get(strArrSplit[i10].trim());
        String str2 = strArrSplit[aVar.f35840d];
        a aVarF = f(c.b.d(str2).replace("\\N", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).replace("\\n", ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE).replace("\\h", " "), cVar, c.b.b(str2), this.f35847e, this.f35848f);
        int iD = d(jM2, list2, list);
        for (int iD2 = d(jM, list2, list); iD2 < iD; iD2++) {
            ((List) list.get(iD2)).add(aVarF);
        }
    }

    private void i(B b10, List list, List list2, Charset charset) {
        a aVarA = this.f35843a ? this.f35844b : null;
        while (true) {
            String strT = b10.t(charset);
            if (strT == null) {
                return;
            }
            if (strT.startsWith("Format:")) {
                aVarA = a.a(strT);
            } else if (strT.startsWith("Dialogue:")) {
                if (aVarA == null) {
                    q.h("SsaParser", "Skipping dialogue line before complete format: " + strT);
                } else {
                    h(strT, aVarA, list, list2);
                }
            }
        }
    }

    private void j(B b10, Charset charset) {
        while (true) {
            String strT = b10.t(charset);
            if (strT == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strT)) {
                k(b10, charset);
            } else if ("[V4+ Styles]".equalsIgnoreCase(strT)) {
                this.f35846d = l(b10, charset);
            } else if ("[V4 Styles]".equalsIgnoreCase(strT)) {
                q.f("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strT)) {
                return;
            }
        }
    }

    private void k(B b10, Charset charset) {
        while (true) {
            String strT = b10.t(charset);
            if (strT == null) {
                return;
            }
            if (b10.a() != 0 && b10.h(charset) == '[') {
                return;
            }
            String[] strArrSplit = strT.split(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
            if (strArrSplit.length == 2) {
                String strE = K6.b.e(strArrSplit[0].trim());
                strE.getClass();
                if (strE.equals("playresx")) {
                    this.f35847e = Float.parseFloat(strArrSplit[1].trim());
                } else if (strE.equals("playresy")) {
                    try {
                        this.f35848f = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    private static Map l(B b10, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        c.a aVarA = null;
        while (true) {
            String strT = b10.t(charset);
            if (strT == null || (b10.a() != 0 && b10.h(charset) == '[')) {
                break;
            }
            if (strT.startsWith("Format:")) {
                aVarA = c.a.a(strT);
            } else if (strT.startsWith("Style:")) {
                if (aVarA == null) {
                    q.h("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strT);
                } else {
                    c cVarB = c.b(strT, aVarA);
                    if (cVarB != null) {
                        linkedHashMap.put(cVarB.f35849a, cVarB);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private static long m(String str) {
        Matcher matcher = f35842g.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) N.i(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) N.i(matcher.group(2))) * 60000000) + (Long.parseLong((String) N.i(matcher.group(3))) * 1000000) + (Long.parseLong((String) N.i(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    private static int n(int i10) {
        switch (i10) {
            case -1:
                return androidx.customview.widget.a.INVALID_ID;
            case 0:
            default:
                q.h("SsaParser", "Unknown alignment: " + i10);
                return androidx.customview.widget.a.INVALID_ID;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
                return 0;
        }
    }

    private static int o(int i10) {
        switch (i10) {
            case -1:
                return androidx.customview.widget.a.INVALID_ID;
            case 0:
            default:
                q.h("SsaParser", "Unknown alignment: " + i10);
                return androidx.customview.widget.a.INVALID_ID;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case Spacing.BLOCK /* 9 */:
                return 2;
        }
    }

    private static Layout.Alignment p(int i10) {
        switch (i10) {
            case -1:
                return null;
            case 0:
            default:
                q.h("SsaParser", "Unknown alignment: " + i10);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case Spacing.BLOCK /* 9 */:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    @Override // p205p1.s
    public void a(byte[] bArr, int i10, int i11, s.b bVar, InterfaceC2247h interfaceC2247h) {
        long j10;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f35845c.S(bArr, i10 + i11);
        this.f35845c.U(i10);
        Charset charsetG = g(this.f35845c);
        if (!this.f35843a) {
            j(this.f35845c, charsetG);
        }
        i(this.f35845c, arrayList, arrayList2, charsetG);
        long j11 = -9223372036854775807L;
        ArrayList arrayList3 = (bVar.f33611a == -9223372036854775807L || !bVar.f33612b) ? null : new ArrayList();
        int i12 = 0;
        while (i12 < arrayList.size()) {
            List list = (List) arrayList.get(i12);
            if (list.isEmpty() && i12 != 0) {
                j10 = j11;
            } else {
                if (i12 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = ((Long) arrayList2.get(i12)).longValue();
                long jLongValue2 = ((Long) arrayList2.get(i12 + 1)).longValue() - ((Long) arrayList2.get(i12)).longValue();
                j10 = j11;
                long j12 = bVar.f33611a;
                if (j12 == j10 || jLongValue >= j12) {
                    interfaceC2247h.accept(new e(list, jLongValue, jLongValue2));
                } else if (arrayList3 != null) {
                    arrayList3.add(new e(list, jLongValue, jLongValue2));
                }
            }
            i12++;
            j11 = j10;
        }
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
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
