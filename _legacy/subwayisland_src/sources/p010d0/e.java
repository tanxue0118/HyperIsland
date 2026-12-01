package p010d0;

import I1.i;
import U.c;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import p000a.a;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseLongArray f2432b = new SparseLongArray();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f2433c = new SparseBooleanArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f2434d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2435e = -1;
    public int f = -1;

    /* JADX WARN: Code duplicated, block: B:85:0x015f  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b8  */
    public final i a(MotionEvent motionEvent, C0234w c0234w) {
        int i2;
        int i3;
        long jValueAt;
        long jA;
        long jD;
        int i4;
        int historySize;
        int i5;
        long jB;
        float historicalX;
        int actionMasked = motionEvent.getActionMasked();
        SparseLongArray sparseLongArray = this.f2432b;
        SparseBooleanArray sparseBooleanArray = this.f2433c;
        if (actionMasked == 3 || actionMasked == 4) {
            sparseLongArray.clear();
            sparseBooleanArray.clear();
            return null;
        }
        if (motionEvent.getPointerCount() == 1) {
            int toolType = motionEvent.getToolType(0);
            int source = motionEvent.getSource();
            if (toolType != this.f2435e || source != this.f) {
                this.f2435e = toolType;
                this.f = source;
                sparseBooleanArray.clear();
                sparseLongArray.clear();
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0 || actionMasked2 == 5) {
            int actionIndex = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex);
            if (sparseLongArray.indexOfKey(pointerId) < 0) {
                long j2 = this.f2431a;
                this.f2431a = j2 + 1;
                sparseLongArray.put(pointerId, j2);
                if (motionEvent.getToolType(actionIndex) == 3) {
                    sparseBooleanArray.put(pointerId, true);
                }
            }
        } else if (actionMasked2 == 9) {
            int pointerId2 = motionEvent.getPointerId(0);
            if (sparseLongArray.indexOfKey(pointerId2) < 0) {
                long j3 = this.f2431a;
                this.f2431a = j3 + 1;
                sparseLongArray.put(pointerId2, j3);
            }
        }
        boolean z2 = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z3 = actionMasked == 8;
        if (z2) {
            i2 = 1;
            sparseBooleanArray.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        } else {
            i2 = 1;
        }
        int actionIndex2 = actionMasked != i2 ? actionMasked != 6 ? -1 : motionEvent.getActionIndex() : 0;
        ArrayList arrayList = this.f2434d;
        arrayList.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i6 = 0;
        while (i6 < pointerCount) {
            boolean z4 = (z2 || i6 == actionIndex2 || (z3 && motionEvent.getButtonState() == 0)) ? false : true;
            int pointerId3 = motionEvent.getPointerId(i6);
            int iIndexOfKey = sparseLongArray.indexOfKey(pointerId3);
            if (iIndexOfKey >= 0) {
                jValueAt = sparseLongArray.valueAt(iIndexOfKey);
            } else {
                long j4 = this.f2431a;
                this.f2431a = j4 + 1;
                sparseLongArray.put(pointerId3, j4);
                jValueAt = j4;
            }
            float pressure = motionEvent.getPressure(i6);
            long jA2 = c.a(a.b(motionEvent.getX(i6), motionEvent.getY(i6)), 3);
            if (i6 == 0) {
                jA = a.b(motionEvent.getRawX(), motionEvent.getRawY());
                jD = c0234w.D(jA);
            } else {
                jA = f.f2436a.a(motionEvent, i6);
                jD = c0234w.D(jA);
            }
            long j5 = jA;
            long j6 = jD;
            int toolType2 = motionEvent.getToolType(i6);
            if (toolType2 != 0) {
                if (toolType2 == 1) {
                    i4 = 1;
                } else if (toolType2 == 2) {
                    i4 = 3;
                } else if (toolType2 == 3) {
                    i4 = 2;
                } else if (toolType2 == 4) {
                    i4 = 4;
                }
                ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
                historySize = motionEvent.getHistorySize();
                for (i5 = 0; i5 < historySize; i5++) {
                    historicalX = motionEvent.getHistoricalX(i6, i5);
                    float historicalY = motionEvent.getHistoricalY(i6, i5);
                    if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                        long jB2 = a.b(historicalX, historicalY);
                        arrayList2.add(new C0126d(motionEvent.getHistoricalEventTime(i5), jB2, jB2));
                    }
                }
                if (motionEvent.getActionMasked() == 8) {
                    jB = a.b(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
                } else {
                    jB = 0;
                }
                arrayList.add(new u(jValueAt, motionEvent.getEventTime(), j5, j6, z4, pressure, i4, sparseBooleanArray.get(motionEvent.getPointerId(i6), false), arrayList2, jB, jA2));
                i6++;
                z3 = z3;
                z2 = z2;
            }
            i4 = 0;
            ArrayList arrayList3 = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            while (i5 < historySize) {
                historicalX = motionEvent.getHistoricalX(i6, i5);
                float historicalY2 = motionEvent.getHistoricalY(i6, i5);
                if (Float.isInfinite(historicalX)) {
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                jB = a.b(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                jB = 0;
            }
            arrayList.add(new u(jValueAt, motionEvent.getEventTime(), j5, j6, z4, pressure, i4, sparseBooleanArray.get(motionEvent.getPointerId(i6), false), arrayList3, jB, jA2));
            i6++;
            z3 = z3;
            z2 = z2;
        }
        int actionMasked3 = motionEvent.getActionMasked();
        if (actionMasked3 == 1 || actionMasked3 == 6) {
            int pointerId4 = motionEvent.getPointerId(motionEvent.getActionIndex());
            i3 = 0;
            if (!sparseBooleanArray.get(pointerId4, false)) {
                sparseLongArray.delete(pointerId4);
                sparseBooleanArray.delete(pointerId4);
            }
        } else {
            i3 = 0;
        }
        if (sparseLongArray.size() > motionEvent.getPointerCount()) {
            for (int size = sparseLongArray.size() - 1; -1 < size; size--) {
                int iKeyAt = sparseLongArray.keyAt(size);
                int pointerCount2 = motionEvent.getPointerCount();
                int i7 = i3;
                while (true) {
                    if (i7 >= pointerCount2) {
                        sparseLongArray.removeAt(size);
                        sparseBooleanArray.delete(iKeyAt);
                        break;
                    }
                    if (motionEvent.getPointerId(i7) == iKeyAt) {
                        break;
                    }
                    i7++;
                }
            }
        }
        motionEvent.getEventTime();
        return new i(arrayList, 5, motionEvent);
    }
}
