package p310x2;

import A2.v;
import B2.b;
import java.io.InputStream;
import p323y2.i;
import p323y2.k;

/* JADX INFO: loaded from: classes.dex */
public class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f38107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f38108b;

    public f(k kVar, b bVar) {
        this.f38107a = kVar;
        this.f38108b = bVar;
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public v b(InputStream inputStream, int i10, int i11, i iVar) {
        return this.f38107a.d(inputStream, i10, i11, iVar);
    }

    @Override // p323y2.k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(InputStream inputStream, i iVar) {
        return this.f38107a.l(inputStream, iVar);
    }
}
