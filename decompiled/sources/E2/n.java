package E2;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface n {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p323y2.f f1929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List f1930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.bumptech.glide.load.data.d f1931c;

        public a(p323y2.f fVar, com.bumptech.glide.load.data.d dVar) {
            this(fVar, Collections.EMPTY_LIST, dVar);
        }

        public a(p323y2.f fVar, List list, com.bumptech.glide.load.data.d dVar) {
            this.f1929a = (p323y2.f) S2.k.d(fVar);
            this.f1930b = (List) S2.k.d(list);
            this.f1931c = (com.bumptech.glide.load.data.d) S2.k.d(dVar);
        }
    }

    boolean a(Object obj);

    a b(Object obj, int i10, int i11, p323y2.i iVar);
}
