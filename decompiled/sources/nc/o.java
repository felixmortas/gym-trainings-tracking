package nc;

import Cc.C0717h;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f32946a = new o();

    private o() {
    }

    public static final String a(String username, String password, Charset charset) {
        kotlin.jvm.internal.q.g(username, "username");
        kotlin.jvm.internal.q.g(password, "password");
        kotlin.jvm.internal.q.g(charset, "charset");
        return "Basic " + C0717h.f1452d.c(username + ':' + password, charset).a();
    }
}
