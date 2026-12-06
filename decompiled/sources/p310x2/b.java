package p310x2;

import A2.v;
import java.nio.ByteBuffer;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f38100a;

    public b(a aVar) {
        this.f38100a = aVar;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(ByteBuffer byteBuffer, int i10, int i11, i iVar) {
        return this.f38100a.b(byteBuffer, i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, i iVar) {
        return this.f38100a.d(byteBuffer, iVar);
    }
}
