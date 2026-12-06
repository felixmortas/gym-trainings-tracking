package Mb;

import java.util.Random;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends Mb.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4940c = new a();

    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // Mb.a
    public Random h() {
        Object obj = this.f4940c.get();
        q.f(obj, "get(...)");
        return (Random) obj;
    }
}
