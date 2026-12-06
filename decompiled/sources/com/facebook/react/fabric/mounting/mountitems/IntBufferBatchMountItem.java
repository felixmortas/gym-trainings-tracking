package com.facebook.react.fabric.mounting.mountitems;

import W4.a;
import com.facebook.proguard.annotations.DoNotStrip;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.StateWrapper;

/* JADX INFO: loaded from: classes.dex */
@DoNotStrip
final class IntBufferBatchMountItem implements BatchMountItem {
    static final int INSTRUCTION_CREATE = 2;
    static final int INSTRUCTION_DELETE = 4;
    static final int INSTRUCTION_FLAG_MULTIPLE = 1;
    static final int INSTRUCTION_INSERT = 8;
    static final int INSTRUCTION_REMOVE = 16;
    static final int INSTRUCTION_UPDATE_EVENT_EMITTER = 256;
    static final int INSTRUCTION_UPDATE_LAYOUT = 128;
    static final int INSTRUCTION_UPDATE_OVERFLOW_INSET = 1024;
    static final int INSTRUCTION_UPDATE_PADDING = 512;
    static final int INSTRUCTION_UPDATE_PROPS = 32;
    static final int INSTRUCTION_UPDATE_STATE = 64;
    static final String TAG = "IntBufferBatchMountItem";
    private final int mCommitNumber;
    private final int[] mIntBuffer;
    private final int mIntBufferLen;
    private final Object[] mObjBuffer;
    private final int mObjBufferLen;
    private final int mSurfaceId;

    IntBufferBatchMountItem(int i10, int[] iArr, Object[] objArr, int i11) {
        this.mSurfaceId = i10;
        this.mCommitNumber = i11;
        this.mIntBuffer = iArr;
        this.mObjBuffer = objArr;
        this.mIntBufferLen = iArr.length;
        this.mObjBufferLen = objArr.length;
    }

    private void beginMarkers(String str) {
        a.c(0L, "IntBufferBatchMountItem::" + str);
        int i10 = this.mCommitNumber;
        if (i10 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, i10);
        }
    }

    private void endMarkers() {
        int i10 = this.mCommitNumber;
        if (i10 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, i10);
        }
        a.i(0L);
    }

    private static String nameForInstructionString(int i10) {
        if (i10 == 2) {
            return "CREATE";
        }
        if (i10 == 4) {
            return "DELETE";
        }
        if (i10 == 8) {
            return "INSERT";
        }
        if (i10 == 16) {
            return "REMOVE";
        }
        if (i10 == 32) {
            return "UPDATE_PROPS";
        }
        if (i10 == INSTRUCTION_UPDATE_STATE) {
            return "UPDATE_STATE";
        }
        if (i10 == 128) {
            return "UPDATE_LAYOUT";
        }
        if (i10 == INSTRUCTION_UPDATE_PADDING) {
            return "UPDATE_PADDING";
        }
        if (i10 == INSTRUCTION_UPDATE_OVERFLOW_INSET) {
            return "UPDATE_OVERFLOW_INSET";
        }
        return i10 == 256 ? "UPDATE_EVENT_EMITTER" : "UNKNOWN";
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(this.mSurfaceId);
        if (surfaceManager == null) {
            p298w3.a.o(TAG, "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.mSurfaceId));
            return;
        }
        if (surfaceManager.isStopped()) {
            p298w3.a.o(TAG, "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.mSurfaceId));
            return;
        }
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            p298w3.a.c(TAG, "Executing IntBufferBatchMountItem on surface [%d]", Integer.valueOf(this.mSurfaceId));
        }
        beginMarkers("mountViews");
        int i16 = 0;
        int i17 = 0;
        while (i16 < this.mIntBufferLen) {
            int[] iArr = this.mIntBuffer;
            int i18 = i16 + 1;
            int i19 = iArr[i16];
            int i20 = i19 & (-2);
            if ((i19 & 1) != 0) {
                int i21 = iArr[i18];
                i18 = i16 + 2;
                i10 = i21;
            } else {
                i10 = 1;
            }
            int i22 = 2;
            a.d(0L, "IntBufferBatchMountItem::mountInstructions::" + nameForInstructionString(i20), new String[]{"numInstructions", String.valueOf(i10)}, 2);
            int i23 = i17;
            i16 = i18;
            int i24 = 0;
            while (i24 < i10) {
                if (i20 == i22) {
                    String fabricComponentName = FabricNameComponentMapping.getFabricComponentName((String) this.mObjBuffer[i23]);
                    int[] iArr2 = this.mIntBuffer;
                    int i25 = i16;
                    int i26 = iArr2[i25];
                    Object[] objArr = this.mObjBuffer;
                    ReadableMap readableMap = (ReadableMap) objArr[i23 + 1];
                    int i27 = i23 + 3;
                    StateWrapper stateWrapper = (StateWrapper) objArr[i23 + 2];
                    i23 += 4;
                    EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) objArr[i27];
                    int i28 = i25 + 2;
                    surfaceManager.createView(fabricComponentName, i26, readableMap, stateWrapper, eventEmitterWrapper, iArr2[i16 + 1] == 1);
                    i11 = i22;
                    i12 = i24;
                    i16 = i28;
                } else {
                    int i29 = i16;
                    if (i20 == 4) {
                        i16 = i29 + 1;
                        surfaceManager.deleteView(this.mIntBuffer[i29]);
                    } else {
                        if (i20 == 8) {
                            int[] iArr3 = this.mIntBuffer;
                            i15 = i29 + 3;
                            surfaceManager.addViewAt(iArr3[i29 + 1], iArr3[i29], iArr3[i29 + 2]);
                        } else if (i20 == 16) {
                            int[] iArr4 = this.mIntBuffer;
                            i15 = i29 + 3;
                            surfaceManager.removeViewAt(iArr4[i29], iArr4[i29 + 1], iArr4[i29 + 2]);
                        } else {
                            if (i20 == 32) {
                                i16 = i29 + 1;
                                i14 = i23 + 1;
                                surfaceManager.updateProps(this.mIntBuffer[i29], (ReadableMap) this.mObjBuffer[i23]);
                            } else if (i20 == INSTRUCTION_UPDATE_STATE) {
                                i16 = i29 + 1;
                                i14 = i23 + 1;
                                surfaceManager.updateState(this.mIntBuffer[i29], (StateWrapper) this.mObjBuffer[i23]);
                            } else if (i20 == 128) {
                                int[] iArr5 = this.mIntBuffer;
                                int i30 = iArr5[i29];
                                int i31 = iArr5[i29 + 1];
                                int i32 = iArr5[i29 + 2];
                                int i33 = iArr5[i29 + 3];
                                int i34 = iArr5[i29 + 4];
                                int i35 = iArr5[i29 + 5];
                                int i36 = iArr5[i29 + 6];
                                int i37 = iArr5[i29 + 7];
                                i12 = i24;
                                i11 = i22;
                                surfaceManager.updateLayout(i30, i31, i32, i33, i34, i35, i36, i37);
                                i16 = i29 + 8;
                            } else {
                                i11 = i22;
                                i12 = i24;
                                if (i20 == INSTRUCTION_UPDATE_PADDING) {
                                    int[] iArr6 = this.mIntBuffer;
                                    int i38 = iArr6[i29];
                                    int i39 = iArr6[i29 + 1];
                                    int i40 = iArr6[i29 + 2];
                                    int i41 = i29 + 4;
                                    int i42 = iArr6[i29 + 3];
                                    i13 = i29 + 5;
                                    surfaceManager.updatePadding(i38, i39, i40, i42, iArr6[i41]);
                                } else if (i20 == INSTRUCTION_UPDATE_OVERFLOW_INSET) {
                                    int[] iArr7 = this.mIntBuffer;
                                    int i43 = iArr7[i29];
                                    int i44 = iArr7[i29 + 1];
                                    int i45 = iArr7[i29 + 2];
                                    int i46 = i29 + 4;
                                    int i47 = iArr7[i29 + 3];
                                    i13 = i29 + 5;
                                    surfaceManager.updateOverflowInset(i43, i44, i45, i47, iArr7[i46]);
                                } else {
                                    if (i20 != 256) {
                                        throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i20 + " at index: " + i29);
                                    }
                                    surfaceManager.updateEventEmitter(this.mIntBuffer[i29], (EventEmitterWrapper) this.mObjBuffer[i23]);
                                    i16 = i29 + 1;
                                    i23++;
                                }
                                i16 = i13;
                            }
                            i23 = i14;
                        }
                        i16 = i15;
                    }
                    i11 = i22;
                    i12 = i24;
                }
                i24 = i12 + 1;
                i22 = i11;
            }
            a.i(0L);
            i17 = i23;
        }
        endMarkers();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.mSurfaceId;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.BatchMountItem
    public boolean isBatchEmpty() {
        return this.mIntBufferLen == 0;
    }

    public String toString() {
        int i10;
        int i11;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(String.format("IntBufferBatchMountItem [surface:%d]:\n", Integer.valueOf(this.mSurfaceId)));
            int i12 = 0;
            int i13 = 0;
            while (i12 < this.mIntBufferLen) {
                int[] iArr = this.mIntBuffer;
                int i14 = i12 + 1;
                int i15 = iArr[i12];
                int i16 = i15 & (-2);
                int i17 = 1;
                if ((i15 & 1) != 0) {
                    i17 = iArr[i14];
                    i14 = i12 + 2;
                }
                i12 = i14;
                for (int i18 = 0; i18 < i17; i18++) {
                    if (i16 == 2) {
                        String fabricComponentName = FabricNameComponentMapping.getFabricComponentName((String) this.mObjBuffer[i13]);
                        i13 += 4;
                        int i19 = i12 + 1;
                        Integer numValueOf = Integer.valueOf(this.mIntBuffer[i12]);
                        i12 += 2;
                        sb2.append(String.format("CREATE [%d] - layoutable:%d - %s\n", numValueOf, Integer.valueOf(this.mIntBuffer[i19]), fabricComponentName));
                    } else if (i16 == 4) {
                        sb2.append(String.format("DELETE [%d]\n", Integer.valueOf(this.mIntBuffer[i12])));
                        i12++;
                    } else if (i16 == 8) {
                        Integer numValueOf2 = Integer.valueOf(this.mIntBuffer[i12]);
                        int i20 = i12 + 2;
                        Integer numValueOf3 = Integer.valueOf(this.mIntBuffer[i12 + 1]);
                        i12 += 3;
                        sb2.append(String.format("INSERT [%d]->[%d] @%d\n", numValueOf2, numValueOf3, Integer.valueOf(this.mIntBuffer[i20])));
                    } else if (i16 == 16) {
                        Integer numValueOf4 = Integer.valueOf(this.mIntBuffer[i12]);
                        int i21 = i12 + 2;
                        Integer numValueOf5 = Integer.valueOf(this.mIntBuffer[i12 + 1]);
                        i12 += 3;
                        sb2.append(String.format("REMOVE [%d]->[%d] @%d\n", numValueOf4, numValueOf5, Integer.valueOf(this.mIntBuffer[i21])));
                    } else {
                        if (i16 == 32) {
                            i10 = i13 + 1;
                            Object obj = this.mObjBuffer[i13];
                            i11 = i12 + 1;
                            sb2.append(String.format("UPDATE PROPS [%d]: %s\n", Integer.valueOf(this.mIntBuffer[i12]), FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT ? obj != null ? obj.toString() : "<null>" : "<hidden>"));
                        } else if (i16 == INSTRUCTION_UPDATE_STATE) {
                            i10 = i13 + 1;
                            StateWrapper stateWrapper = (StateWrapper) this.mObjBuffer[i13];
                            i11 = i12 + 1;
                            sb2.append(String.format("UPDATE STATE [%d]: %s\n", Integer.valueOf(this.mIntBuffer[i12]), FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT ? stateWrapper != null ? stateWrapper.toString() : "<null>" : "<hidden>"));
                        } else if (i16 == 128) {
                            int[] iArr2 = this.mIntBuffer;
                            int i22 = iArr2[i12];
                            int i23 = iArr2[i12 + 1];
                            int i24 = iArr2[i12 + 2];
                            int i25 = iArr2[i12 + 3];
                            int i26 = iArr2[i12 + 4];
                            int i27 = iArr2[i12 + 5];
                            int i28 = i12 + 7;
                            int i29 = iArr2[i12 + 6];
                            i12 += 8;
                            sb2.append(String.format("UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection: %d\n", Integer.valueOf(i23), Integer.valueOf(i22), Integer.valueOf(i24), Integer.valueOf(i25), Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(i29), Integer.valueOf(iArr2[i28])));
                        } else if (i16 == INSTRUCTION_UPDATE_PADDING) {
                            Integer numValueOf6 = Integer.valueOf(this.mIntBuffer[i12]);
                            Integer numValueOf7 = Integer.valueOf(this.mIntBuffer[i12 + 1]);
                            Integer numValueOf8 = Integer.valueOf(this.mIntBuffer[i12 + 2]);
                            int i30 = i12 + 4;
                            Integer numValueOf9 = Integer.valueOf(this.mIntBuffer[i12 + 3]);
                            i12 += 5;
                            sb2.append(String.format("UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", numValueOf6, numValueOf7, numValueOf8, numValueOf9, Integer.valueOf(this.mIntBuffer[i30])));
                        } else if (i16 == INSTRUCTION_UPDATE_OVERFLOW_INSET) {
                            Integer numValueOf10 = Integer.valueOf(this.mIntBuffer[i12]);
                            Integer numValueOf11 = Integer.valueOf(this.mIntBuffer[i12 + 1]);
                            Integer numValueOf12 = Integer.valueOf(this.mIntBuffer[i12 + 2]);
                            int i31 = i12 + 4;
                            Integer numValueOf13 = Integer.valueOf(this.mIntBuffer[i12 + 3]);
                            i12 += 5;
                            sb2.append(String.format("UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", numValueOf10, numValueOf11, numValueOf12, numValueOf13, Integer.valueOf(this.mIntBuffer[i31])));
                        } else {
                            if (i16 != 256) {
                                p298w3.a.m(TAG, "String so far: " + sb2.toString());
                                throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i16 + " at index: " + i12);
                            }
                            i13++;
                            sb2.append(String.format("UPDATE EVENTEMITTER [%d]\n", Integer.valueOf(this.mIntBuffer[i12])));
                            i12++;
                        }
                        i12 = i11;
                        i13 = i10;
                    }
                }
            }
            return sb2.toString();
        } catch (Exception e10) {
            p298w3.a.n(TAG, "Caught exception trying to print", e10);
            StringBuilder sb3 = new StringBuilder();
            for (int i32 = 0; i32 < this.mIntBufferLen; i32++) {
                sb3.append(this.mIntBuffer[i32]);
                sb3.append(", ");
            }
            p298w3.a.m(TAG, sb3.toString());
            for (int i33 = 0; i33 < this.mObjBufferLen; i33++) {
                String str = TAG;
                Object obj2 = this.mObjBuffer[i33];
                p298w3.a.m(str, obj2 != null ? obj2.toString() : "null");
            }
            return "";
        }
    }
}
