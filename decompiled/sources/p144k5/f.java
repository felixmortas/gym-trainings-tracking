package p144k5;

import A2.v;
import com.github.penfeizhou.animation.io.d;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p062e5.c;
import p118i5.h;
import p183n5.m;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes2.dex */
public class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f30808a;

    public f(k kVar) {
        this.f30808a = kVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, i iVar) {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f30808a.b(ByteBuffer.wrap(bArrE), i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, i iVar) {
        if (!((Boolean) iVar.a(a.f30791b)).booleanValue() && m.a(new d(inputStream))) {
            return true;
        }
        if (!((Boolean) iVar.a(a.f30792c)).booleanValue() && p020b5.d.a(new d(inputStream))) {
            return true;
        }
        if (((Boolean) iVar.a(a.f30790a)).booleanValue() || !h.b(new d(inputStream))) {
            return !((Boolean) iVar.a(a.f30794e)).booleanValue() && c.a(new d(inputStream));
        }
        return true;
    }
}
