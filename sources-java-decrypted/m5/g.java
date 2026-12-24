package m5;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f6503m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f6504n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Constructor f6505o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static TextDirectionHeuristic f6506p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f6507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f6508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6510d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f6517k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f6511e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6512f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6513g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6514h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6515i = f6503m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6516j = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextUtils.TruncateAt f6518l = null;

    static {
        f6503m = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    public g(CharSequence charSequence, TextPaint textPaint, int i9) {
        this.f6507a = charSequence;
        this.f6508b = textPaint;
        this.f6509c = i9;
        this.f6510d = charSequence.length();
    }

    public final StaticLayout a() throws f {
        if (this.f6507a == null) {
            this.f6507a = "";
        }
        int iMax = Math.max(0, this.f6509c);
        CharSequence charSequenceEllipsize = this.f6507a;
        int i9 = this.f6512f;
        TextPaint textPaint = this.f6508b;
        if (i9 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f6518l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f6510d);
        this.f6510d = iMin;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 23) {
            if (!f6504n) {
                try {
                    f6506p = this.f6517k && i10 >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
                    Class cls = Integer.TYPE;
                    Class cls2 = Float.TYPE;
                    Constructor declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
                    f6505o = declaredConstructor;
                    declaredConstructor.setAccessible(true);
                    f6504n = true;
                } catch (Exception e9) {
                    throw new f(e9);
                }
            }
            try {
                Constructor constructor = f6505o;
                constructor.getClass();
                TextDirectionHeuristic textDirectionHeuristic = f6506p;
                textDirectionHeuristic.getClass();
                return (StaticLayout) constructor.newInstance(charSequenceEllipsize, 0, Integer.valueOf(this.f6510d), textPaint, Integer.valueOf(iMax), this.f6511e, textDirectionHeuristic, Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f6516j), null, Integer.valueOf(iMax), Integer.valueOf(this.f6512f));
            } catch (Exception e10) {
                throw new f(e10);
            }
        }
        if (this.f6517k && this.f6512f == 1) {
            this.f6511e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f6511e);
        builderObtain.setIncludePad(this.f6516j);
        builderObtain.setTextDirection(this.f6517k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f6518l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f6512f);
        float f9 = this.f6513g;
        if (f9 != 0.0f || this.f6514h != 1.0f) {
            builderObtain.setLineSpacing(f9, this.f6514h);
        }
        if (this.f6512f > 1) {
            builderObtain.setHyphenationFrequency(this.f6515i);
        }
        return builderObtain.build();
    }
}
