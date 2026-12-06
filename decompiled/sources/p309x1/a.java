package p309x1;

import java.util.ArrayList;
import java.util.Collections;
import p191o0.AbstractC2240a;
import p191o0.B;
import p191o0.InterfaceC2247h;
import p191o0.N;
import p205p1.e;
import p205p1.s;

/* JADX INFO: loaded from: classes.dex */
public final class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f38041a = new B();

    private static p178n0.a d(B b10, int i10) {
        CharSequence charSequenceQ = null;
        n0.a.b bVarO = null;
        while (i10 > 0) {
            AbstractC2240a.b(i10 >= 8, "Incomplete vtt cue box header found.");
            int iQ = b10.q();
            int iQ2 = b10.q();
            int i11 = iQ - 8;
            String strJ = N.J(b10.e(), b10.f(), i11);
            b10.V(i11);
            i10 = (i10 - 8) - i11;
            if (iQ2 == 1937011815) {
                bVarO = e.o(strJ);
            } else if (iQ2 == 1885436268) {
                charSequenceQ = e.q(null, strJ.trim(), Collections.EMPTY_LIST);
            }
        }
        if (charSequenceQ == null) {
            charSequenceQ = "";
        }
        return bVarO != null ? bVarO.o(charSequenceQ).a() : e.l(charSequenceQ);
    }

    @Override // p205p1.s
    public void a(byte[] bArr, int i10, int i11, s.b bVar, InterfaceC2247h interfaceC2247h) {
        this.f38041a.S(bArr, i11 + i10);
        this.f38041a.U(i10);
        ArrayList arrayList = new ArrayList();
        while (this.f38041a.a() > 0) {
            AbstractC2240a.b(this.f38041a.a() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iQ = this.f38041a.q();
            if (this.f38041a.q() == 1987343459) {
                arrayList.add(d(this.f38041a, iQ - 8));
            } else {
                this.f38041a.V(iQ - 8);
            }
        }
        interfaceC2247h.accept(new e(arrayList, -9223372036854775807L, -9223372036854775807L));
    }

    @Override // p205p1.s
    public int c() {
        return 2;
    }
}
