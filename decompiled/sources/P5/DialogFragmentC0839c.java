package P5;

import S5.AbstractC0905q;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;

/* JADX INFO: renamed from: P5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class DialogFragmentC0839c extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Dialog f5747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DialogInterface.OnCancelListener f5748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Dialog f5749c;

    public static DialogFragmentC0839c a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC0839c dialogFragmentC0839c = new DialogFragmentC0839c();
        Dialog dialog2 = (Dialog) AbstractC0905q.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC0839c.f5747a = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC0839c.f5748b = onCancelListener;
        }
        return dialogFragmentC0839c;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f5748b;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f5747a;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f5749c == null) {
            this.f5749c = new AlertDialog.Builder((Context) AbstractC0905q.l(getActivity())).create();
        }
        return this.f5749c;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
