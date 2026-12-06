package p309x1;

import android.text.TextUtils;
import java.util.ArrayList;
import p152l0.C;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p205p1.i;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class g implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f38090a = new B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f38091b = new b();

    private static int d(B b10) {
        int i10 = -1;
        int iF = 0;
        while (i10 == -1) {
            iF = b10.f();
            String strS = b10.s();
            if (strS == null) {
                i10 = 0;
            } else if ("STYLE".equals(strS)) {
                i10 = 2;
            } else {
                i10 = strS.startsWith("NOTE") ? 1 : 3;
            }
        }
        b10.U(iF);
        return i10;
    }

    private static void e(B b10) {
        while (!TextUtils.isEmpty(b10.s())) {
        }
    }

    @Override // p205p1.s
    public void a(byte[] bArr, int i10, int i11, s.b bVar, InterfaceC2247h interfaceC2247h) {
        d dVarN;
        this.f38090a.S(bArr, i11 + i10);
        this.f38090a.U(i10);
        ArrayList arrayList = new ArrayList();
        try {
            h.e(this.f38090a);
            while (!TextUtils.isEmpty(this.f38090a.s())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iD = d(this.f38090a);
                if (iD == 0) {
                    i.c(new j(arrayList2), bVar, interfaceC2247h);
                    return;
                }
                if (iD == 1) {
                    e(this.f38090a);
                } else if (iD == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new IllegalArgumentException("A style block was found after the first cue.");
                    }
                    this.f38090a.s();
                    arrayList.addAll(this.f38091b.d(this.f38090a));
                } else if (iD == 3 && (dVarN = e.n(this.f38090a, arrayList)) != null) {
                    arrayList2.add(dVarN);
                }
            }
        } catch (C e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    @Override // p205p1.s
    public int c() {
        return 1;
    }
}
