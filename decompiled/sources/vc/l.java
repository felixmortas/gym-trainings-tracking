package vc;

import Cc.InterfaceC0716g;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f37099a = a.f37101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f37100b = new a.C0648a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f37101a = new a();

        /* JADX INFO: renamed from: vc.l$a$a, reason: collision with other inner class name */
        private static final class C0648a implements l {
            @Override // vc.l
            public boolean a(int i10, InterfaceC0716g source, int i11, boolean z10) {
                q.g(source, "source");
                source.skip(i11);
                return true;
            }

            @Override // vc.l
            public boolean b(int i10, List requestHeaders) {
                q.g(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // vc.l
            public boolean c(int i10, List responseHeaders, boolean z10) {
                q.g(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // vc.l
            public void d(int i10, b errorCode) {
                q.g(errorCode, "errorCode");
            }
        }

        private a() {
        }
    }

    boolean a(int i10, InterfaceC0716g interfaceC0716g, int i11, boolean z10);

    boolean b(int i10, List list);

    boolean c(int i10, List list, boolean z10);

    void d(int i10, b bVar);
}
