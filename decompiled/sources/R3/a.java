package R3;

import P3.c;
import android.graphics.drawable.Animatable;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f6370c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6371d = -1;

    public a(b bVar) {
        this.f6369b = bVar;
    }

    @Override // P3.c, P3.d
    public void onFinalImageSet(String id, Object obj, Animatable animatable) {
        q.g(id, "id");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f6371d = jCurrentTimeMillis;
        b bVar = this.f6369b;
        if (bVar != null) {
            bVar.a(jCurrentTimeMillis - this.f6370c);
        }
    }

    @Override // P3.c, P3.d
    public void onSubmit(String id, Object obj) {
        q.g(id, "id");
        this.f6370c = System.currentTimeMillis();
    }
}
