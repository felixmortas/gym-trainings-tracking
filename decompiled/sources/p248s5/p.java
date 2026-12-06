package p248s5;

import java.util.Set;
import p222q5.c;
import p222q5.g;
import p222q5.h;
import p222q5.i;

/* JADX INFO: loaded from: classes2.dex */
final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f35645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f35646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s f35647c;

    p(Set set, o oVar, s sVar) {
        this.f35645a = set;
        this.f35646b = oVar;
        this.f35647c = sVar;
    }

    @Override // p222q5.i
    public h a(String str, Class cls, c cVar, g gVar) {
        if (this.f35645a.contains(cVar)) {
            return new r(this.f35646b, str, cVar, gVar, this.f35647c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, this.f35645a));
    }
}
