package V4;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f8731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f8732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8733c;

    public f(Context context, int i10) {
        this.f8731a = context;
        this.f8733c = i10;
        a aVar = new a(5);
        this.f8732b = aVar;
        aVar.a(context.getApplicationInfo().sourceDir);
    }

    @Override // V4.i
    public h get() {
        return new e(new g(this.f8731a, this.f8732b), new b(this.f8731a, this.f8732b), new l(), new c(this.f8731a), new j(this.f8733c), new d(), new k(), new l());
    }
}
