package p097gc;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f28797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f28798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f28799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f28800e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f28801f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f28802g;

    public a(String serialName) {
        q.g(serialName, "serialName");
        this.f28796a = serialName;
        this.f28797b = AbstractC2399p.k();
        this.f28798c = new ArrayList();
        this.f28799d = new HashSet();
        this.f28800e = new ArrayList();
        this.f28801f = new ArrayList();
        this.f28802g = new ArrayList();
    }

    public static /* synthetic */ void b(a aVar, String str, e eVar, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = AbstractC2399p.k();
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        aVar.a(str, eVar, list, z10);
    }

    public final void a(String elementName, e descriptor, List annotations, boolean z10) {
        q.g(elementName, "elementName");
        q.g(descriptor, "descriptor");
        q.g(annotations, "annotations");
        if (this.f28799d.add(elementName)) {
            this.f28798c.add(elementName);
            this.f28800e.add(descriptor);
            this.f28801f.add(annotations);
            this.f28802g.add(Boolean.valueOf(z10));
            return;
        }
        throw new IllegalArgumentException(("Element with name '" + elementName + "' is already registered in " + this.f28796a).toString());
    }

    public final List c() {
        return this.f28797b;
    }

    public final List d() {
        return this.f28801f;
    }

    public final List e() {
        return this.f28800e;
    }

    public final List f() {
        return this.f28798c;
    }

    public final List g() {
        return this.f28802g;
    }

    public final void h(List list) {
        q.g(list, "<set-?>");
        this.f28797b = list;
    }
}
