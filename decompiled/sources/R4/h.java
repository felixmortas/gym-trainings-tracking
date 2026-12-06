package R4;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.C1512z;
import com.facebook.M;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import p286v4.Y;
import p286v4.Z;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f6388a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f6389b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f6390c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f6391d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f6392e = new b();

    private static final class a extends c {
        @Override // R4.h.c
        public void b(S4.g linkContent) {
            q.g(linkContent, "linkContent");
            if (!Y.e0(linkContent.z())) {
                throw new C1512z("Cannot share link content with quote using the share api");
            }
        }

        @Override // R4.h.c
        public void d(S4.i mediaContent) {
            q.g(mediaContent, "mediaContent");
            throw new C1512z("Cannot share ShareMediaContent using the share api");
        }

        @Override // R4.h.c
        public void e(S4.j photo) {
            q.g(photo, "photo");
            h.f6388a.v(photo, this);
        }

        @Override // R4.h.c
        public void i(S4.n videoContent) {
            q.g(videoContent, "videoContent");
            if (!Y.e0(videoContent.v())) {
                throw new C1512z("Cannot share video content with place IDs using the share api");
            }
            if (!Y.f0(videoContent.o())) {
                throw new C1512z("Cannot share video content with people IDs using the share api");
            }
            if (!Y.e0(videoContent.w())) {
                throw new C1512z("Cannot share video content with referrer URL using the share api");
            }
        }
    }

    private static final class b extends c {
        @Override // R4.h.c
        public void g(S4.l lVar) {
            h.f6388a.y(lVar, this);
        }
    }

    public static class c {
        public void a(S4.d cameraEffectContent) {
            q.g(cameraEffectContent, "cameraEffectContent");
            h.f6388a.l(cameraEffectContent);
        }

        public void b(S4.g linkContent) {
            q.g(linkContent, "linkContent");
            h.f6388a.q(linkContent, this);
        }

        public void c(S4.h medium) {
            q.g(medium, "medium");
            h.s(medium, this);
        }

        public void d(S4.i mediaContent) {
            q.g(mediaContent, "mediaContent");
            h.f6388a.r(mediaContent, this);
        }

        public void e(S4.j photo) {
            q.g(photo, "photo");
            h.f6388a.w(photo, this);
        }

        public void f(S4.k photoContent) {
            q.g(photoContent, "photoContent");
            h.f6388a.u(photoContent, this);
        }

        public void g(S4.l lVar) {
            h.f6388a.y(lVar, this);
        }

        public void h(S4.m mVar) {
            h.f6388a.z(mVar, this);
        }

        public void i(S4.n videoContent) {
            q.g(videoContent, "videoContent");
            h.f6388a.A(videoContent, this);
        }
    }

    private static final class d extends c {
        @Override // R4.h.c
        public void d(S4.i mediaContent) {
            q.g(mediaContent, "mediaContent");
            throw new C1512z("Cannot share ShareMediaContent via web sharing dialogs");
        }

        @Override // R4.h.c
        public void e(S4.j photo) {
            q.g(photo, "photo");
            h.f6388a.x(photo, this);
        }

        @Override // R4.h.c
        public void i(S4.n videoContent) {
            q.g(videoContent, "videoContent");
            throw new C1512z("Cannot share ShareVideoContent via web sharing dialogs");
        }
    }

    private h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(S4.n nVar, c cVar) {
        cVar.h(nVar.C());
        S4.j jVarB = nVar.B();
        if (jVarB != null) {
            cVar.e(jVarB);
        }
    }

    private final void k(S4.e eVar, c cVar) {
        if (eVar == null) {
            throw new C1512z("Must provide non-null content to share");
        }
        if (eVar instanceof S4.g) {
            cVar.b((S4.g) eVar);
            return;
        }
        if (eVar instanceof S4.k) {
            cVar.f((S4.k) eVar);
            return;
        }
        if (eVar instanceof S4.n) {
            cVar.i((S4.n) eVar);
            return;
        }
        if (eVar instanceof S4.i) {
            cVar.d((S4.i) eVar);
        } else if (eVar instanceof S4.d) {
            cVar.a((S4.d) eVar);
        } else if (eVar instanceof S4.l) {
            cVar.g((S4.l) eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(S4.d dVar) {
        if (Y.e0(dVar.A())) {
            throw new C1512z("Must specify a non-empty effectId");
        }
    }

    public static final void m(S4.e eVar) {
        f6388a.k(eVar, f6390c);
    }

    public static final void n(S4.e eVar) {
        f6388a.k(eVar, f6390c);
    }

    public static final void o(S4.e eVar) {
        f6388a.k(eVar, f6392e);
    }

    public static final void p(S4.e eVar) {
        f6388a.k(eVar, f6389b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(S4.g gVar, c cVar) {
        Uri uriD = gVar.d();
        if (uriD != null && !Y.g0(uriD)) {
            throw new C1512z("Content Url must be an http:// or https:// url");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(S4.i iVar, c cVar) {
        List listZ = iVar.z();
        if (listZ == null || listZ.isEmpty()) {
            throw new C1512z("Must specify at least one medium in ShareMediaContent.");
        }
        if (listZ.size() <= 6) {
            Iterator it = listZ.iterator();
            while (it.hasNext()) {
                cVar.c((S4.h) it.next());
            }
        } else {
            N n10 = N.f30998a;
            String str = String.format(Locale.ROOT, "Cannot add more than %d media.", Arrays.copyOf(new Object[]{6}, 1));
            q.f(str, "format(locale, format, *args)");
            throw new C1512z(str);
        }
    }

    public static final void s(S4.h medium, c validator) {
        q.g(medium, "medium");
        q.g(validator, "validator");
        if (medium instanceof S4.j) {
            validator.e((S4.j) medium);
        } else {
            if (medium instanceof S4.m) {
                validator.h((S4.m) medium);
                return;
            }
            N n10 = N.f30998a;
            String str = String.format(Locale.ROOT, "Invalid media type: %s", Arrays.copyOf(new Object[]{medium.getClass().getSimpleName()}, 1));
            q.f(str, "format(locale, format, *args)");
            throw new C1512z(str);
        }
    }

    private final void t(S4.j jVar) {
        if (jVar == null) {
            throw new C1512z("Cannot share a null SharePhoto");
        }
        Bitmap bitmapO = jVar.o();
        Uri uriW = jVar.w();
        if (bitmapO == null && uriW == null) {
            throw new C1512z("SharePhoto does not have a Bitmap or ImageUrl specified");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(S4.k kVar, c cVar) {
        List listZ = kVar.z();
        if (listZ == null || listZ.isEmpty()) {
            throw new C1512z("Must specify at least one Photo in SharePhotoContent.");
        }
        if (listZ.size() <= 6) {
            Iterator it = listZ.iterator();
            while (it.hasNext()) {
                cVar.e((S4.j) it.next());
            }
        } else {
            N n10 = N.f30998a;
            String str = String.format(Locale.ROOT, "Cannot add more than %d photos.", Arrays.copyOf(new Object[]{6}, 1));
            q.f(str, "format(locale, format, *args)");
            throw new C1512z(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(S4.j jVar, c cVar) {
        t(jVar);
        Bitmap bitmapO = jVar.o();
        Uri uriW = jVar.w();
        if (bitmapO == null && Y.g0(uriW)) {
            throw new C1512z("Cannot set the ImageUrl of a SharePhoto to the Uri of an image on the web when sharing SharePhotoContent");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w(S4.j jVar, c cVar) {
        v(jVar, cVar);
        if (jVar.o() == null && Y.g0(jVar.w())) {
            return;
        }
        Z.d(M.m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(S4.j jVar, c cVar) {
        t(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(S4.l lVar, c cVar) {
        if (lVar == null || (lVar.A() == null && lVar.C() == null)) {
            throw new C1512z("Must pass the Facebook app a background asset, a sticker asset, or both");
        }
        if (lVar.A() != null) {
            cVar.c(lVar.A());
        }
        if (lVar.C() != null) {
            cVar.e(lVar.C());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(S4.m mVar, c cVar) {
        if (mVar == null) {
            throw new C1512z("Cannot share a null ShareVideo");
        }
        Uri uriO = mVar.o();
        if (uriO == null) {
            throw new C1512z("ShareVideo does not have a LocalUrl specified");
        }
        if (!Y.Z(uriO) && !Y.c0(uriO)) {
            throw new C1512z("ShareVideo must reference a video that is on the device");
        }
    }
}
