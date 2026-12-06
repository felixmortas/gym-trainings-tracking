package p310x2;

import A2.v;
import java.io.InputStream;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public class e implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f38106a;

    public e(a aVar) {
        this.f38106a = aVar;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, i iVar) {
        return this.f38106a.a(inputStream, i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, i iVar) {
        return this.f38106a.c(inputStream, iVar);
    }
}
