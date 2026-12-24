package c1;

import androidx.fragment.app.q;
import java.util.ArrayList;
import q.i;
import r.y1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a[] f2686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2687e;

    public b() {
        int i9;
        y1.m(1, "strategy");
        this.f2683a = false;
        this.f2684b = 1;
        int iE = i.e(1);
        if (iE == 0) {
            i9 = 3;
        } else {
            if (iE != 1) {
                throw new q();
            }
            i9 = 2;
        }
        this.f2685c = i9;
        a[] aVarArr = new a[20];
        for (int i10 = 0; i10 < 20; i10++) {
            aVarArr[i10] = null;
        }
        this.f2686d = aVarArr;
    }

    public final void a(float f9, long j5) {
        int i9 = (this.f2687e + 1) % 20;
        this.f2687e = i9;
        a[] aVarArr = this.f2686d;
        a aVar = aVarArr[i9];
        if (aVar != null) {
            aVar.f2681a = j5;
            aVar.f2682b = f9;
        } else {
            a aVar2 = new a();
            aVar2.f2681a = j5;
            aVar2.f2682b = f9;
            aVarArr[i9] = aVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    public final float b() {
        float fFloatValue;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i9 = this.f2687e;
        a[] aVarArr = this.f2686d;
        a aVar = aVarArr[i9];
        if (aVar == null) {
            return 0.0f;
        }
        a aVar2 = aVar;
        int i10 = 0;
        while (true) {
            a aVar3 = aVarArr[i9];
            if (aVar3 == null) {
                break;
            }
            long j5 = aVar.f2681a;
            long j9 = aVar3.f2681a;
            float f9 = j5 - j9;
            float fAbs = Math.abs(j9 - aVar2.f2681a);
            if (f9 > 100.0f || fAbs > 40.0f) {
                break;
            }
            arrayList.add(Float.valueOf(aVar3.f2682b));
            arrayList2.add(Float.valueOf(-f9));
            if (i9 == 0) {
                i9 = 20;
            }
            i9--;
            i10++;
            if (i10 >= 20) {
                break;
            }
            aVar2 = aVar3;
        }
        if (i10 < this.f2685c) {
            return 0.0f;
        }
        int iE = i.e(this.f2684b);
        if (iE == 0) {
            try {
                fFloatValue = ((Number) q4.a.q0(arrayList2, arrayList).get(1)).floatValue();
            } catch (IllegalArgumentException unused) {
                fFloatValue = 0.0f;
            }
        } else {
            if (iE != 1) {
                throw new q();
            }
            int size = arrayList.size();
            if (size < 2) {
                fFloatValue = 0.0f;
            } else {
                boolean z = this.f2683a;
                if (size != 2) {
                    int i11 = size - 1;
                    float f10 = 0.0f;
                    for (int i12 = i11; i12 > 0; i12--) {
                        int i13 = i12 - 1;
                        if (((Number) arrayList2.get(i12)).floatValue() != ((Number) arrayList2.get(i13)).floatValue()) {
                            float fSignum = Math.signum(f10) * ((float) Math.sqrt(Math.abs(f10) * 2));
                            float fFloatValue2 = (z ? -((Number) arrayList.get(i13)).floatValue() : ((Number) arrayList.get(i12)).floatValue() - ((Number) arrayList.get(i13)).floatValue()) / (((Number) arrayList2.get(i12)).floatValue() - ((Number) arrayList2.get(i13)).floatValue());
                            float fAbs2 = (Math.abs(fFloatValue2) * (fFloatValue2 - fSignum)) + f10;
                            if (i12 == i11) {
                                fAbs2 *= 0.5f;
                            }
                            f10 = fAbs2;
                        }
                    }
                    fFloatValue = Math.signum(f10) * ((float) Math.sqrt(Math.abs(f10) * 2));
                } else if (((Number) arrayList2.get(0)).floatValue() == ((Number) arrayList2.get(1)).floatValue()) {
                    fFloatValue = 0.0f;
                } else {
                    fFloatValue = (z ? ((Number) arrayList.get(0)).floatValue() : ((Number) arrayList.get(0)).floatValue() - ((Number) arrayList.get(1)).floatValue()) / (((Number) arrayList2.get(0)).floatValue() - ((Number) arrayList2.get(1)).floatValue());
                }
            }
        }
        return fFloatValue * 1000;
    }
}
