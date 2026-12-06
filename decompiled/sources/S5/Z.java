package S5;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class Z extends p007a6.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Z f7091c = new Z();

    private Z() {
        super("com.google.android.gms.common.ui.SignInButtonCreatorImpl");
    }

    public static View c(Context context, int i10, int i11) throws a6.c.a {
        Z z10 = f7091c;
        try {
            return (View) p007a6.b.c(((M) z10.b(context)).o0(p007a6.b.i0(context), new X(1, i10, i11, null)));
        } catch (Exception e10) {
            throw new a6.c.a("Could not get button with size " + i10 + " and color " + i11, e10);
        }
    }

    @Override // p007a6.c
    public final /* synthetic */ Object a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ISignInButtonCreator");
        return iInterfaceQueryLocalInterface instanceof M ? (M) iInterfaceQueryLocalInterface : new M(iBinder);
    }
}
