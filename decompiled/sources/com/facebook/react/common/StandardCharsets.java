package com.facebook.react.common;

import java.nio.charset.Charset;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class StandardCharsets {
    public static final StandardCharsets INSTANCE = new StandardCharsets();
    public static final Charset UTF_16;
    public static final Charset UTF_16BE;
    public static final Charset UTF_16LE;
    public static final Charset UTF_8;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        q.f(charsetForName, "forName(...)");
        UTF_8 = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        q.f(charsetForName2, "forName(...)");
        UTF_16 = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        q.f(charsetForName3, "forName(...)");
        UTF_16BE = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        q.f(charsetForName4, "forName(...)");
        UTF_16LE = charsetForName4;
    }

    private StandardCharsets() {
    }
}
