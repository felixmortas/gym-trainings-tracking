package H2;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: H2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0780i implements p323y2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f3410a;

    public C0780i(v vVar) {
        this.f3410a = vVar;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public A2.v b(ByteBuffer byteBuffer, int i10, int i11, p323y2.i iVar) {
        return this.f3410a.g(byteBuffer, i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ByteBuffer byteBuffer, p323y2.i iVar) {
        return this.f3410a.q(byteBuffer);
    }
}
