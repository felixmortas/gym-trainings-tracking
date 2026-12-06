package R4;

import android.os.Bundle;
import io.sentry.rrweb.RRWebMetaEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.q;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f6417a = new o();

    private o() {
    }

    public static final Bundle a(S4.c gameRequestContent) {
        String lowerCase;
        String string;
        String string2;
        q.g(gameRequestContent, "gameRequestContent");
        Bundle bundle = new Bundle();
        Y.t0(bundle, "message", gameRequestContent.w());
        Y.r0(bundle, "to", gameRequestContent.y());
        Y.t0(bundle, "title", gameRequestContent.A());
        Y.t0(bundle, "data", gameRequestContent.o());
        S4.c.a aVarD = gameRequestContent.d();
        String lowerCase2 = null;
        if (aVarD == null || (string2 = aVarD.toString()) == null) {
            lowerCase = null;
        } else {
            Locale ENGLISH = Locale.ENGLISH;
            q.f(ENGLISH, "ENGLISH");
            lowerCase = string2.toLowerCase(ENGLISH);
            q.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        }
        Y.t0(bundle, "action_type", lowerCase);
        Y.t0(bundle, "object_id", gameRequestContent.x());
        S4.c.e eVarV = gameRequestContent.v();
        if (eVarV != null && (string = eVarV.toString()) != null) {
            Locale ENGLISH2 = Locale.ENGLISH;
            q.f(ENGLISH2, "ENGLISH");
            lowerCase2 = string.toLowerCase(ENGLISH2);
            q.f(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
        }
        Y.t0(bundle, "filters", lowerCase2);
        Y.r0(bundle, "suggestions", gameRequestContent.z());
        return bundle;
    }

    public static final Bundle b(S4.g shareLinkContent) {
        q.g(shareLinkContent, "shareLinkContent");
        Bundle bundleD = d(shareLinkContent);
        Y.u0(bundleD, RRWebMetaEvent.JsonKeys.HREF, shareLinkContent.d());
        Y.t0(bundleD, "quote", shareLinkContent.z());
        return bundleD;
    }

    public static final Bundle c(S4.k sharePhotoContent) {
        q.g(sharePhotoContent, "sharePhotoContent");
        Bundle bundleD = d(sharePhotoContent);
        List listZ = sharePhotoContent.z();
        if (listZ == null) {
            listZ = AbstractC2399p.k();
        }
        ArrayList arrayList = new ArrayList(AbstractC2399p.u(listZ, 10));
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((S4.j) it.next()).w()));
        }
        bundleD.putStringArray("media", (String[]) arrayList.toArray(new String[0]));
        return bundleD;
    }

    public static final Bundle d(S4.e shareContent) {
        q.g(shareContent, "shareContent");
        Bundle bundle = new Bundle();
        S4.f fVarX = shareContent.x();
        Y.t0(bundle, "hashtag", fVarX != null ? fVarX.d() : null);
        return bundle;
    }

    public static final Bundle e(j shareFeedContent) {
        q.g(shareFeedContent, "shareFeedContent");
        Bundle bundle = new Bundle();
        Y.t0(bundle, "to", shareFeedContent.F());
        Y.t0(bundle, "link", shareFeedContent.z());
        Y.t0(bundle, "picture", shareFeedContent.E());
        Y.t0(bundle, "source", shareFeedContent.D());
        Y.t0(bundle, "name", shareFeedContent.C());
        Y.t0(bundle, "caption", shareFeedContent.A());
        Y.t0(bundle, "description", shareFeedContent.B());
        return bundle;
    }

    public static final Bundle f(S4.g shareLinkContent) {
        q.g(shareLinkContent, "shareLinkContent");
        Bundle bundle = new Bundle();
        Y.t0(bundle, "link", Y.Q(shareLinkContent.d()));
        Y.t0(bundle, "quote", shareLinkContent.z());
        S4.f fVarX = shareLinkContent.x();
        Y.t0(bundle, "hashtag", fVarX != null ? fVarX.d() : null);
        return bundle;
    }
}
