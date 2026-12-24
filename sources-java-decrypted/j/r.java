package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f5471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f5474g;

    public r(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i9, s5.k kVar, Rect rect) {
        this.f5468a = 2;
        s4.h.m(rect.left);
        s4.h.m(rect.top);
        s4.h.m(rect.right);
        s4.h.m(rect.bottom);
        this.f5470c = rect;
        this.f5471d = colorStateList2;
        this.f5472e = colorStateList;
        this.f5473f = colorStateList3;
        this.f5469b = i9;
        this.f5474g = kVar;
    }

    public static r b(Context context, int i9) {
        s4.h.l("Cannot create a CalendarItemStyle with a styleResId of 0", i9 != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i9, y4.a.f10833o);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
        ColorStateList colorStateListL = c6.l(context, typedArrayObtainStyledAttributes, 4);
        ColorStateList colorStateListL2 = c6.l(context, typedArrayObtainStyledAttributes, 9);
        ColorStateList colorStateListL3 = c6.l(context, typedArrayObtainStyledAttributes, 7);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        s5.k kVarA = s5.k.a(context, typedArrayObtainStyledAttributes.getResourceId(5, 0), typedArrayObtainStyledAttributes.getResourceId(6, 0), new s5.a(0)).a();
        typedArrayObtainStyledAttributes.recycle();
        return new r(colorStateListL, colorStateListL2, colorStateListL3, dimensionPixelSize, kVarA, rect);
    }

    public final void a() {
        View view = (View) this.f5470c;
        Drawable background = view.getBackground();
        if (background != null) {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 <= 21 ? i9 == 21 : ((t3) this.f5472e) != null) {
                if (((t3) this.f5474g) == null) {
                    this.f5474g = new t3();
                }
                t3 t3Var = (t3) this.f5474g;
                t3Var.f5505c = null;
                t3Var.f5504b = false;
                t3Var.f5506d = null;
                t3Var.f5503a = false;
                WeakHashMap weakHashMap = r2.y0.f7923a;
                ColorStateList colorStateListG = r2.n0.g(view);
                if (colorStateListG != null) {
                    t3Var.f5504b = true;
                    t3Var.f5505c = colorStateListG;
                }
                PorterDuff.Mode modeH = r2.n0.h(view);
                if (modeH != null) {
                    t3Var.f5503a = true;
                    t3Var.f5506d = modeH;
                }
                if (t3Var.f5504b || t3Var.f5503a) {
                    x.e(background, t3Var, view.getDrawableState());
                    return;
                }
            }
            t3 t3Var2 = (t3) this.f5473f;
            if (t3Var2 != null) {
                x.e(background, t3Var2, view.getDrawableState());
                return;
            }
            t3 t3Var3 = (t3) this.f5472e;
            if (t3Var3 != null) {
                x.e(background, t3Var3, view.getDrawableState());
            }
        }
    }

    public final ColorStateList c() {
        Object obj = this.f5473f;
        if (((t3) obj) != null) {
            return (ColorStateList) ((t3) obj).f5505c;
        }
        return null;
    }

    public final PorterDuff.Mode d() {
        Object obj = this.f5473f;
        if (((t3) obj) != null) {
            return (PorterDuff.Mode) ((t3) obj).f5506d;
        }
        return null;
    }

    public final void e(AttributeSet attributeSet, int i9) {
        ColorStateList colorStateListI;
        Object obj = this.f5470c;
        View view = (View) obj;
        Context context = view.getContext();
        int[] iArr = c.a.A;
        d.e eVarY = d.e.y(context, attributeSet, iArr, i9);
        r2.y0.o(view, view.getContext(), iArr, attributeSet, (TypedArray) eVarY.f3640u, i9);
        try {
            if (eVarY.v(0)) {
                this.f5469b = eVarY.s(0, -1);
                x xVar = (x) this.f5471d;
                Context context2 = ((View) obj).getContext();
                int i10 = this.f5469b;
                synchronized (xVar) {
                    colorStateListI = xVar.f5562a.i(context2, i10);
                }
                if (colorStateListI != null) {
                    h(colorStateListI);
                }
            }
            if (eVarY.v(1)) {
                r2.y0.r((View) obj, eVarY.j(1));
            }
            if (eVarY.v(2)) {
                View view2 = (View) obj;
                PorterDuff.Mode modeC = t1.c(eVarY.q(2, -1), null);
                int i11 = Build.VERSION.SDK_INT;
                r2.n0.r(view2, modeC);
                if (i11 == 21) {
                    Drawable background = view2.getBackground();
                    boolean z = (r2.n0.g(view2) == null && r2.n0.h(view2) == null) ? false : true;
                    if (background != null && z) {
                        if (background.isStateful()) {
                            background.setState(view2.getDrawableState());
                        }
                        r2.h0.q(view2, background);
                    }
                }
            }
            eVarY.z();
        } catch (Throwable th) {
            eVarY.z();
            throw th;
        }
    }

    public final void f() {
        this.f5469b = -1;
        h(null);
        a();
    }

    public final void g(int i9) {
        ColorStateList colorStateListI;
        this.f5469b = i9;
        x xVar = (x) this.f5471d;
        if (xVar != null) {
            Context context = ((View) this.f5470c).getContext();
            synchronized (xVar) {
                colorStateListI = xVar.f5562a.i(context, i9);
            }
        } else {
            colorStateListI = null;
        }
        h(colorStateListI);
        a();
    }

    public final void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((t3) this.f5472e) == null) {
                this.f5472e = new t3();
            }
            Object obj = this.f5472e;
            ((t3) obj).f5505c = colorStateList;
            ((t3) obj).f5504b = true;
        } else {
            this.f5472e = null;
        }
        a();
    }

    public final void i(ColorStateList colorStateList) {
        if (((t3) this.f5473f) == null) {
            this.f5473f = new t3();
        }
        t3 t3Var = (t3) this.f5473f;
        t3Var.f5505c = colorStateList;
        t3Var.f5504b = true;
        a();
    }

    public final void j(PorterDuff.Mode mode) {
        if (((t3) this.f5473f) == null) {
            this.f5473f = new t3();
        }
        t3 t3Var = (t3) this.f5473f;
        t3Var.f5506d = mode;
        t3Var.f5503a = true;
        a();
    }

    public final String toString() {
        switch (this.f5468a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.f5470c) + ", mProviderPackage: " + ((String) this.f5471d) + ", mQuery: " + ((String) this.f5472e) + ", mCertificates:");
                for (int i9 = 0; i9 < ((List) this.f5473f).size(); i9++) {
                    sb.append(" [");
                    List list = (List) ((List) this.f5473f).get(i9);
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list.get(i10), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                }
                sb.append("}");
                sb.append("mCertificatesArray: " + this.f5469b);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public r(View view) {
        this.f5468a = 0;
        this.f5469b = -1;
        this.f5470c = view;
        this.f5471d = x.a();
    }

    public r(String str, String str2, String str3, List list) {
        this.f5468a = 1;
        str.getClass();
        this.f5470c = str;
        str2.getClass();
        this.f5471d = str2;
        this.f5472e = str3;
        list.getClass();
        this.f5473f = list;
        this.f5469b = 0;
        this.f5474g = str + "-" + str2 + "-" + str3;
    }
}
