package p201oa;

import Ea.a;
import java.io.IOException;
import java.util.List;
import p227qa.e;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f33477a = new b();

    private b() {
    }

    static b c() {
        return f33477a;
    }

    @Override // p201oa.c
    public List b(byte[] bArr) throws a {
        try {
            return e.k().a((a) a.f2020f.d(bArr));
        } catch (IOException | IllegalStateException e10) {
            throw new a(e10);
        }
    }
}
