package com.reactcommunity.rndatetimepicker;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.widget.DatePicker;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ValidFragment"})
public class RNDatePickerDialogFragment extends DialogInterfaceOnCancelListenerC1186o {
    private DatePickerDialog instance;
    private DatePickerDialog.OnDateSetListener mOnDateSetListener;
    private DialogInterface.OnDismissListener mOnDismissListener;
    private DialogInterface.OnClickListener mOnNeutralButtonActionListener;

    private DatePickerDialog createDialog(Bundle bundle) {
        final Bundle bundle2;
        AbstractActivityC1191u activity = getActivity();
        DatePickerDialog dialog = getDialog(bundle, activity, this.mOnDateSetListener);
        if (bundle != null) {
            Common.setButtonTitles(bundle, dialog, this.mOnNeutralButtonActionListener);
            if (activity != null) {
                dialog.setOnShowListener(Common.setButtonTextColor(activity, dialog, bundle, Common.getDisplayDate(bundle) == RNDatePickerDisplay.SPINNER));
            }
        }
        final DatePicker datePicker = dialog.getDatePicker();
        final long jMinDateWithTimeZone = Common.minDateWithTimeZone(bundle);
        final long jMaxDateWithTimeZone = Common.maxDateWithTimeZone(bundle);
        if (bundle.containsKey(RNConstants.ARG_MINDATE)) {
            datePicker.setMinDate(jMinDateWithTimeZone);
        } else {
            datePicker.setMinDate(RNConstants.DEFAULT_MIN_DATE);
        }
        if (bundle.containsKey(RNConstants.ARG_MAXDATE)) {
            datePicker.setMaxDate(jMaxDateWithTimeZone);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (bundle.containsKey(RNConstants.FIRST_DAY_OF_WEEK)) {
            datePicker.setFirstDayOfWeek(bundle.getInt(RNConstants.FIRST_DAY_OF_WEEK));
        }
        if (i10 < 26 || !(bundle.containsKey(RNConstants.ARG_MAXDATE) || bundle.containsKey(RNConstants.ARG_MINDATE))) {
            bundle2 = bundle;
        } else {
            bundle2 = bundle;
            datePicker.setOnDateChangedListener(new DatePicker.OnDateChangedListener() { // from class: com.reactcommunity.rndatetimepicker.f
                @Override // android.widget.DatePicker.OnDateChangedListener
                public final void onDateChanged(DatePicker datePicker2, int i11, int i12, int i13) {
                    RNDatePickerDialogFragment.x(bundle2, jMinDateWithTimeZone, jMaxDateWithTimeZone, datePicker, datePicker2, i11, i12, i13);
                }
            });
        }
        if (bundle2.containsKey("testID")) {
            datePicker.setTag(bundle2.getString("testID"));
        }
        return dialog;
    }

    static DatePickerDialog getDialog(Bundle bundle, Context context, DatePickerDialog.OnDateSetListener onDateSetListener) {
        RNDate rNDate = new RNDate(bundle);
        int iYear = rNDate.year();
        int iMonth = rNDate.month();
        int iDay = rNDate.day();
        RNDatePickerDisplay displayDate = Common.getDisplayDate(bundle);
        if (bundle != null && bundle.getString("display", null) != null) {
            displayDate = RNDatePickerDisplay.valueOf(bundle.getString("display").toUpperCase(Locale.US));
        }
        RNDatePickerDisplay rNDatePickerDisplay = displayDate;
        return rNDatePickerDisplay == RNDatePickerDisplay.SPINNER ? new RNDismissableDatePickerDialog(context, R.style.SpinnerDatePickerDialog, onDateSetListener, iYear, iMonth, iDay, rNDatePickerDisplay) : new RNDismissableDatePickerDialog(context, onDateSetListener, iYear, iMonth, iDay, rNDatePickerDisplay);
    }

    public static /* synthetic */ void x(Bundle bundle, long j10, long j11, DatePicker datePicker, DatePicker datePicker2, int i10, int i11, int i12) {
        Calendar calendar = Calendar.getInstance(Common.getTimeZone(bundle));
        calendar.set(i10, i11, i12, 0, 0, 0);
        calendar.setTimeInMillis(Math.min(Math.max(calendar.getTimeInMillis(), j10), j11));
        if (datePicker.getYear() == calendar.get(1) && datePicker.getMonth() == calendar.get(2) && datePicker.getDayOfMonth() == calendar.get(5)) {
            return;
        }
        datePicker.updateDate(calendar.get(1), calendar.get(2), calendar.get(5));
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o
    public Dialog onCreateDialog(Bundle bundle) {
        DatePickerDialog datePickerDialogCreateDialog = createDialog(getArguments());
        this.instance = datePickerDialogCreateDialog;
        return datePickerDialogCreateDialog;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1186o, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    void setOnDateSetListener(DatePickerDialog.OnDateSetListener onDateSetListener) {
        this.mOnDateSetListener = onDateSetListener;
    }

    void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    void setOnNeutralButtonActionListener(DialogInterface.OnClickListener onClickListener) {
        this.mOnNeutralButtonActionListener = onClickListener;
    }

    public void update(Bundle bundle) {
        RNDate rNDate = new RNDate(bundle);
        this.instance.updateDate(rNDate.year(), rNDate.month(), rNDate.day());
    }
}
