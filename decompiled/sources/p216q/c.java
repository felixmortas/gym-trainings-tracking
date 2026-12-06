package p216q;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.app.g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f34591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f34592b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Intent f34593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList f34594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bundle f34595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList f34596d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f34597e;

        public a(e eVar) {
            Intent intent = new Intent("android.intent.action.VIEW");
            this.f34593a = intent;
            this.f34594b = null;
            this.f34595c = null;
            this.f34596d = null;
            this.f34597e = true;
            if (eVar != null) {
                intent.setPackage(eVar.b().getPackageName());
            }
            Bundle bundle = new Bundle();
            g.a(bundle, "android.support.customtabs.extra.SESSION", eVar != null ? eVar.a() : null);
            intent.putExtras(bundle);
        }

        public c a() {
            ArrayList<? extends Parcelable> arrayList = this.f34594b;
            if (arrayList != null) {
                this.f34593a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f34596d;
            if (arrayList2 != null) {
                this.f34593a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f34593a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f34597e);
            return new c(this.f34593a, this.f34595c);
        }
    }

    c(Intent intent, Bundle bundle) {
        this.f34591a = intent;
        this.f34592b = bundle;
    }

    public void a(Context context, Uri uri) {
        this.f34591a.setData(uri);
        androidx.core.content.c.n(context, this.f34591a, this.f34592b);
    }
}
