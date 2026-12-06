package nc;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import p306wb.AbstractC2392i;

/* JADX INFO: loaded from: classes3.dex */
public interface q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f32954a = a.f32956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f32955b = new a.C0597a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f32956a = new a();

        /* JADX INFO: renamed from: nc.q$a$a, reason: collision with other inner class name */
        private static final class C0597a implements q {
            @Override // nc.q
            public List a(String hostname) throws UnknownHostException {
                kotlin.jvm.internal.q.g(hostname, "hostname");
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(hostname);
                    kotlin.jvm.internal.q.f(allByName, "getAllByName(hostname)");
                    return AbstractC2392i.f0(allByName);
                } catch (NullPointerException e10) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of " + hostname);
                    unknownHostException.initCause(e10);
                    throw unknownHostException;
                }
            }
        }

        private a() {
        }
    }

    List a(String str);
}
