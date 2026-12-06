package p130j4;

import D3.d;
import com.facebook.imagepipeline.image.h;
import java.io.IOException;
import java.io.InputStream;
import p285v3.b;
import p285v3.k;
import p285v3.p;
import p324y3.a;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f30530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f30531h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30526c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30525b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30527d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30529f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30528e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f30524a = 0;

    public g(a aVar) {
        this.f30531h = (a) k.g(aVar);
    }

    private boolean a(InputStream inputStream) throws Throwable {
        int i10;
        int i11 = this.f30528e;
        while (this.f30524a != 6 && (i10 = inputStream.read()) != -1) {
            try {
                int i12 = this.f30526c;
                this.f30526c = i12 + 1;
                if (this.f30530g) {
                    this.f30524a = 6;
                    this.f30530g = false;
                    return false;
                }
                int i13 = this.f30524a;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 != 3) {
                                if (i13 == 4) {
                                    this.f30524a = 5;
                                } else if (i13 != 5) {
                                    k.i(false);
                                } else {
                                    int i14 = ((this.f30525b << 8) + i10) - 2;
                                    d.a(inputStream, i14);
                                    this.f30526c += i14;
                                    this.f30524a = 2;
                                }
                            } else if (i10 == 255) {
                                this.f30524a = 3;
                            } else if (i10 == 0) {
                                this.f30524a = 2;
                            } else if (i10 == 217) {
                                this.f30530g = true;
                                f(i12 - 1);
                                this.f30524a = 2;
                            } else {
                                if (i10 == 218) {
                                    f(i12 - 1);
                                }
                                if (b(i10)) {
                                    this.f30524a = 4;
                                } else {
                                    this.f30524a = 2;
                                }
                            }
                        } else if (i10 == 255) {
                            this.f30524a = 3;
                        }
                    } else if (i10 == 216) {
                        this.f30524a = 2;
                    } else {
                        this.f30524a = 6;
                    }
                } else if (i10 == 255) {
                    this.f30524a = 1;
                } else {
                    this.f30524a = 6;
                }
                this.f30525b = i10;
            } catch (IOException e10) {
                p.a(e10);
            }
        }
        return (this.f30524a == 6 || this.f30528e == i11) ? false : true;
    }

    private static boolean b(int i10) {
        if (i10 == 1) {
            return false;
        }
        return ((i10 >= 208 && i10 <= 215) || i10 == 217 || i10 == 216) ? false : true;
    }

    private void f(int i10) {
        int i11 = this.f30527d;
        if (i11 > 0) {
            this.f30529f = i10;
        }
        this.f30527d = i11 + 1;
        this.f30528e = i11;
    }

    public int c() {
        return this.f30529f;
    }

    public int d() {
        return this.f30528e;
    }

    public boolean e() {
        return this.f30530g;
    }

    public boolean g(h hVar) {
        if (this.f30524a == 6 || hVar.a0() <= this.f30526c) {
            return false;
        }
        p324y3.g gVar = new p324y3.g(hVar.X(), (byte[]) this.f30531h.get(16384), this.f30531h);
        try {
            d.a(gVar, this.f30526c);
            return a(gVar);
        } catch (IOException e10) {
            p.a(e10);
            return false;
        } finally {
            b.b(gVar);
        }
    }
}
