package F4;

import Rb.C0867d;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.C1512z;
import com.facebook.X;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L f2350a = new L();

    private L() {
    }

    public static final com.facebook.Q a(String authorizationCode, String redirectUri, String codeVerifier) {
        kotlin.jvm.internal.q.g(authorizationCode, "authorizationCode");
        kotlin.jvm.internal.q.g(redirectUri, "redirectUri");
        kotlin.jvm.internal.q.g(codeVerifier, "codeVerifier");
        Bundle bundle = new Bundle();
        bundle.putString("code", authorizationCode);
        bundle.putString("client_id", com.facebook.M.n());
        bundle.putString("redirect_uri", redirectUri);
        bundle.putString("code_verifier", codeVerifier);
        com.facebook.Q qX = com.facebook.Q.f19280n.x(null, "oauth/access_token", null);
        qX.I(X.GET);
        qX.J(bundle);
        return qX;
    }

    public static final String b(String codeVerifier, EnumC0747a codeChallengeMethod) {
        kotlin.jvm.internal.q.g(codeVerifier, "codeVerifier");
        kotlin.jvm.internal.q.g(codeChallengeMethod, "codeChallengeMethod");
        if (!d(codeVerifier)) {
            throw new C1512z("Invalid Code Verifier.");
        }
        if (codeChallengeMethod == EnumC0747a.PLAIN) {
            return codeVerifier;
        }
        try {
            byte[] bytes = codeVerifier.getBytes(C0867d.f6528f);
            kotlin.jvm.internal.q.f(bytes, "this as java.lang.String).getBytes(charset)");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            kotlin.jvm.internal.q.f(strEncodeToString, "{\n      // try to genera… or Base64.NO_WRAP)\n    }");
            return strEncodeToString;
        } catch (Exception e10) {
            throw new C1512z(e10);
        }
    }

    public static final String c() {
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(86) + 43;
        List listR0 = AbstractC2399p.r0(AbstractC2399p.r0(AbstractC2399p.r0(AbstractC2399p.r0(AbstractC2399p.q0(AbstractC2399p.p0(new Ob.c('a', 'z'), new Ob.c('A', 'Z')), new Ob.c('0', '9')), '-'), Character.valueOf(com.amazon.a.a.o.c.a.b.f17916a)), '_'), '~');
        ArrayList arrayList = new ArrayList(iNextInt);
        for (int i10 = 0; i10 < iNextInt; i10++) {
            Character ch = (Character) listR0.get(secureRandom.nextInt(listR0.size()));
            ch.charValue();
            arrayList.add(ch);
        }
        return AbstractC2399p.k0(arrayList, "", null, null, 0, null, null, 62, null);
    }

    public static final boolean d(String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new Rb.j("^[-._~A-Za-z0-9]+$").d(str);
    }
}
