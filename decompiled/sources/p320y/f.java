package p320y;

import com.revenuecat.purchases.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    m f38376d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f38378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f38379g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f38373a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38374b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38375c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    a f38377e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f38380h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    g f38381i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f38382j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List f38383k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    List f38384l = new ArrayList();

    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(m mVar) {
        this.f38376d = mVar;
    }

    @Override // p320y.d
    public void a(d dVar) {
        Iterator it = this.f38384l.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f38382j) {
                return;
            }
        }
        this.f38375c = true;
        d dVar2 = this.f38373a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f38374b) {
            this.f38376d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : this.f38384l) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f38382j) {
            g gVar = this.f38381i;
            if (gVar != null) {
                if (!gVar.f38382j) {
                    return;
                } else {
                    this.f38378f = this.f38380h * gVar.f38379g;
                }
            }
            d(fVar.f38379g + this.f38378f);
        }
        d dVar3 = this.f38373a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f38383k.add(dVar);
        if (this.f38382j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f38384l.clear();
        this.f38383k.clear();
        this.f38382j = false;
        this.f38379g = 0;
        this.f38375c = false;
        this.f38374b = false;
    }

    public void d(int i10) {
        if (this.f38382j) {
            return;
        }
        this.f38382j = true;
        this.f38379g = i10;
        for (d dVar : this.f38383k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f38376d.f38409b.r());
        sb2.append(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
        sb2.append(this.f38377e);
        sb2.append("(");
        sb2.append(this.f38382j ? Integer.valueOf(this.f38379g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f38384l.size());
        sb2.append(":d=");
        sb2.append(this.f38383k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
