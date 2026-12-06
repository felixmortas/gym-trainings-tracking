package nc;

import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f32943a = a.f32945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f32944b = new a.C0596a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32945a = new a();

        /* JADX INFO: renamed from: nc.n$a$a, reason: collision with other inner class name */
        private static final class C0596a implements n {
            @Override // nc.n
            public List loadForRequest(u url) {
                kotlin.jvm.internal.q.g(url, "url");
                return AbstractC2399p.k();
            }

            @Override // nc.n
            public void saveFromResponse(u url, List cookies) {
                kotlin.jvm.internal.q.g(url, "url");
                kotlin.jvm.internal.q.g(cookies, "cookies");
            }
        }

        private a() {
        }
    }

    List loadForRequest(u uVar);

    void saveFromResponse(u uVar, List list);
}
