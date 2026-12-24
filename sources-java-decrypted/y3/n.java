package y3;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class n implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k2.f[] f10790b;

    public /* synthetic */ n(int i9) {
        this.f10789a = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f9, Object obj, Object obj2) {
        switch (this.f10789a) {
            case 0:
                Rect rect = (Rect) obj;
                Rect rect2 = (Rect) obj2;
                int i9 = rect.left;
                int i10 = i9 + ((int) ((rect2.left - i9) * f9));
                int i11 = rect.top;
                int i12 = i11 + ((int) ((rect2.top - i11) * f9));
                int i13 = rect.right;
                int i14 = i13 + ((int) ((rect2.right - i13) * f9));
                int i15 = rect.bottom;
                int i16 = i15 + ((int) ((rect2.bottom - i15) * f9));
                Rect rect3 = (Rect) this.f10790b;
                if (rect3 == null) {
                    return new Rect(i10, i12, i14, i16);
                }
                rect3.set(i10, i12, i14, i16);
                return (Rect) this.f10790b;
            default:
                k2.f[] fVarArr = (k2.f[]) obj;
                k2.f[] fVarArr2 = (k2.f[]) obj2;
                if (!a6.b.f(fVarArr, fVarArr2)) {
                    throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
                }
                if (!a6.b.f(this.f10790b, fVarArr)) {
                    this.f10790b = a6.b.o(fVarArr);
                }
                for (int i17 = 0; i17 < fVarArr.length; i17++) {
                    k2.f fVar = this.f10790b[i17];
                    k2.f fVar2 = fVarArr[i17];
                    k2.f fVar3 = fVarArr2[i17];
                    fVar.getClass();
                    fVar.f5903a = fVar2.f5903a;
                    int i18 = 0;
                    while (true) {
                        float[] fArr = fVar2.f5904b;
                        if (i18 < fArr.length) {
                            fVar.f5904b[i18] = (fVar3.f5904b[i18] * f9) + ((1.0f - f9) * fArr[i18]);
                            i18++;
                        }
                    }
                }
                return this.f10790b;
        }
    }
}
