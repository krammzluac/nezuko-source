package h5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.google.android.material.chip.Chip;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import l2.f;
import m5.h;
import m5.i;
import s5.g;
import s5.j;
import s5.m;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g implements Drawable.Callback, h {
    public static final int[] Y0 = {R.attr.state_enabled};
    public static final ShapeDrawable Z0 = new ShapeDrawable(new OvalShape());
    public final PointF A0;
    public final Path B0;
    public final i C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public boolean J0;
    public int K0;
    public int L0;
    public ColorFilter M0;
    public PorterDuffColorFilter N0;
    public ColorStateList O0;
    public ColorStateList P;
    public PorterDuff.Mode P0;
    public ColorStateList Q;
    public int[] Q0;
    public float R;
    public boolean R0;
    public float S;
    public ColorStateList S0;
    public ColorStateList T;
    public WeakReference T0;
    public float U;
    public TextUtils.TruncateAt U0;
    public ColorStateList V;
    public boolean V0;
    public CharSequence W;
    public int W0;
    public boolean X;
    public boolean X0;
    public Drawable Y;
    public ColorStateList Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f4835a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f4836b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f4837c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Drawable f4838d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public RippleDrawable f4839e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ColorStateList f4840f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f4841g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public SpannableStringBuilder f4842h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f4843i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f4844j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Drawable f4845k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ColorStateList f4846l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public z4.b f4847m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public z4.b f4848n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f4849o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f4850p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f4851q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public float f4852r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public float f4853s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public float f4854t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public float f4855u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float f4856v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final Context f4857w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final Paint f4858x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final Paint.FontMetrics f4859y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final RectF f4860z0;

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.nezukosamp.game.R.attr.chipStyle, com.nezukosamp.game.R.style.Widget_MaterialComponents_Chip_Action);
        this.S = -1.0f;
        this.f4858x0 = new Paint(1);
        this.f4859y0 = new Paint.FontMetrics();
        this.f4860z0 = new RectF();
        this.A0 = new PointF();
        this.B0 = new Path();
        this.L0 = 255;
        this.P0 = PorterDuff.Mode.SRC_IN;
        this.T0 = new WeakReference(null);
        j(context);
        this.f4857w0 = context;
        i iVar = new i(this);
        this.C0 = iVar;
        this.W = "";
        iVar.f6519a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = Y0;
        setState(iArr);
        if (!Arrays.equals(this.Q0, iArr)) {
            this.Q0 = iArr;
            if (Y()) {
                A(getState(), iArr);
            }
        }
        this.V0 = true;
        int[] iArr2 = q5.d.f7451a;
        Z0.setTint(-1);
    }

    public static void Z(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean x(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean y(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public final boolean A(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z8;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.P;
        int iC = c(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.D0) : 0);
        boolean state = true;
        if (this.D0 != iC) {
            this.D0 = iC;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.Q;
        int iC2 = c(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.E0) : 0);
        if (this.E0 != iC2) {
            this.E0 = iC2;
            zOnStateChange = true;
        }
        int iC3 = k2.a.c(iC2, iC);
        if ((this.F0 != iC3) | (this.f8527s.f8508c == null)) {
            this.F0 = iC3;
            m(ColorStateList.valueOf(iC3));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.T;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.G0) : 0;
        if (this.G0 != colorForState) {
            this.G0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.S0 == null || !q5.d.b(iArr)) ? 0 : this.S0.getColorForState(iArr, this.H0);
        if (this.H0 != colorForState2) {
            this.H0 = colorForState2;
            if (this.R0) {
                zOnStateChange = true;
            }
        }
        p5.d dVar = this.C0.f6524f;
        int colorForState3 = (dVar == null || (colorStateList = dVar.f7096j) == null) ? 0 : colorStateList.getColorForState(iArr, this.I0);
        if (this.I0 != colorForState3) {
            this.I0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 != null) {
            int length = state2.length;
            int i9 = 0;
            while (true) {
                if (i9 < length) {
                    if (state2[i9] != 16842912) {
                        i9++;
                    } else if (this.f4843i0) {
                        z = true;
                        break;
                    }
                }
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        if (this.J0 == z || this.f4845k0 == null) {
            z8 = false;
        } else {
            float fU = u();
            this.J0 = z;
            if (fU != u()) {
                zOnStateChange = true;
                z8 = true;
            } else {
                zOnStateChange = true;
                z8 = false;
            }
        }
        ColorStateList colorStateList5 = this.O0;
        int colorForState4 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.K0) : 0;
        if (this.K0 != colorForState4) {
            this.K0 = colorForState4;
            ColorStateList colorStateList6 = this.O0;
            PorterDuff.Mode mode = this.P0;
            this.N0 = (colorStateList6 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList6.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (y(this.Y)) {
            state |= this.Y.setState(iArr);
        }
        if (y(this.f4845k0)) {
            state |= this.f4845k0.setState(iArr);
        }
        if (y(this.f4838d0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f4838d0.setState(iArr3);
        }
        int[] iArr4 = q5.d.f7451a;
        if (y(this.f4839e0)) {
            state |= this.f4839e0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z8) {
            z();
        }
        return state;
    }

    public final void B(boolean z) {
        if (this.f4843i0 != z) {
            this.f4843i0 = z;
            float fU = u();
            if (!z && this.J0) {
                this.J0 = false;
            }
            float fU2 = u();
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void C(Drawable drawable) {
        if (this.f4845k0 != drawable) {
            float fU = u();
            this.f4845k0 = drawable;
            float fU2 = u();
            Z(this.f4845k0);
            s(this.f4845k0);
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void D(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f4846l0 != colorStateList) {
            this.f4846l0 = colorStateList;
            if (this.f4844j0 && (drawable = this.f4845k0) != null && this.f4843i0) {
                l2.b.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void E(boolean z) {
        if (this.f4844j0 != z) {
            boolean zW = W();
            this.f4844j0 = z;
            boolean zW2 = W();
            if (zW != zW2) {
                if (zW2) {
                    s(this.f4845k0);
                } else {
                    Z(this.f4845k0);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void F(float f9) {
        if (this.S != f9) {
            this.S = f9;
            j jVarE = this.f8527s.f8506a.e();
            jVarE.f8539e = new s5.a(f9);
            jVarE.f8540f = new s5.a(f9);
            jVarE.f8541g = new s5.a(f9);
            jVarE.f8542h = new s5.a(f9);
            setShapeAppearanceModel(jVarE.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final void G(Drawable drawable) {
        ?? r8;
        Object obj = this.Y;
        if (obj == null) {
            r8 = 0;
        } else if (obj instanceof f) {
            r8 = obj;
            r8 = ((l2.g) ((f) obj)).f6325x;
        }
        if (r8 != drawable) {
            float fU = u();
            this.Y = drawable != null ? s4.h.s0(drawable).mutate() : null;
            float fU2 = u();
            Z(r8);
            if (X()) {
                s(this.Y);
            }
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void H(float f9) {
        if (this.f4835a0 != f9) {
            float fU = u();
            this.f4835a0 = f9;
            float fU2 = u();
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void I(ColorStateList colorStateList) {
        this.f4836b0 = true;
        if (this.Z != colorStateList) {
            this.Z = colorStateList;
            if (X()) {
                l2.b.h(this.Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void J(boolean z) {
        if (this.X != z) {
            boolean zX = X();
            this.X = z;
            boolean zX2 = X();
            if (zX != zX2) {
                if (zX2) {
                    s(this.Y);
                } else {
                    Z(this.Y);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void K(ColorStateList colorStateList) {
        if (this.T != colorStateList) {
            this.T = colorStateList;
            if (this.X0) {
                s5.f fVar = this.f8527s;
                if (fVar.f8509d != colorStateList) {
                    fVar.f8509d = colorStateList;
                    onStateChange(getState());
                }
            }
            onStateChange(getState());
        }
    }

    public final void L(float f9) {
        if (this.U != f9) {
            this.U = f9;
            this.f4858x0.setStrokeWidth(f9);
            if (this.X0) {
                this.f8527s.f8516k = f9;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final void M(Drawable drawable) {
        ?? r8;
        Object obj = this.f4838d0;
        if (obj == null) {
            r8 = 0;
        } else if (obj instanceof f) {
            r8 = obj;
            r8 = ((l2.g) ((f) obj)).f6325x;
        }
        if (r8 != drawable) {
            float fV = v();
            this.f4838d0 = drawable != null ? s4.h.s0(drawable).mutate() : null;
            int[] iArr = q5.d.f7451a;
            this.f4839e0 = new RippleDrawable(q5.d.a(this.V), this.f4838d0, Z0);
            float fV2 = v();
            Z(r8);
            if (Y()) {
                s(this.f4838d0);
            }
            invalidateSelf();
            if (fV != fV2) {
                z();
            }
        }
    }

    public final void N(float f9) {
        if (this.f4855u0 != f9) {
            this.f4855u0 = f9;
            invalidateSelf();
            if (Y()) {
                z();
            }
        }
    }

    public final void O(float f9) {
        if (this.f4841g0 != f9) {
            this.f4841g0 = f9;
            invalidateSelf();
            if (Y()) {
                z();
            }
        }
    }

    public final void P(float f9) {
        if (this.f4854t0 != f9) {
            this.f4854t0 = f9;
            invalidateSelf();
            if (Y()) {
                z();
            }
        }
    }

    public final void Q(ColorStateList colorStateList) {
        if (this.f4840f0 != colorStateList) {
            this.f4840f0 = colorStateList;
            if (Y()) {
                l2.b.h(this.f4838d0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void R(boolean z) {
        if (this.f4837c0 != z) {
            boolean zY = Y();
            this.f4837c0 = z;
            boolean zY2 = Y();
            if (zY != zY2) {
                if (zY2) {
                    s(this.f4838d0);
                } else {
                    Z(this.f4838d0);
                }
                invalidateSelf();
                z();
            }
        }
    }

    public final void S(float f9) {
        if (this.f4851q0 != f9) {
            float fU = u();
            this.f4851q0 = f9;
            float fU2 = u();
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void T(float f9) {
        if (this.f4850p0 != f9) {
            float fU = u();
            this.f4850p0 = f9;
            float fU2 = u();
            invalidateSelf();
            if (fU != fU2) {
                z();
            }
        }
    }

    public final void U(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            this.S0 = this.R0 ? q5.d.a(colorStateList) : null;
            onStateChange(getState());
        }
    }

    public final void V(p5.d dVar) {
        i iVar = this.C0;
        if (iVar.f6524f != dVar) {
            iVar.f6524f = dVar;
            if (dVar != null) {
                TextPaint textPaint = iVar.f6519a;
                Context context = this.f4857w0;
                a aVar = iVar.f6520b;
                dVar.f(context, textPaint, aVar);
                h hVar = (h) iVar.f6523e.get();
                if (hVar != null) {
                    textPaint.drawableState = hVar.getState();
                }
                dVar.e(context, textPaint, aVar);
                iVar.f6522d = true;
            }
            h hVar2 = (h) iVar.f6523e.get();
            if (hVar2 != null) {
                e eVar = (e) hVar2;
                eVar.z();
                eVar.invalidateSelf();
                eVar.onStateChange(hVar2.getState());
            }
        }
    }

    public final boolean W() {
        return this.f4844j0 && this.f4845k0 != null && this.J0;
    }

    public final boolean X() {
        return this.X && this.Y != null;
    }

    public final boolean Y() {
        return this.f4837c0 && this.f4838d0 != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // s5.g, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i9;
        int iSaveLayerAlpha;
        ?? r11;
        RectF rectF;
        int i10;
        int i11;
        float f9;
        int iSave;
        float f10;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i9 = this.L0) == 0) {
            return;
        }
        if (i9 < 255) {
            float f11 = bounds.left;
            float f12 = bounds.top;
            float f13 = bounds.right;
            float f14 = bounds.bottom;
            iSaveLayerAlpha = Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f11, f12, f13, f14, i9) : canvas.saveLayerAlpha(f11, f12, f13, f14, i9, 31);
        } else {
            iSaveLayerAlpha = 0;
        }
        boolean z = this.X0;
        Paint paint = this.f4858x0;
        RectF rectF2 = this.f4860z0;
        if (!z) {
            paint.setColor(this.D0);
            paint.setStyle(Paint.Style.FILL);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, w(), w(), paint);
        }
        if (!this.X0) {
            paint.setColor(this.E0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.M0;
            if (colorFilter == null) {
                colorFilter = this.N0;
            }
            paint.setColorFilter(colorFilter);
            rectF2.set(bounds);
            canvas.drawRoundRect(rectF2, w(), w(), paint);
        }
        if (this.X0) {
            super.draw(canvas);
        }
        if (this.U > 0.0f && !this.X0) {
            paint.setColor(this.G0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.X0) {
                ColorFilter colorFilter2 = this.M0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.N0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f15 = bounds.left;
            float f16 = this.U / 2.0f;
            rectF2.set(f15 + f16, bounds.top + f16, bounds.right - f16, bounds.bottom - f16);
            float f17 = this.S - (this.U / 2.0f);
            canvas.drawRoundRect(rectF2, f17, f17, paint);
        }
        paint.setColor(this.H0);
        paint.setStyle(Paint.Style.FILL);
        rectF2.set(bounds);
        if (this.X0) {
            RectF rectF3 = new RectF(bounds);
            Path path = this.B0;
            m mVar = this.J;
            s5.f fVar = this.f8527s;
            mVar.a(fVar.f8506a, fVar.f8515j, rectF3, this.I, path);
            r11 = 0;
            e(canvas, paint, path, this.f8527s.f8506a, g());
        } else {
            canvas.drawRoundRect(rectF2, w(), w(), paint);
            r11 = 0;
        }
        if (X()) {
            t(bounds, rectF2);
            float f18 = rectF2.left;
            float f19 = rectF2.top;
            canvas.translate(f18, f19);
            this.Y.setBounds(r11, r11, (int) rectF2.width(), (int) rectF2.height());
            this.Y.draw(canvas);
            canvas.translate(-f18, -f19);
        }
        if (W()) {
            t(bounds, rectF2);
            float f20 = rectF2.left;
            float f21 = rectF2.top;
            canvas.translate(f20, f21);
            this.f4845k0.setBounds(r11, r11, (int) rectF2.width(), (int) rectF2.height());
            this.f4845k0.draw(canvas);
            canvas.translate(-f20, -f21);
        }
        if (!this.V0 || this.W == null) {
            rectF = rectF2;
            i10 = iSaveLayerAlpha;
            i11 = 0;
        } else {
            PointF pointF = this.A0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.W;
            i iVar = this.C0;
            if (charSequence != null) {
                float fU = u() + this.f4849o0 + this.f4852r0;
                if (s4.h.F(this) == 0) {
                    pointF.x = bounds.left + fU;
                } else {
                    pointF.x = bounds.right - fU;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = iVar.f6519a;
                Paint.FontMetrics fontMetrics = this.f4859y0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF2.setEmpty();
            if (this.W != null) {
                float fU2 = u() + this.f4849o0 + this.f4852r0;
                float fV = v() + this.f4856v0 + this.f4853s0;
                if (s4.h.F(this) == 0) {
                    rectF2.left = bounds.left + fU2;
                    f10 = bounds.right - fV;
                } else {
                    rectF2.left = bounds.left + fV;
                    f10 = bounds.right - fU2;
                }
                rectF2.right = f10;
                rectF2.top = bounds.top;
                rectF2.bottom = bounds.bottom;
            }
            p5.d dVar = iVar.f6524f;
            TextPaint textPaint2 = iVar.f6519a;
            if (dVar != null) {
                textPaint2.drawableState = getState();
                iVar.f6524f.e(this.f4857w0, textPaint2, iVar.f6520b);
            }
            textPaint2.setTextAlign(align);
            String string = this.W.toString();
            if (iVar.f6522d) {
                float fMeasureText = string != null ? textPaint2.measureText((CharSequence) string, (int) r11, string.length()) : 0.0f;
                iVar.f6521c = fMeasureText;
                iVar.f6522d = r11;
                f9 = fMeasureText;
            } else {
                f9 = iVar.f6521c;
            }
            boolean z8 = Math.round(f9) > Math.round(rectF2.width());
            if (z8) {
                iSave = canvas.save();
                canvas.clipRect(rectF2);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.W;
            if (z8 && this.U0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF2.width(), this.U0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            int length = charSequence2.length();
            float f22 = pointF.x;
            float f23 = pointF.y;
            i11 = 0;
            rectF = rectF2;
            i10 = iSaveLayerAlpha;
            canvas.drawText(charSequence2, 0, length, f22, f23, textPaint2);
            if (z8) {
                canvas.restoreToCount(iSave);
            }
        }
        if (Y()) {
            rectF.setEmpty();
            if (Y()) {
                float f24 = this.f4856v0 + this.f4855u0;
                if (s4.h.F(this) == 0) {
                    float f25 = bounds.right - f24;
                    rectF.right = f25;
                    rectF.left = f25 - this.f4841g0;
                } else {
                    float f26 = bounds.left + f24;
                    rectF.left = f26;
                    rectF.right = f26 + this.f4841g0;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f27 = this.f4841g0;
                float f28 = fExactCenterY - (f27 / 2.0f);
                rectF.top = f28;
                rectF.bottom = f28 + f27;
            }
            float f29 = rectF.left;
            float f30 = rectF.top;
            canvas.translate(f29, f30);
            this.f4838d0.setBounds(i11, i11, (int) rectF.width(), (int) rectF.height());
            int[] iArr = q5.d.f7451a;
            this.f4839e0.setBounds(this.f4838d0.getBounds());
            this.f4839e0.jumpToCurrentState();
            this.f4839e0.draw(canvas);
            canvas.translate(-f29, -f30);
        }
        if (this.L0 < 255) {
            canvas.restoreToCount(i10);
        }
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.L0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.M0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.R;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        float fMeasureText;
        float fU = u() + this.f4849o0 + this.f4852r0;
        String string = this.W.toString();
        i iVar = this.C0;
        if (iVar.f6522d) {
            fMeasureText = string == null ? 0.0f : iVar.f6519a.measureText((CharSequence) string, 0, string.length());
            iVar.f6521c = fMeasureText;
            iVar.f6522d = false;
        } else {
            fMeasureText = iVar.f6521c;
        }
        return Math.min(Math.round(v() + fMeasureText + fU + this.f4853s0 + this.f4856v0), this.W0);
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (this.X0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.R, this.S);
        } else {
            outline.setRoundRect(bounds, this.S);
        }
        outline.setAlpha(this.L0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        p5.d dVar;
        ColorStateList colorStateList;
        return x(this.P) || x(this.Q) || x(this.T) || (this.R0 && x(this.S0)) || (!((dVar = this.C0.f6524f) == null || (colorStateList = dVar.f7096j) == null || !colorStateList.isStateful()) || ((this.f4844j0 && this.f4845k0 != null && this.f4843i0) || y(this.Y) || y(this.f4845k0) || x(this.O0)));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i9) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i9);
        if (X()) {
            zOnLayoutDirectionChanged |= s4.h.i0(this.Y, i9);
        }
        if (W()) {
            zOnLayoutDirectionChanged |= s4.h.i0(this.f4845k0, i9);
        }
        if (Y()) {
            zOnLayoutDirectionChanged |= s4.h.i0(this.f4838d0, i9);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        boolean zOnLevelChange = super.onLevelChange(i9);
        if (X()) {
            zOnLevelChange |= this.Y.setLevel(i9);
        }
        if (W()) {
            zOnLevelChange |= this.f4845k0.setLevel(i9);
        }
        if (Y()) {
            zOnLevelChange |= this.f4838d0.setLevel(i9);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.X0) {
            super.onStateChange(iArr);
        }
        return A(iArr, this.Q0);
    }

    public final void s(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        s4.h.i0(drawable, s4.h.F(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f4838d0) {
            if (drawable.isStateful()) {
                drawable.setState(this.Q0);
            }
            l2.b.h(drawable, this.f4840f0);
            return;
        }
        Drawable drawable2 = this.Y;
        if (drawable == drawable2 && this.f4836b0) {
            l2.b.h(drawable2, this.Z);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j5);
        }
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        if (this.L0 != i9) {
            this.L0 = i9;
            invalidateSelf();
        }
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.M0 != colorFilter) {
            this.M0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.O0 != colorStateList) {
            this.O0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // s5.g, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.P0 != mode) {
            this.P0 = mode;
            ColorStateList colorStateList = this.O0;
            this.N0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z8) {
        boolean visible = super.setVisible(z, z8);
        if (X()) {
            visible |= this.Y.setVisible(z, z8);
        }
        if (W()) {
            visible |= this.f4845k0.setVisible(z, z8);
        }
        if (Y()) {
            visible |= this.f4838d0.setVisible(z, z8);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void t(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (X() || W()) {
            float f9 = this.f4849o0 + this.f4850p0;
            Drawable drawable = this.J0 ? this.f4845k0 : this.Y;
            float intrinsicWidth = this.f4835a0;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (s4.h.F(this) == 0) {
                float f10 = rect.left + f9;
                rectF.left = f10;
                rectF.right = f10 + intrinsicWidth;
            } else {
                float f11 = rect.right - f9;
                rectF.right = f11;
                rectF.left = f11 - intrinsicWidth;
            }
            Drawable drawable2 = this.J0 ? this.f4845k0 : this.Y;
            float fCeil = this.f4835a0;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(TypedValue.applyDimension(1, 24, this.f4857w0.getResources().getDisplayMetrics()));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float u() {
        if (!X() && !W()) {
            return 0.0f;
        }
        float f9 = this.f4850p0;
        Drawable drawable = this.J0 ? this.f4845k0 : this.Y;
        float intrinsicWidth = this.f4835a0;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f9 + this.f4851q0;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final float v() {
        if (Y()) {
            return this.f4854t0 + this.f4841g0 + this.f4855u0;
        }
        return 0.0f;
    }

    public final float w() {
        return this.X0 ? h() : this.S;
    }

    public final void z() {
        d dVar = (d) this.T0.get();
        if (dVar != null) {
            Chip chip = (Chip) dVar;
            chip.b(chip.H);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }
}
