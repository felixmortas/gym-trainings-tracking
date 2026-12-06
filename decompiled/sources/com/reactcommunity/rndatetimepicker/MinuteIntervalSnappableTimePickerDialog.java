package com.reactcommunity.rndatetimepicker;

import android.annotation.SuppressLint;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.TimePicker;
import io.sentry.ProfileChunk;
import io.sentry.metrics.MetricsUnit;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class MinuteIntervalSnappableTimePickerDialog extends TimePickerDialog {
    private Handler handler;
    private Context mContext;
    private RNTimePickerDisplay mDisplay;
    private TimePicker mTimePicker;
    private int mTimePickerInterval;
    private final TimePickerDialog.OnTimeSetListener mTimeSetListener;
    private Runnable runnable;

    public MinuteIntervalSnappableTimePickerDialog(Context context, TimePickerDialog.OnTimeSetListener onTimeSetListener, int i10, int i11, int i12, boolean z10, RNTimePickerDisplay rNTimePickerDisplay) {
        super(context, onTimeSetListener, i10, i11, z10);
        this.handler = new Handler();
        this.mTimePickerInterval = i12;
        this.mTimeSetListener = onTimeSetListener;
        this.mDisplay = rNTimePickerDisplay;
        this.mContext = context;
    }

    private void assertNotSpinner(String str) {
        if (isSpinner()) {
            throw new RuntimeException(str);
        }
    }

    private void correctEnteredMinutes(final TimePicker timePicker, final int i10, final int i11) {
        assertNotSpinner("spinner never needs to be corrected because wrong values are not offered to user (both in scrolling and textInput mode)!");
        Runnable runnable = new Runnable() { // from class: com.reactcommunity.rndatetimepicker.MinuteIntervalSnappableTimePickerDialog.1
            private void fixTime() {
                timePicker.setHour(i10);
                timePicker.setMinute(i11);
            }

            private void moveCursorToEnd() {
                View viewFindFocus = timePicker.findFocus();
                if (!(viewFindFocus instanceof EditText)) {
                    Log.e("RN-datetimepicker", "could not set selection on time picker, this is a known issue on some Huawei devices");
                } else {
                    EditText editText = (EditText) viewFindFocus;
                    editText.setSelection(editText.getText().length());
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!MinuteIntervalSnappableTimePickerDialog.this.pickerIsInTextInputMode()) {
                    fixTime();
                } else if (i11 > 5) {
                    fixTime();
                    moveCursorToEnd();
                }
            }
        };
        this.runnable = runnable;
        this.handler.postDelayed(runnable, 500L);
    }

    private int getRealMinutes(int i10) {
        return isSpinner() ? i10 * this.mTimePickerInterval : i10;
    }

    private boolean isSpinner() {
        return this.mDisplay == RNTimePickerDisplay.SPINNER;
    }

    public static boolean isValidMinuteInterval(int i10) {
        return i10 >= 1 && i10 <= 30 && 60 % i10 == 0;
    }

    private boolean minutesNeedCorrection(int i10) {
        assertNotSpinner("minutesNeedCorrection is not intended to be used with spinner, spinner won't allow picking invalid values");
        return timePickerHasCustomMinuteInterval() && i10 != snapRealMinutesToInterval(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean pickerIsInTextInputMode() {
        View viewFindViewById = findViewById(this.mContext.getResources().getIdentifier("input_mode", "id", ProfileChunk.PLATFORM_ANDROID));
        return viewFindViewById != null && viewFindViewById.hasFocus();
    }

    @SuppressLint({"DefaultLocale"})
    private void setSpinnerDisplayedValues() {
        NumberPicker numberPicker = (NumberPicker) findViewById(this.mContext.getResources().getIdentifier(MetricsUnit.Duration.MINUTE, "id", ProfileChunk.PLATFORM_ANDROID));
        numberPicker.setMinValue(0);
        numberPicker.setMaxValue((60 / this.mTimePickerInterval) - 1);
        ArrayList arrayList = new ArrayList(60 / this.mTimePickerInterval);
        int i10 = 0;
        while (i10 < 60) {
            arrayList.add(String.format("%02d", Integer.valueOf(i10)));
            i10 += this.mTimePickerInterval;
        }
        numberPicker.setDisplayedValues((String[]) arrayList.toArray(new String[0]));
    }

    private void setupPickerDialog() {
        TimePicker timePicker = this.mTimePicker;
        if (timePicker == null) {
            Log.e("RN-datetimepicker", "time picker was null");
            return;
        }
        int iIntValue = timePicker.getCurrentMinute().intValue();
        if (!isSpinner()) {
            this.mTimePicker.setCurrentMinute(Integer.valueOf(snapRealMinutesToInterval(iIntValue)));
        } else {
            setSpinnerDisplayedValues();
            this.mTimePicker.setCurrentMinute(Integer.valueOf(snapRealMinutesToInterval(iIntValue) / this.mTimePickerInterval));
        }
    }

    private int snapRealMinutesToInterval(int i10) {
        int iRound = Math.round(i10 / this.mTimePickerInterval);
        int i11 = this.mTimePickerInterval;
        int i12 = iRound * i11;
        return i12 == 60 ? i12 - i11 : i12;
    }

    private boolean timePickerHasCustomMinuteInterval() {
        return this.mTimePickerInterval != 1;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTimePicker = (TimePicker) findViewById(this.mContext.getResources().getIdentifier("timePicker", "id", ProfileChunk.PLATFORM_ANDROID));
        if (timePickerHasCustomMinuteInterval()) {
            setupPickerDialog();
        }
    }

    @Override // android.app.TimePickerDialog, android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        boolean z10 = timePickerHasCustomMinuteInterval() || isSpinner();
        TimePicker timePicker = this.mTimePicker;
        if (timePicker == null || i10 != -1 || !z10) {
            super.onClick(dialogInterface, i10);
            return;
        }
        timePicker.clearFocus();
        int iIntValue = this.mTimePicker.getCurrentHour().intValue();
        int realMinutes = getRealMinutes();
        if (timePickerHasCustomMinuteInterval()) {
            realMinutes = snapRealMinutesToInterval(realMinutes);
        }
        TimePickerDialog.OnTimeSetListener onTimeSetListener = this.mTimeSetListener;
        if (onTimeSetListener != null) {
            onTimeSetListener.onTimeSet(this.mTimePicker, iIntValue, realMinutes);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.handler.removeCallbacks(this.runnable);
        super.onDetachedFromWindow();
    }

    @Override // android.app.TimePickerDialog, android.widget.TimePicker.OnTimeChangedListener
    public void onTimeChanged(TimePicker timePicker, int i10, int i11) {
        int realMinutes = getRealMinutes(i11);
        this.handler.removeCallbacks(this.runnable);
        if (isSpinner() || !minutesNeedCorrection(realMinutes)) {
            super.onTimeChanged(timePicker, i10, i11);
        } else {
            correctEnteredMinutes(timePicker, i10, snapRealMinutesToInterval(realMinutes));
        }
    }

    @Override // android.app.TimePickerDialog
    public void updateTime(int i10, int i11) {
        if (!timePickerHasCustomMinuteInterval()) {
            super.updateTime(i10, i11);
        } else if (isSpinner()) {
            super.updateTime(i10, snapRealMinutesToInterval(getRealMinutes()) / this.mTimePickerInterval);
        } else {
            super.updateTime(i10, snapRealMinutesToInterval(i11));
        }
    }

    private int getRealMinutes() {
        return getRealMinutes(this.mTimePicker.getCurrentMinute().intValue());
    }

    public MinuteIntervalSnappableTimePickerDialog(Context context, int i10, TimePickerDialog.OnTimeSetListener onTimeSetListener, int i11, int i12, int i13, boolean z10, RNTimePickerDisplay rNTimePickerDisplay) {
        super(context, i10, onTimeSetListener, i11, i12, z10);
        this.handler = new Handler();
        this.mTimePickerInterval = i13;
        this.mTimeSetListener = onTimeSetListener;
        this.mDisplay = rNTimePickerDisplay;
        this.mContext = context;
    }
}
