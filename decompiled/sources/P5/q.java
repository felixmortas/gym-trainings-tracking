package P5;

import S5.AbstractC0905q;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import androidx.fragment.app.I;

/* JADX INFO: loaded from: classes2.dex */
public class q extends DialogInterfaceOnCancelListenerC1186o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f5774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnCancelListener f5775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Dialog f5776c;

    public static q x(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        q qVar = new q();
        Dialog dialog2 = (Dialog) AbstractC0905q.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        qVar.f5774a = dialog2;
        if (onCancelListener != null) {
            qVar.f5775b = onCancelListener;
        }
        return qVar;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f5775b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f5774a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f5776c == null) {
            this.f5776c = new AlertDialog.Builder((Context) AbstractC0905q.l(getContext())).create();
        }
        return this.f5776c;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public void show(I i10, String str) {
        super.show(i10, str);
    }
}
