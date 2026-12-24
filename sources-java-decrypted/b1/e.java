package b1;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f2171b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f2172c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f2173d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2174e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2175f = -1;

    /* JADX WARN: Code duplicated, block: B:100:0x01be  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:72:0x014b  */
    /* JADX WARN: Code duplicated, block: B:74:0x014e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0152 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0154  */
    /* JADX WARN: Code duplicated, block: B:80:0x015a  */
    /* JADX WARN: Code duplicated, block: B:81:0x015d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0160  */
    /* JADX WARN: Code duplicated, block: B:83:0x0163  */
    /* JADX WARN: Code duplicated, block: B:84:0x0167  */
    /* JADX WARN: Code duplicated, block: B:87:0x0175  */
    /* JADX WARN: Code duplicated, block: B:89:0x0183  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a8  */
    public final t a(MotionEvent motionEvent, y yVar) {
        int i9;
        long j5;
        int i10;
        long jD;
        long jR;
        long jA;
        int toolType;
        int i11;
        int historySize;
        int i12;
        long jF;
        float historicalX;
        y yVar2 = yVar;
        v4.d.m(motionEvent, "motionEvent");
        v4.d.m(yVar2, "positionCalculator");
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f2171b;
        SparseBooleanArray sparseBooleanArray = this.f2172c;
        if (actionMasked == 3) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType2 = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType2 != this.f2174e || source != this.f2175f) {
                this.f2174e = toolType2;
                this.f2175f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        long j9 = 1;
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j10 = this.f2170a;
                this.f2170a = j10 + 1;
                sparseLongArray.put(pointerId, j10);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j11 = this.f2170a;
                this.f2170a = j11 + 1;
                sparseLongArray.put(pointerId2, j11);
            }
        }
        boolean z = actionMasked == 10 || actionMasked == 7 || actionMasked == 9;
        boolean z8 = actionMasked == 8;
        if (z) {
            i9 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i9 = 1;
        }
        int actionIndex2 = actionMasked != i9 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f2173d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i13 = 0;
        while (i13 < pointerCount) {
            boolean z9 = (z || i13 == actionIndex2 || (z8 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i13);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                long jValueAt = sparseLongArray.valueAt(iIndexOfKey);
                i10 = i13;
                j5 = jValueAt;
            } else {
                long j12 = this.f2170a;
                this.f2170a = j12 + j9;
                sparseLongArray.put(pointerId3, j12);
                j5 = j12;
                i10 = i13;
            }
            float pressure = motionEvent.getPressure(i10);
            long jF2 = s7.z.f(motionEvent.getX(i10), motionEvent.getY(i10));
            if (i10 == 0) {
                jA = s7.z.f(motionEvent.getRawX(), motionEvent.getRawY());
            } else {
                if (Build.VERSION.SDK_INT >= 29) {
                    jA = f.f2180a.a(motionEvent, i10);
                } else {
                    jD = jF2;
                    jR = ((AndroidComposeView) yVar2).r(jF2);
                }
                toolType = motionEvent.getToolType(i10);
                if (toolType == 0) {
                    if (toolType != 1) {
                        i11 = 1;
                    } else if (toolType != 2) {
                        i11 = 3;
                    } else if (toolType != 3) {
                        i11 = 2;
                    } else if (toolType != 4) {
                        i11 = 4;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    historySize = motionEvent.getHistorySize();
                    i12 = 0;
                    while (i12 < historySize) {
                        historicalX = motionEvent.getHistoricalX(i10, i12);
                        float historicalY = motionEvent.getHistoricalY(i10, i12);
                        if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                            arrayList2.add(new c(motionEvent.getHistoricalEventTime(i12), s7.z.f(historicalX, historicalY)));
                        }
                        i12++;
                        actionIndex2 = actionIndex2;
                    }
                    int i14 = actionIndex2;
                    if (motionEvent.getActionMasked() == 8) {
                        jF = s7.z.f(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                    } else {
                        jF = r0.c.f7783b;
                    }
                    arrayList.add(new u(j5, motionEvent.getEventTime(), jR, jD, z9, pressure, i11, sparseBooleanArray.get(motionEvent.getPointerId(i10), false), arrayList2, jF));
                    yVar2 = yVar;
                    i13 = i10 + 1;
                    actionIndex2 = i14;
                    z = z;
                    j9 = 1;
                }
                i11 = 0;
                ArrayList arrayList3 = new ArrayList();
                historySize = motionEvent.getHistorySize();
                i12 = 0;
                while (i12 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i10, i12);
                    float historicalY2 = motionEvent.getHistoricalY(i10, i12);
                    if (Float.isInfinite(historicalX)) {
                    }
                    i12++;
                    actionIndex2 = actionIndex2;
                }
                int i15 = actionIndex2;
                if (motionEvent.getActionMasked() == 8) {
                    jF = s7.z.f(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    jF = r0.c.f7783b;
                }
                arrayList.add(new u(j5, motionEvent.getEventTime(), jR, jD, z9, pressure, i11, sparseBooleanArray.get(motionEvent.getPointerId(i10), false), arrayList3, jF));
                yVar2 = yVar;
                i13 = i10 + 1;
                actionIndex2 = i15;
                z = z;
                j9 = 1;
            }
            jR = jA;
            jD = ((AndroidComposeView) yVar2).D(jA);
            toolType = motionEvent.getToolType(i10);
            if (toolType == 0) {
                if (toolType != 1) {
                    i11 = 1;
                } else if (toolType != 2) {
                    i11 = 3;
                } else if (toolType != 3) {
                    i11 = 2;
                } else if (toolType != 4) {
                    i11 = 4;
                }
                ArrayList arrayList4 = new ArrayList();
                historySize = motionEvent.getHistorySize();
                i12 = 0;
                while (i12 < historySize) {
                    historicalX = motionEvent.getHistoricalX(i10, i12);
                    float historicalY3 = motionEvent.getHistoricalY(i10, i12);
                    if (Float.isInfinite(historicalX)) {
                    }
                    i12++;
                    actionIndex2 = actionIndex2;
                }
                int i16 = actionIndex2;
                if (motionEvent.getActionMasked() == 8) {
                    jF = s7.z.f(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    jF = r0.c.f7783b;
                }
                arrayList.add(new u(j5, motionEvent.getEventTime(), jR, jD, z9, pressure, i11, sparseBooleanArray.get(motionEvent.getPointerId(i10), false), arrayList4, jF));
                yVar2 = yVar;
                i13 = i10 + 1;
                actionIndex2 = i16;
                z = z;
                j9 = 1;
            }
            i11 = 0;
            ArrayList arrayList5 = new ArrayList();
            historySize = motionEvent.getHistorySize();
            i12 = 0;
            while (i12 < historySize) {
                historicalX = motionEvent.getHistoricalX(i10, i12);
                float historicalY4 = motionEvent.getHistoricalY(i10, i12);
                if (Float.isInfinite(historicalX)) {
                }
                i12++;
                actionIndex2 = actionIndex2;
            }
            int i17 = actionIndex2;
            if (motionEvent.getActionMasked() == 8) {
                jF = s7.z.f(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                jF = r0.c.f7783b;
            }
            arrayList.add(new u(j5, motionEvent.getEventTime(), jR, jD, z9, pressure, i11, sparseBooleanArray.get(motionEvent.getPointerId(i10), false), arrayList5, jF));
            yVar2 = yVar;
            i13 = i10 + 1;
            actionIndex2 = i17;
            z = z;
            j9 = 1;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i18 = 0;
                while (true) {
                    if (i18 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i18) == iKeyAt) {
                        break;
                    }
                    i18++;
                }
            }
        }
        motionEvent.getEventTime();
        return new t(arrayList, motionEvent);
    }
}
