package Rb;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: Rb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0867d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0867d f6523a = new C0867d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f6524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f6525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Charset f6526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Charset f6527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f6528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f6529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile Charset f6530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile Charset f6531i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.q.f(charsetForName, "forName(...)");
        f6524b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        kotlin.jvm.internal.q.f(charsetForName2, "forName(...)");
        f6525c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        kotlin.jvm.internal.q.f(charsetForName3, "forName(...)");
        f6526d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        kotlin.jvm.internal.q.f(charsetForName4, "forName(...)");
        f6527e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.q.f(charsetForName5, "forName(...)");
        f6528f = charsetForName5;
        Charset charsetForName6 = Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.q.f(charsetForName6, "forName(...)");
        f6529g = charsetForName6;
    }

    private C0867d() {
    }

    public final Charset a() {
        Charset charset = f6531i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        kotlin.jvm.internal.q.f(charsetForName, "forName(...)");
        f6531i = charsetForName;
        return charsetForName;
    }

    public final Charset b() {
        Charset charset = f6530h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        kotlin.jvm.internal.q.f(charsetForName, "forName(...)");
        f6530h = charsetForName;
        return charsetForName;
    }
}
