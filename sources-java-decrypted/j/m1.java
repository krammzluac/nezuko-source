package j;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class m1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f5412l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f5413m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5414a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5415b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f5416c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f5417d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5418e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f5419f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5420g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f5421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f5422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f5423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final l1 f5424k;

    static {
        new ConcurrentHashMap();
    }

    public m1(TextView textView) {
        this.f5422i = textView;
        this.f5423j = textView.getContext();
        int i9 = Build.VERSION.SDK_INT;
        this.f5424k = i9 >= 29 ? new k1() : i9 >= 23 ? new j1() : new l1();
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i9 : iArr) {
            if (i9 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i9)) < 0) {
                arrayList.add(Integer.valueOf(i9));
            }
        }
        if (length == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr2[i10] = ((Integer) arrayList.get(i10)).intValue();
        }
        return iArr2;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f5413m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception e9) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e9);
            return null;
        }
    }

    public static Object e(Object obj, Object obj2, String str) {
        try {
            return d(str).invoke(obj, new Object[0]);
        } catch (Exception e9) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e9);
            return obj2;
        }
    }

    public final void a() {
        if (f()) {
            if (this.f5415b) {
                if (this.f5422i.getMeasuredHeight() <= 0 || this.f5422i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f5424k.b(this.f5422i) ? 1048576 : (this.f5422i.getMeasuredWidth() - this.f5422i.getTotalPaddingLeft()) - this.f5422i.getTotalPaddingRight();
                int height = (this.f5422i.getHeight() - this.f5422i.getCompoundPaddingBottom()) - this.f5422i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f5412l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fC = c(rectF);
                        if (fC != this.f5422i.getTextSize()) {
                            g(0, fC);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f5415b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f5419f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i9 = length - 1;
        int i10 = 1;
        int i11 = 0;
        while (i10 <= i9) {
            int i12 = (i10 + i9) / 2;
            int i13 = this.f5419f[i12];
            TextView textView = this.f5422i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, textView)) != null) {
                text = transformation;
            }
            int i14 = Build.VERSION.SDK_INT;
            int iB = g1.b(textView);
            TextPaint textPaint = this.f5421h;
            if (textPaint == null) {
                this.f5421h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f5421h.set(textView.getPaint());
            this.f5421h.setTextSize(i13);
            Layout.Alignment alignment = (Layout.Alignment) e(textView, Layout.Alignment.ALIGN_NORMAL, "getLayoutAlignment");
            int iRound = Math.round(rectF.right);
            StaticLayout staticLayoutA = i14 >= 23 ? i1.a(text, alignment, iRound, iB, this.f5422i, this.f5421h, this.f5424k) : g1.a(text, alignment, iRound, textView, this.f5421h);
            if ((iB == -1 || (staticLayoutA.getLineCount() <= iB && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == text.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i15 = i12 + 1;
                i11 = i10;
                i10 = i15;
            } else {
                i11 = i12 - 1;
                i9 = i11;
            }
        }
        return this.f5419f[i11];
    }

    public final boolean f() {
        return j() && this.f5414a != 0;
    }

    public final void g(int i9, float f9) {
        Context context = this.f5423j;
        float fApplyDimension = TypedValue.applyDimension(i9, f9, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f5422i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zA = h1.a(textView);
            if (textView.getLayout() != null) {
                this.f5415b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, new Object[0]);
                    }
                } catch (Exception e9) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e9);
                }
                if (zA) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean h() {
        if (j() && this.f5414a == 1) {
            if (!this.f5420g || this.f5419f.length == 0) {
                int iFloor = ((int) Math.floor((this.f5418e - this.f5417d) / this.f5416c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i9 = 0; i9 < iFloor; i9++) {
                    iArr[i9] = Math.round((i9 * this.f5416c) + this.f5417d);
                }
                this.f5419f = b(iArr);
            }
            this.f5415b = true;
        } else {
            this.f5415b = false;
        }
        return this.f5415b;
    }

    public final boolean i() {
        int[] iArr = this.f5419f;
        int length = iArr.length;
        boolean z = length > 0;
        this.f5420g = z;
        if (z) {
            this.f5414a = 1;
            this.f5417d = iArr[0];
            this.f5418e = iArr[length - 1];
            this.f5416c = -1.0f;
        }
        return z;
    }

    public final boolean j() {
        return !(this.f5422i instanceof y);
    }

    public final void k(float f9, float f10, float f11) {
        if (f9 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f9 + "px) is less or equal to (0px)");
        }
        if (f10 <= f9) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f10 + "px) is less or equal to minimum auto-size text size (" + f9 + "px)");
        }
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f11 + "px) is less or equal to (0px)");
        }
        this.f5414a = 1;
        this.f5417d = f9;
        this.f5418e = f10;
        this.f5416c = f11;
        this.f5420g = false;
    }
}
