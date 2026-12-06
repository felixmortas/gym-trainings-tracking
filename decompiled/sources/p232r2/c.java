package p232r2;

import A0.u;
import J0.D;
import com.brentvatne.exoplayer.InterfaceC1359g;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p152l0.x;
import p193o2.i;
import p230r0.g;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f35075d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile c f35076e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC1359g f35078b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f35077a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList f35079c = new ArrayList();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final c a() {
            c cVar;
            c cVar2 = c.f35076e;
            if (cVar2 != null) {
                return cVar2;
            }
            synchronized (this) {
                cVar = c.f35076e;
                if (cVar == null) {
                    cVar = new c();
                    c.f35076e = cVar;
                }
            }
            return cVar;
        }

        private a() {
        }
    }

    @Override // p232r2.b
    public void a(String id, Object player) {
        q.g(id, "id");
        q.g(player, "player");
        Iterator it = this.f35077a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(id, player);
        }
    }

    @Override // p232r2.b
    public void b(String id, Object player) {
        q.g(id, "id");
        q.g(player, "player");
        Iterator it = this.f35077a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b(id, player);
        }
    }

    public final InterfaceC1359g e() {
        return this.f35078b;
    }

    public final u f(i source, u drmSessionManager) {
        q.g(source, "source");
        q.g(drmSessionManager, "drmSessionManager");
        Iterator it = this.f35077a.iterator();
        q.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            q.f(next, "next(...)");
        }
        return null;
    }

    public final g.a g(i source, g.a mediaDataSourceFactory) {
        q.g(source, "source");
        q.g(mediaDataSourceFactory, "mediaDataSourceFactory");
        Iterator it = this.f35077a.iterator();
        q.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            q.f(next, "next(...)");
        }
        return null;
    }

    public final x.c h(i source, x.c mediaItemBuilder) {
        q.g(source, "source");
        q.g(mediaItemBuilder, "mediaItemBuilder");
        Iterator it = this.f35077a.iterator();
        q.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            q.f(next, "next(...)");
        }
        return null;
    }

    public final D.a i(i source, D.a mediaSourceFactory, g.a mediaDataSourceFactory) {
        q.g(source, "source");
        q.g(mediaSourceFactory, "mediaSourceFactory");
        q.g(mediaDataSourceFactory, "mediaDataSourceFactory");
        Iterator it = this.f35077a.iterator();
        q.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            q.f(next, "next(...)");
        }
        return null;
    }

    public final void j(Object newInstance) {
        q.g(newInstance, "newInstance");
        if (this.f35079c.size() > 2) {
            p219q2.a.a("ReactNativeVideoManager", "multiple Video displayed ?");
        }
        this.f35079c.add(newInstance);
    }

    public final boolean k(i source) {
        q.g(source, "source");
        Iterator it = this.f35077a.iterator();
        q.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            q.f(next, "next(...)");
        }
        return false;
    }

    public final void l(Object newInstance) {
        q.g(newInstance, "newInstance");
        this.f35079c.remove(newInstance);
    }
}
