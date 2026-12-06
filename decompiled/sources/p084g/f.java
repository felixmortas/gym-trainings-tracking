package p084g;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p070f.h;
import p293vb.o;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public class f extends p084g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28237a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ResolveInfo a(Context context) {
            q.g(context, "context");
            return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
        }

        public final String b(InterfaceC0544f input) {
            q.g(input, "input");
            if (input instanceof d) {
                return "image/*";
            }
            if (input instanceof e) {
                return "video/*";
            }
            if (input instanceof c) {
                return null;
            }
            throw new o();
        }

        public final boolean c(Context context) {
            q.g(context, "context");
            return a(context) != null;
        }

        public final boolean d() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                return true;
            }
            return i10 >= 30 && SdkExtensions.getExtensionVersion(30) >= 2;
        }

        private a() {
        }
    }

    public static abstract class b {

        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final a f28238a = new a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int f28239b = 1;

            private a() {
                super(null);
            }

            @Override // g.f.b
            public int a() {
                return f28239b;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract int a();

        private b() {
        }
    }

    public static final class c implements InterfaceC0544f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f28240a = new c();

        private c() {
        }
    }

    public static final class d implements InterfaceC0544f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f28241a = new d();

        private d() {
        }
    }

    public static final class e implements InterfaceC0544f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f28242a = new e();

        private e() {
        }
    }

    /* JADX INFO: renamed from: g.f$f, reason: collision with other inner class name */
    public interface InterfaceC0544f {
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, h input) {
        q.g(context, "context");
        q.g(input, "input");
        a aVar = f28237a;
        if (aVar.d()) {
            Intent intent = new Intent("android.provider.action.PICK_IMAGES");
            intent.setType(aVar.b(input.d()));
            intent.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", input.b().a());
            if (input.e()) {
                intent.putExtra("android.provider.extra.PICK_IMAGES_ACCENT_COLOR", input.a());
            }
            return intent;
        }
        if (!aVar.c(context)) {
            Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent2.setType(aVar.b(input.d()));
            if (intent2.getType() == null) {
                intent2.setType("*/*");
                intent2.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            }
            return intent2;
        }
        ResolveInfo resolveInfoA = aVar.a(context);
        if (resolveInfoA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        ActivityInfo activityInfo = resolveInfoA.activityInfo;
        Intent intent3 = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
        intent3.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
        intent3.setType(aVar.b(input.d()));
        intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", input.b().a());
        if (input.e()) {
            intent3.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_ACCENT_COLOR", input.a());
        }
        return intent3;
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final p084g.a.C0543a b(Context context, h input) {
        q.g(context, "context");
        q.g(input, "input");
        return null;
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Uri c(int i10, Intent intent) {
        if (i10 != -1) {
            intent = null;
        }
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        return data == null ? (Uri) AbstractC2399p.e0(p084g.b.f28234a.a(intent)) : data;
    }
}
