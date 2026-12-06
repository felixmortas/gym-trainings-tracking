package G0;

import O0.n;
import android.net.Uri;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n.a f3012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3013b;

    public b(n.a aVar, List list) {
        this.f3012a = aVar;
        this.f3013b = list;
    }

    @Override // O0.n.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a a(Uri uri, InputStream inputStream) {
        a aVar = (a) this.f3012a.a(uri, inputStream);
        List list = this.f3013b;
        return (list == null || list.isEmpty()) ? aVar : (a) aVar.a(this.f3013b);
    }
}
