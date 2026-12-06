package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC1070c;

/* JADX INFO: loaded from: classes.dex */
class h implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f11155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterfaceC1070c f11156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f11157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m.a f11158d;

    public h(g gVar) {
        this.f11155a = gVar;
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void a(g gVar, boolean z10) {
        if (z10 || gVar == this.f11155a) {
            c();
        }
        m.a aVar = this.f11158d;
        if (aVar != null) {
            aVar.a(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean b(g gVar) {
        m.a aVar = this.f11158d;
        if (aVar != null) {
            return aVar.b(gVar);
        }
        return false;
    }

    public void c() {
        DialogInterfaceC1070c dialogInterfaceC1070c = this.f11156b;
        if (dialogInterfaceC1070c != null) {
            dialogInterfaceC1070c.dismiss();
        }
    }

    public void d(IBinder iBinder) {
        g gVar = this.f11155a;
        DialogInterfaceC1070c.a aVar = new DialogInterfaceC1070c.a(gVar.u());
        e eVar = new e(aVar.getContext(), p098h.g.f28997j);
        this.f11157c = eVar;
        eVar.c(this);
        this.f11155a.b(this.f11157c);
        aVar.a(this.f11157c.i(), this);
        View viewY = gVar.y();
        if (viewY != null) {
            aVar.b(viewY);
        } else {
            aVar.c(gVar.w()).setTitle(gVar.x());
        }
        aVar.h(this);
        DialogInterfaceC1070c dialogInterfaceC1070cCreate = aVar.create();
        this.f11156b = dialogInterfaceC1070cCreate;
        dialogInterfaceC1070cCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f11156b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f11156b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f11155a.L((i) this.f11157c.i().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f11157c.a(this.f11155a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f11156b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f11156b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f11155a.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f11155a.performShortcut(i10, keyEvent, 0);
    }
}
