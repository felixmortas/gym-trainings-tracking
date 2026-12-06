package p130j4;

import com.facebook.imagepipeline.image.l;
import com.facebook.imagepipeline.image.m;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.Collections;
import java.util.List;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class h implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f30532a;

    private static class a implements b {
        @Override // j4.h.b
        public List a() {
            return Collections.EMPTY_LIST;
        }

        @Override // j4.h.b
        public int b() {
            return 0;
        }

        private a() {
        }
    }

    public interface b {
        List a();

        int b();
    }

    public h() {
        this(new a());
    }

    @Override // p130j4.f
    public int a(int i10) {
        List listA = this.f30532a.a();
        if (listA == null || listA.isEmpty()) {
            return i10 + 1;
        }
        for (int i11 = 0; i11 < listA.size(); i11++) {
            if (((Integer) listA.get(i11)).intValue() > i10) {
                return ((Integer) listA.get(i11)).intValue();
            }
        }
        return ViewDefaults.NUMBER_OF_LINES;
    }

    @Override // p130j4.f
    public m b(int i10) {
        return l.d(i10, i10 >= this.f30532a.b(), false);
    }

    @Override // p130j4.f
    public boolean c() {
        return true;
    }

    public h(b bVar) {
        this.f30532a = (b) k.g(bVar);
    }
}
