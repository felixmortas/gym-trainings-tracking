package S0;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f6567c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6568a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6569b = -1;

    private boolean b(String str) {
        Matcher matcher = f6567c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) p191o0.N.i(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) p191o0.N.i(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f6568a = i10;
            this.f6569b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.f6568a == -1 || this.f6569b == -1) ? false : true;
    }

    public boolean c(p152l0.A a10) {
        for (int i10 = 0; i10 < a10.w(); i10++) {
            l0.A.b bVarV = a10.v(i10);
            if (bVarV instanceof p086g1.e) {
                p086g1.e eVar = (p086g1.e) bVarV;
                if ("iTunSMPB".equals(eVar.f28268c) && b(eVar.f28269d)) {
                    return true;
                }
            } else if (bVarV instanceof p086g1.k) {
                p086g1.k kVar = (p086g1.k) bVarV;
                if ("com.apple.iTunes".equals(kVar.f28281b) && "iTunSMPB".equals(kVar.f28282c) && b(kVar.f28283d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}
