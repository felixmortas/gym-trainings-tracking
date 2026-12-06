package p302w7;

import java.nio.charset.StandardCharsets;
import p224q7.b;

/* JADX INFO: loaded from: classes2.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f37451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private l f37452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final StringBuilder f37453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f37454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f37455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f37456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f37457g;

    h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb2 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i10 = 0; i10 < length; i10++) {
            char c10 = (char) (bytes[i10] & 255);
            if (c10 == '?' && str.charAt(i10) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb2.append(c10);
        }
        this.f37451a = sb2.toString();
        this.f37452b = l.FORCE_NONE;
        this.f37453c = new StringBuilder(str.length());
        this.f37455e = -1;
    }

    private int h() {
        return this.f37451a.length() - this.f37457g;
    }

    public int a() {
        return this.f37453c.length();
    }

    public StringBuilder b() {
        return this.f37453c;
    }

    public char c() {
        return this.f37451a.charAt(this.f37454d);
    }

    public String d() {
        return this.f37451a;
    }

    public int e() {
        return this.f37455e;
    }

    public int f() {
        return h() - this.f37454d;
    }

    public k g() {
        return this.f37456f;
    }

    public boolean i() {
        return this.f37454d < h();
    }

    public void j() {
        this.f37455e = -1;
    }

    public void k() {
        this.f37456f = null;
    }

    public void m(int i10) {
        this.f37457g = i10;
    }

    public void n(l lVar) {
        this.f37452b = lVar;
    }

    public void o(int i10) {
        this.f37455e = i10;
    }

    public void p() {
        q(a());
    }

    public void q(int i10) {
        k kVar = this.f37456f;
        if (kVar == null || i10 > kVar.a()) {
            this.f37456f = k.l(i10, this.f37452b, null, null, true);
        }
    }

    public void r(char c10) {
        this.f37453c.append(c10);
    }

    public void s(String str) {
        this.f37453c.append(str);
    }

    public void l(b bVar, b bVar2) {
    }
}
