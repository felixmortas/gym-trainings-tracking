package com.horcrux.svg;

import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class GlyphContext {
    private double mDX;
    private int mDXIndex;
    private final ArrayList<Integer> mDXIndices;
    private SVGLength[] mDXs;
    private final ArrayList<SVGLength[]> mDXsContext;
    private int mDXsIndex;
    private final ArrayList<Integer> mDXsIndices;
    private double mDY;
    private int mDYIndex;
    private final ArrayList<Integer> mDYIndices;
    private SVGLength[] mDYs;
    private final ArrayList<SVGLength[]> mDYsContext;
    private int mDYsIndex;
    private final ArrayList<Integer> mDYsIndices;
    final ArrayList<FontData> mFontContext;
    private double mFontSize;
    private final float mHeight;
    private int mRIndex;
    private final ArrayList<Integer> mRIndices;
    private double[] mRs;
    private final ArrayList<double[]> mRsContext;
    private int mRsIndex;
    private final ArrayList<Integer> mRsIndices;
    private final float mScale;
    private int mTop;
    private final float mWidth;
    private double mX;
    private int mXIndex;
    private final ArrayList<Integer> mXIndices;
    private SVGLength[] mXs;
    private final ArrayList<SVGLength[]> mXsContext;
    private int mXsIndex;
    private final ArrayList<Integer> mXsIndices;
    private double mY;
    private int mYIndex;
    private final ArrayList<Integer> mYIndices;
    private SVGLength[] mYs;
    private final ArrayList<SVGLength[]> mYsContext;
    private int mYsIndex;
    private final ArrayList<Integer> mYsIndices;
    private FontData topFont;

    GlyphContext(float f10, float f11, float f12) {
        ArrayList<FontData> arrayList = new ArrayList<>();
        this.mFontContext = arrayList;
        ArrayList<SVGLength[]> arrayList2 = new ArrayList<>();
        this.mXsContext = arrayList2;
        ArrayList<SVGLength[]> arrayList3 = new ArrayList<>();
        this.mYsContext = arrayList3;
        ArrayList<SVGLength[]> arrayList4 = new ArrayList<>();
        this.mDXsContext = arrayList4;
        ArrayList<SVGLength[]> arrayList5 = new ArrayList<>();
        this.mDYsContext = arrayList5;
        ArrayList<double[]> arrayList6 = new ArrayList<>();
        this.mRsContext = arrayList6;
        ArrayList<Integer> arrayList7 = new ArrayList<>();
        this.mXIndices = arrayList7;
        ArrayList<Integer> arrayList8 = new ArrayList<>();
        this.mYIndices = arrayList8;
        ArrayList<Integer> arrayList9 = new ArrayList<>();
        this.mDXIndices = arrayList9;
        ArrayList<Integer> arrayList10 = new ArrayList<>();
        this.mDYIndices = arrayList10;
        ArrayList<Integer> arrayList11 = new ArrayList<>();
        this.mRIndices = arrayList11;
        this.mXsIndices = new ArrayList<>();
        this.mYsIndices = new ArrayList<>();
        this.mDXsIndices = new ArrayList<>();
        this.mDYsIndices = new ArrayList<>();
        this.mRsIndices = new ArrayList<>();
        this.mFontSize = 12.0d;
        this.topFont = FontData.Defaults;
        SVGLength[] sVGLengthArr = new SVGLength[0];
        this.mXs = sVGLengthArr;
        this.mYs = new SVGLength[0];
        this.mDXs = new SVGLength[0];
        this.mDYs = new SVGLength[0];
        this.mRs = new double[]{0.0d};
        this.mXIndex = -1;
        this.mYIndex = -1;
        this.mDXIndex = -1;
        this.mDYIndex = -1;
        this.mRIndex = -1;
        this.mScale = f10;
        this.mWidth = f11;
        this.mHeight = f12;
        arrayList2.add(sVGLengthArr);
        arrayList3.add(this.mYs);
        arrayList4.add(this.mDXs);
        arrayList5.add(this.mDYs);
        arrayList6.add(this.mRs);
        arrayList7.add(Integer.valueOf(this.mXIndex));
        arrayList8.add(Integer.valueOf(this.mYIndex));
        arrayList9.add(Integer.valueOf(this.mDXIndex));
        arrayList10.add(Integer.valueOf(this.mDYIndex));
        arrayList11.add(Integer.valueOf(this.mRIndex));
        arrayList.add(this.topFont);
        pushIndices();
    }

    private double[] getDoubleArrayFromReadableArray(ArrayList<SVGLength> arrayList) {
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            dArr[i10] = arrayList.get(i10).value;
        }
        return dArr;
    }

    private SVGLength[] getStringArrayFromReadableArray(ArrayList<SVGLength> arrayList) {
        int size = arrayList.size();
        SVGLength[] sVGLengthArr = new SVGLength[size];
        for (int i10 = 0; i10 < size; i10++) {
            sVGLengthArr[i10] = arrayList.get(i10);
        }
        return sVGLengthArr;
    }

    private FontData getTopOrParentFont(GroupView groupView) {
        if (this.mTop > 0) {
            return this.topFont;
        }
        for (GroupView parentTextRoot = groupView.getParentTextRoot(); parentTextRoot != null; parentTextRoot = parentTextRoot.getParentTextRoot()) {
            FontData font = parentTextRoot.getGlyphContext().getFont();
            if (font != FontData.Defaults) {
                return font;
            }
        }
        return FontData.Defaults;
    }

    private static void incrementIndices(ArrayList<Integer> arrayList, int i10) {
        while (i10 >= 0) {
            arrayList.set(i10, Integer.valueOf(arrayList.get(i10).intValue() + 1));
            i10--;
        }
    }

    private void pushIndices() {
        this.mXsIndices.add(Integer.valueOf(this.mXsIndex));
        this.mYsIndices.add(Integer.valueOf(this.mYsIndex));
        this.mDXsIndices.add(Integer.valueOf(this.mDXsIndex));
        this.mDYsIndices.add(Integer.valueOf(this.mDYsIndex));
        this.mRsIndices.add(Integer.valueOf(this.mRsIndex));
    }

    private void pushNodeAndFont(GroupView groupView, ReadableMap readableMap) {
        FontData topOrParentFont = getTopOrParentFont(groupView);
        this.mTop++;
        if (readableMap == null) {
            this.mFontContext.add(topOrParentFont);
            return;
        }
        FontData fontData = new FontData(readableMap, topOrParentFont, this.mScale);
        this.mFontSize = fontData.fontSize;
        this.mFontContext.add(fontData);
        this.topFont = fontData;
    }

    private void reset() {
        this.mRsIndex = 0;
        this.mDYsIndex = 0;
        this.mDXsIndex = 0;
        this.mYsIndex = 0;
        this.mXsIndex = 0;
        this.mRIndex = -1;
        this.mDYIndex = -1;
        this.mDXIndex = -1;
        this.mYIndex = -1;
        this.mXIndex = -1;
        this.mDY = 0.0d;
        this.mDX = 0.0d;
        this.mY = 0.0d;
        this.mX = 0.0d;
    }

    FontData getFont() {
        return this.topFont;
    }

    double getFontSize() {
        return this.mFontSize;
    }

    float getHeight() {
        return this.mHeight;
    }

    float getWidth() {
        return this.mWidth;
    }

    double nextDeltaX() {
        incrementIndices(this.mDXIndices, this.mDXsIndex);
        int i10 = this.mDXIndex + 1;
        SVGLength[] sVGLengthArr = this.mDXs;
        if (i10 < sVGLengthArr.length) {
            this.mDXIndex = i10;
            this.mDX += PropHelper.fromRelative(sVGLengthArr[i10], this.mWidth, 0.0d, this.mScale, this.mFontSize);
        }
        return this.mDX;
    }

    double nextDeltaY() {
        incrementIndices(this.mDYIndices, this.mDYsIndex);
        int i10 = this.mDYIndex + 1;
        SVGLength[] sVGLengthArr = this.mDYs;
        if (i10 < sVGLengthArr.length) {
            this.mDYIndex = i10;
            this.mDY += PropHelper.fromRelative(sVGLengthArr[i10], this.mHeight, 0.0d, this.mScale, this.mFontSize);
        }
        return this.mDY;
    }

    double nextRotation() {
        incrementIndices(this.mRIndices, this.mRsIndex);
        int iMin = Math.min(this.mRIndex + 1, this.mRs.length - 1);
        this.mRIndex = iMin;
        return this.mRs[iMin];
    }

    double nextX(double d10) {
        incrementIndices(this.mXIndices, this.mXsIndex);
        int i10 = this.mXIndex + 1;
        SVGLength[] sVGLengthArr = this.mXs;
        if (i10 < sVGLengthArr.length) {
            this.mDX = 0.0d;
            this.mXIndex = i10;
            this.mX = PropHelper.fromRelative(sVGLengthArr[i10], this.mWidth, 0.0d, this.mScale, this.mFontSize);
        }
        double d11 = this.mX + d10;
        this.mX = d11;
        return d11;
    }

    double nextY() {
        incrementIndices(this.mYIndices, this.mYsIndex);
        int i10 = this.mYIndex + 1;
        SVGLength[] sVGLengthArr = this.mYs;
        if (i10 < sVGLengthArr.length) {
            this.mDY = 0.0d;
            this.mYIndex = i10;
            this.mY = PropHelper.fromRelative(sVGLengthArr[i10], this.mHeight, 0.0d, this.mScale, this.mFontSize);
        }
        return this.mY;
    }

    void popContext() {
        this.mFontContext.remove(this.mTop);
        this.mXsIndices.remove(this.mTop);
        this.mYsIndices.remove(this.mTop);
        this.mDXsIndices.remove(this.mTop);
        this.mDYsIndices.remove(this.mTop);
        this.mRsIndices.remove(this.mTop);
        int i10 = this.mTop - 1;
        this.mTop = i10;
        int i11 = this.mXsIndex;
        int i12 = this.mYsIndex;
        int i13 = this.mDXsIndex;
        int i14 = this.mDYsIndex;
        int i15 = this.mRsIndex;
        this.topFont = this.mFontContext.get(i10);
        this.mXsIndex = this.mXsIndices.get(this.mTop).intValue();
        this.mYsIndex = this.mYsIndices.get(this.mTop).intValue();
        this.mDXsIndex = this.mDXsIndices.get(this.mTop).intValue();
        this.mDYsIndex = this.mDYsIndices.get(this.mTop).intValue();
        this.mRsIndex = this.mRsIndices.get(this.mTop).intValue();
        if (i11 != this.mXsIndex) {
            this.mXsContext.remove(i11);
            this.mXs = this.mXsContext.get(this.mXsIndex);
            this.mXIndex = this.mXIndices.get(this.mXsIndex).intValue();
        }
        if (i12 != this.mYsIndex) {
            this.mYsContext.remove(i12);
            this.mYs = this.mYsContext.get(this.mYsIndex);
            this.mYIndex = this.mYIndices.get(this.mYsIndex).intValue();
        }
        if (i13 != this.mDXsIndex) {
            this.mDXsContext.remove(i13);
            this.mDXs = this.mDXsContext.get(this.mDXsIndex);
            this.mDXIndex = this.mDXIndices.get(this.mDXsIndex).intValue();
        }
        if (i14 != this.mDYsIndex) {
            this.mDYsContext.remove(i14);
            this.mDYs = this.mDYsContext.get(this.mDYsIndex);
            this.mDYIndex = this.mDYIndices.get(this.mDYsIndex).intValue();
        }
        if (i15 != this.mRsIndex) {
            this.mRsContext.remove(i15);
            this.mRs = this.mRsContext.get(this.mRsIndex);
            this.mRIndex = this.mRIndices.get(this.mRsIndex).intValue();
        }
    }

    void pushContext(GroupView groupView, ReadableMap readableMap) {
        pushNodeAndFont(groupView, readableMap);
        pushIndices();
    }

    void pushContext(boolean z10, TextView textView, ReadableMap readableMap, ArrayList<SVGLength> arrayList, ArrayList<SVGLength> arrayList2, ArrayList<SVGLength> arrayList3, ArrayList<SVGLength> arrayList4, ArrayList<SVGLength> arrayList5) {
        if (z10) {
            reset();
        }
        pushNodeAndFont(textView, readableMap);
        if (arrayList != null && arrayList.size() != 0) {
            this.mXsIndex++;
            this.mXIndex = -1;
            this.mXIndices.add(-1);
            SVGLength[] stringArrayFromReadableArray = getStringArrayFromReadableArray(arrayList);
            this.mXs = stringArrayFromReadableArray;
            this.mXsContext.add(stringArrayFromReadableArray);
        }
        if (arrayList2 != null && arrayList2.size() != 0) {
            this.mYsIndex++;
            this.mYIndex = -1;
            this.mYIndices.add(-1);
            SVGLength[] stringArrayFromReadableArray2 = getStringArrayFromReadableArray(arrayList2);
            this.mYs = stringArrayFromReadableArray2;
            this.mYsContext.add(stringArrayFromReadableArray2);
        }
        if (arrayList3 != null && arrayList3.size() != 0) {
            this.mDXsIndex++;
            this.mDXIndex = -1;
            this.mDXIndices.add(-1);
            SVGLength[] stringArrayFromReadableArray3 = getStringArrayFromReadableArray(arrayList3);
            this.mDXs = stringArrayFromReadableArray3;
            this.mDXsContext.add(stringArrayFromReadableArray3);
        }
        if (arrayList4 != null && arrayList4.size() != 0) {
            this.mDYsIndex++;
            this.mDYIndex = -1;
            this.mDYIndices.add(-1);
            SVGLength[] stringArrayFromReadableArray4 = getStringArrayFromReadableArray(arrayList4);
            this.mDYs = stringArrayFromReadableArray4;
            this.mDYsContext.add(stringArrayFromReadableArray4);
        }
        if (arrayList5 != null && arrayList5.size() != 0) {
            this.mRsIndex++;
            this.mRIndex = -1;
            this.mRIndices.add(-1);
            double[] doubleArrayFromReadableArray = getDoubleArrayFromReadableArray(arrayList5);
            this.mRs = doubleArrayFromReadableArray;
            this.mRsContext.add(doubleArrayFromReadableArray);
        }
        pushIndices();
    }
}
