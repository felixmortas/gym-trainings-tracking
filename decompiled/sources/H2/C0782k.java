package H2;

import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: H2.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0782k implements p323y2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0777f f3411a = new C0777f();

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public A2.v b(ByteBuffer byteBuffer, int i10, int i11, p323y2.i iVar) {
        return this.f3411a.c(ImageDecoder.createSource(byteBuffer), i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, p323y2.i iVar) {
        return true;
    }
}
