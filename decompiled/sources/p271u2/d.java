package p271u2;

import android.util.Log;
import com.facebook.react.uimanager.ViewDefaults;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f36145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f36146c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f36144a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36147d = 0;

    private boolean b() {
        return this.f36146c.f36132b != 0;
    }

    private int d() {
        try {
            return this.f36145b.get() & 255;
        } catch (Exception unused) {
            this.f36146c.f36132b = 1;
            return 0;
        }
    }

    private void e() {
        this.f36146c.f36134d.f36120a = n();
        this.f36146c.f36134d.f36121b = n();
        this.f36146c.f36134d.f36122c = n();
        this.f36146c.f36134d.f36123d = n();
        int iD = d();
        boolean z10 = (iD & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        b bVar = this.f36146c.f36134d;
        bVar.f36124e = (iD & 64) != 0;
        if (z10) {
            bVar.f36130k = g(iPow);
        } else {
            bVar.f36130k = null;
        }
        this.f36146c.f36134d.f36129j = this.f36145b.position();
        r();
        if (b()) {
            return;
        }
        c cVar = this.f36146c;
        cVar.f36133c++;
        cVar.f36135e.add(cVar.f36134d);
    }

    private void f() {
        int iD = d();
        this.f36147d = iD;
        if (iD <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                int i12 = this.f36147d;
                if (i10 >= i12) {
                    return;
                }
                i11 = i12 - i10;
                this.f36145b.get(this.f36144a, i10, i11);
                i10 += i11;
            } catch (Exception e10) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i10 + " count: " + i11 + " blockSize: " + this.f36147d, e10);
                }
                this.f36146c.f36132b = 1;
                return;
            }
        }
    }

    private int[] g(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f36145b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e10);
            }
            this.f36146c.f36132b = 1;
            return iArr;
        }
    }

    private void h() {
        i(ViewDefaults.NUMBER_OF_LINES);
    }

    private void i(int i10) {
        boolean z10 = false;
        while (!z10 && !b() && this.f36146c.f36133c <= i10) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f36146c.f36134d = new b();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.f36144a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                c cVar = this.f36146c;
                if (cVar.f36134d == null) {
                    cVar.f36134d = new b();
                }
                e();
            } else if (iD != 59) {
                this.f36146c.f36132b = 1;
            } else {
                z10 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        b bVar = this.f36146c.f36134d;
        int i10 = (iD & 28) >> 2;
        bVar.f36126g = i10;
        if (i10 == 0) {
            bVar.f36126g = 1;
        }
        bVar.f36125f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        b bVar2 = this.f36146c.f36134d;
        bVar2.f36128i = iN * 10;
        bVar2.f36127h = d();
        d();
    }

    private void k() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) d());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f36146c.f36132b = 1;
            return;
        }
        l();
        if (!this.f36146c.f36138h || b()) {
            return;
        }
        c cVar = this.f36146c;
        cVar.f36131a = g(cVar.f36139i);
        c cVar2 = this.f36146c;
        cVar2.f36142l = cVar2.f36131a[cVar2.f36140j];
    }

    private void l() {
        this.f36146c.f36136f = n();
        this.f36146c.f36137g = n();
        int iD = d();
        c cVar = this.f36146c;
        cVar.f36138h = (iD & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0;
        cVar.f36139i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f36146c.f36140j = d();
        this.f36146c.f36141k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f36144a;
            if (bArr[0] == 1) {
                this.f36146c.f36143m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f36147d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f36145b.getShort();
    }

    private void o() {
        this.f36145b = null;
        Arrays.fill(this.f36144a, (byte) 0);
        this.f36146c = new c();
        this.f36147d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f36145b.position(Math.min(this.f36145b.position() + iD, this.f36145b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f36145b = null;
        this.f36146c = null;
    }

    public c c() {
        if (this.f36145b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f36146c;
        }
        k();
        if (!b()) {
            h();
            c cVar = this.f36146c;
            if (cVar.f36133c < 0) {
                cVar.f36132b = 1;
            }
        }
        return this.f36146c;
    }

    public d p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f36145b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f36145b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
