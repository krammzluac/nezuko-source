package j;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n3 extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5428a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n3(Class cls, String str, int i9) {
        super(cls, str);
        this.f5428a = i9;
    }

    public final Float a(View view) {
        switch (this.f5428a) {
            case 6:
                return Float.valueOf(y3.a0.f10744a.m(view));
            case 7:
            default:
                WeakHashMap weakHashMap = r2.y0.f7923a;
                return Float.valueOf(r2.i0.e(view));
            case NezukoMenu.$stable /* 8 */:
                return Float.valueOf(view.getLayoutParams().width);
            case 9:
                return Float.valueOf(view.getLayoutParams().height);
            case 10:
                WeakHashMap weakHashMap2 = r2.y0.f7923a;
                return Float.valueOf(r2.i0.f(view));
        }
    }

    public final void b(View view, PointF pointF) {
        switch (this.f5428a) {
            case 3:
                y3.a0.a(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
                break;
            case 4:
                y3.a0.a(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
                break;
            default:
                int iRound = Math.round(pointF.x);
                int iRound2 = Math.round(pointF.y);
                y3.a0.a(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
                break;
        }
    }

    public final void c(View view, Float f9) {
        switch (this.f5428a) {
            case 6:
                y3.a0.f10744a.n(view, f9.floatValue());
                break;
            case 7:
            default:
                WeakHashMap weakHashMap = r2.y0.f7923a;
                r2.i0.k(view, r2.i0.f(view), view.getPaddingTop(), f9.intValue(), view.getPaddingBottom());
                break;
            case NezukoMenu.$stable /* 8 */:
                view.getLayoutParams().width = f9.intValue();
                view.requestLayout();
                break;
            case 9:
                view.getLayoutParams().height = f9.intValue();
                view.requestLayout();
                break;
            case 10:
                int iIntValue = f9.intValue();
                int paddingTop = view.getPaddingTop();
                WeakHashMap weakHashMap2 = r2.y0.f7923a;
                r2.i0.k(view, iIntValue, paddingTop, r2.i0.e(view), view.getPaddingBottom());
                break;
        }
    }

    public final void d(y3.e eVar, PointF pointF) {
        switch (this.f5428a) {
            case 1:
                eVar.getClass();
                eVar.f10752a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                eVar.f10753b = iRound;
                int i9 = eVar.f10757f + 1;
                eVar.f10757f = i9;
                if (i9 == eVar.f10758g) {
                    y3.a0.a(eVar.f10756e, eVar.f10752a, iRound, eVar.f10754c, eVar.f10755d);
                    eVar.f10757f = 0;
                    eVar.f10758g = 0;
                }
                break;
            default:
                eVar.getClass();
                eVar.f10754c = Math.round(pointF.x);
                int iRound2 = Math.round(pointF.y);
                eVar.f10755d = iRound2;
                int i10 = eVar.f10758g + 1;
                eVar.f10758g = i10;
                if (eVar.f10757f == i10) {
                    y3.a0.a(eVar.f10756e, eVar.f10752a, eVar.f10753b, eVar.f10754c, iRound2);
                    eVar.f10757f = 0;
                    eVar.f10758g = 0;
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f5428a) {
            case 0:
                return Float.valueOf(((q3) obj).R);
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return null;
            case 6:
                return a((View) obj);
            case 7:
                WeakHashMap weakHashMap = r2.y0.f7923a;
                return r2.j0.a((View) obj);
            case NezukoMenu.$stable /* 8 */:
                return a((View) obj);
            case 9:
                return a((View) obj);
            case 10:
                return a((View) obj);
            case 11:
                return a((View) obj);
            case 12:
                return Float.valueOf(((n5.i) obj).b());
            case 13:
                return Float.valueOf(((n5.m) obj).f6722i);
            default:
                return Float.valueOf(((n5.o) obj).f6734j);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f5428a) {
            case 0:
                ((q3) obj).setThumbPosition(((Float) obj2).floatValue());
                break;
            case 1:
                d((y3.e) obj, (PointF) obj2);
                break;
            case 2:
                d((y3.e) obj, (PointF) obj2);
                break;
            case 3:
                b((View) obj, (PointF) obj2);
                break;
            case 4:
                b((View) obj, (PointF) obj2);
                break;
            case 5:
                b((View) obj, (PointF) obj2);
                break;
            case 6:
                c((View) obj, (Float) obj2);
                break;
            case 7:
                WeakHashMap weakHashMap = r2.y0.f7923a;
                r2.j0.c((View) obj, (Rect) obj2);
                break;
            case NezukoMenu.$stable /* 8 */:
                c((View) obj, (Float) obj2);
                break;
            case 9:
                c((View) obj, (Float) obj2);
                break;
            case 10:
                c((View) obj, (Float) obj2);
                break;
            case 11:
                c((View) obj, (Float) obj2);
                break;
            case 12:
                n5.i iVar = (n5.i) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                if (iVar.z != fFloatValue) {
                    iVar.z = fFloatValue;
                    iVar.invalidateSelf();
                }
                break;
            case 13:
                n5.m mVar = (n5.m) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                mVar.f6722i = fFloatValue2;
                Object obj3 = mVar.f5035b;
                ((float[]) obj3)[0] = 0.0f;
                float f9 = ((int) (fFloatValue2 * 333.0f)) / 667;
                float[] fArr = (float[]) obj3;
                f3.b bVar = mVar.f6718e;
                float interpolation = bVar.getInterpolation(f9);
                fArr[2] = interpolation;
                fArr[1] = interpolation;
                float[] fArr2 = (float[]) mVar.f5035b;
                float interpolation2 = bVar.getInterpolation(f9 + 0.49925038f);
                fArr2[4] = interpolation2;
                fArr2[3] = interpolation2;
                float[] fArr3 = (float[]) mVar.f5035b;
                fArr3[5] = 1.0f;
                if (mVar.f6721h && fArr3[3] < 1.0f) {
                    int[] iArr = (int[]) mVar.f5036c;
                    iArr[2] = iArr[1];
                    iArr[1] = iArr[0];
                    iArr[0] = i8.d.m(mVar.f6719f.f6697c[mVar.f6720g], ((n5.k) mVar.f5034a).B);
                    mVar.f6721h = false;
                }
                ((n5.k) mVar.f5034a).invalidateSelf();
                break;
            default:
                n5.o oVar = (n5.o) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                oVar.f6734j = fFloatValue3;
                int i9 = (int) (fFloatValue3 * 1800.0f);
                for (int i10 = 0; i10 < 4; i10++) {
                    ((float[]) oVar.f5035b)[i10] = Math.max(0.0f, Math.min(1.0f, oVar.f6730f[i10].getInterpolation((i9 - n5.o.f6726m[i10]) / n5.o.f6725l[i10])));
                }
                if (oVar.f6733i) {
                    Arrays.fill((int[]) oVar.f5036c, i8.d.m(oVar.f6731g.f6697c[oVar.f6732h], ((n5.k) oVar.f5034a).B));
                    oVar.f6733i = false;
                }
                ((n5.k) oVar.f5034a).invalidateSelf();
                break;
        }
    }
}
