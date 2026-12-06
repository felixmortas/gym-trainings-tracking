package androidx.work;

import T1.g;
import T1.q;
import T1.x;
import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class WorkerParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UUID f16446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f16447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f16448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f16449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f16451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p003a2.b f16452g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private x f16453h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private q f16454i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g f16455j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f16456k;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List f16457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List f16458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Network f16459c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f16457a = list;
            this.f16458b = list;
        }
    }

    public WorkerParameters(UUID uuid, b bVar, Collection collection, a aVar, int i10, int i11, Executor executor, p003a2.b bVar2, x xVar, q qVar, g gVar) {
        this.f16446a = uuid;
        this.f16447b = bVar;
        this.f16448c = new HashSet(collection);
        this.f16449d = aVar;
        this.f16450e = i10;
        this.f16456k = i11;
        this.f16451f = executor;
        this.f16452g = bVar2;
        this.f16453h = xVar;
        this.f16454i = qVar;
        this.f16455j = gVar;
    }

    public Executor a() {
        return this.f16451f;
    }

    public g b() {
        return this.f16455j;
    }

    public UUID c() {
        return this.f16446a;
    }

    public b d() {
        return this.f16447b;
    }

    public int e() {
        return this.f16450e;
    }

    public p003a2.b f() {
        return this.f16452g;
    }

    public x g() {
        return this.f16453h;
    }
}
