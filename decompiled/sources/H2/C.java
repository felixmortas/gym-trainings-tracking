package H2;

import android.graphics.ImageDecoder;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class C implements p323y2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0777f f3367a = new C0777f();

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public A2.v b(InputStream inputStream, int i10, int i11, p323y2.i iVar) {
        return this.f3367a.c(ImageDecoder.createSource(S2.a.b(inputStream)), i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, p323y2.i iVar) {
        return true;
    }
}
