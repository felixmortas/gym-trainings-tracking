package A2;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class e implements C2.a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p323y2.d f257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p323y2.i f259c;

    e(p323y2.d dVar, Object obj, p323y2.i iVar) {
        this.f257a = dVar;
        this.f258b = obj;
        this.f259c = iVar;
    }

    @Override // C2.a.b
    public boolean a(File file) {
        return this.f257a.a(this.f258b, file, this.f259c);
    }
}
