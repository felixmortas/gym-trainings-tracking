package H2;

import android.graphics.drawable.BitmapDrawable;
import java.io.File;

/* JADX INFO: renamed from: H2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0773b implements p323y2.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B2.d f3402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p323y2.l f3403b;

    public C0773b(B2.d dVar, p323y2.l lVar) {
        this.f3402a = dVar;
        this.f3403b = lVar;
    }

    @Override // p323y2.l
    public p323y2.c b(p323y2.i iVar) {
        return this.f3403b.b(iVar);
    }

    @Override // p323y2.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(A2.v vVar, File file, p323y2.i iVar) {
        return this.f3403b.a(new C0778g(((BitmapDrawable) vVar.get()).getBitmap(), this.f3402a), file, iVar);
    }
}
