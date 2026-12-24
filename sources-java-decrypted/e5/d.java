package e5;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import com.nezukosamp.game.R;
import i8.l;
import java.util.WeakHashMap;
import r2.i0;
import r2.y0;
import s4.h;
import s5.g;
import s5.i;
import s5.j;
import s5.k;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final double f4188y = Math.cos(Math.toRadians(45.0d));
    public static final ColorDrawable z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialCardView f4189a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f4191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f4192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f4197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f4198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4200l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f4201m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f4202n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public RippleDrawable f4203o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayerDrawable f4204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f4205q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4207s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f4208t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TimeInterpolator f4209u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f4210v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f4211w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4190b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4206r = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f4212x = 0.0f;

    static {
        z = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public d(MaterialCardView materialCardView, AttributeSet attributeSet) {
        this.f4189a = materialCardView;
        g gVar = new g(materialCardView.getContext(), attributeSet, R.attr.materialCardViewStyle, R.style.Widget_MaterialComponents_CardView);
        this.f4191c = gVar;
        gVar.j(materialCardView.getContext());
        gVar.o();
        j jVarE = gVar.f8527s.f8506a.e();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, y4.a.f10821c, R.attr.materialCardViewStyle, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            jVarE.f8539e = new s5.a(dimension);
            jVarE.f8540f = new s5.a(dimension);
            jVarE.f8541g = new s5.a(dimension);
            jVarE.f8542h = new s5.a(dimension);
        }
        this.f4192d = new g();
        h(jVarE.a());
        this.f4209u = i8.d.W(materialCardView.getContext(), R.attr.motionEasingLinearInterpolator, z4.a.f11079a);
        this.f4210v = i8.d.V(materialCardView.getContext(), R.attr.motionDurationShort2, 300);
        this.f4211w = i8.d.V(materialCardView.getContext(), R.attr.motionDurationShort1, 300);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(l lVar, float f9) {
        if (lVar instanceof i) {
            return (float) ((1.0d - f4188y) * ((double) f9));
        }
        if (lVar instanceof s5.d) {
            return f9 / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        l lVar = this.f4201m.f8547a;
        g gVar = this.f4191c;
        return Math.max(Math.max(b(lVar, gVar.h()), b(this.f4201m.f8548b, gVar.f8527s.f8506a.f8552f.a(gVar.g()))), Math.max(b(this.f4201m.f8549c, gVar.f8527s.f8506a.f8553g.a(gVar.g())), b(this.f4201m.f8550d, gVar.f8527s.f8506a.f8554h.a(gVar.g()))));
    }

    public final LayerDrawable c() {
        if (this.f4203o == null) {
            int[] iArr = q5.d.f7451a;
            this.f4205q = new g(this.f4201m);
            this.f4203o = new RippleDrawable(this.f4199k, null, this.f4205q);
        }
        if (this.f4204p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f4203o, this.f4192d, this.f4198j});
            this.f4204p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.f4204p;
    }

    public final c d(Drawable drawable) {
        int iCeil;
        int i9;
        MaterialCardView materialCardView = this.f4189a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (i() ? a() : 0.0f));
            i9 = iCeil2;
        } else {
            iCeil = 0;
            i9 = 0;
        }
        return new c(drawable, iCeil, i9, iCeil, i9);
    }

    public final void e(int i9, int i10) {
        int iCeil;
        int iCeil2;
        int i11;
        int i12;
        if (this.f4204p != null) {
            MaterialCardView materialCardView = this.f4189a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (i() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (i() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i13 = this.f4195g;
            int i14 = (i13 & 8388613) == 8388613 ? ((i9 - this.f4193e) - this.f4194f) - iCeil2 : this.f4193e;
            int i15 = (i13 & 80) == 80 ? this.f4193e : ((i10 - this.f4193e) - this.f4194f) - iCeil;
            int i16 = (i13 & 8388613) == 8388613 ? this.f4193e : ((i9 - this.f4193e) - this.f4194f) - iCeil2;
            int i17 = (i13 & 80) == 80 ? ((i10 - this.f4193e) - this.f4194f) - iCeil : this.f4193e;
            WeakHashMap weakHashMap = y0.f7923a;
            if (i0.d(materialCardView) == 1) {
                i12 = i16;
                i11 = i14;
            } else {
                i11 = i16;
                i12 = i14;
            }
            this.f4204p.setLayerInset(2, i12, i17, i11, i15);
        }
    }

    public final void f(boolean z8, boolean z9) {
        Drawable drawable = this.f4198j;
        if (drawable != null) {
            if (!z9) {
                drawable.setAlpha(z8 ? 255 : 0);
                this.f4212x = z8 ? 1.0f : 0.0f;
                return;
            }
            float f9 = z8 ? 1.0f : 0.0f;
            float f10 = z8 ? 1.0f - this.f4212x : this.f4212x;
            ValueAnimator valueAnimator = this.f4208t;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f4208t = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f4212x, f9);
            this.f4208t = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new b(0, this));
            this.f4208t.setInterpolator(this.f4209u);
            this.f4208t.setDuration((long) ((z8 ? this.f4210v : this.f4211w) * f10));
            this.f4208t.start();
        }
    }

    public final void g(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = h.s0(drawable).mutate();
            this.f4198j = drawableMutate;
            l2.b.h(drawableMutate, this.f4200l);
            f(this.f4189a.isChecked(), false);
        } else {
            this.f4198j = z;
        }
        LayerDrawable layerDrawable = this.f4204p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.f4198j);
        }
    }

    public final void h(k kVar) {
        this.f4201m = kVar;
        g gVar = this.f4191c;
        gVar.setShapeAppearanceModel(kVar);
        gVar.N = !gVar.k();
        g gVar2 = this.f4192d;
        if (gVar2 != null) {
            gVar2.setShapeAppearanceModel(kVar);
        }
        g gVar3 = this.f4205q;
        if (gVar3 != null) {
            gVar3.setShapeAppearanceModel(kVar);
        }
    }

    public final boolean i() {
        MaterialCardView materialCardView = this.f4189a;
        return materialCardView.getPreventCornerOverlap() && this.f4191c.k() && materialCardView.getUseCompatPadding();
    }

    public final void j() {
        MaterialCardView materialCardView = this.f4189a;
        float cardViewRadius = 0.0f;
        float fA = ((materialCardView.getPreventCornerOverlap() && !this.f4191c.k()) || i()) ? a() : 0.0f;
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - f4188y) * ((double) materialCardView.getCardViewRadius()));
        }
        int i9 = (int) (fA - cardViewRadius);
        Rect rect = this.f4190b;
        materialCardView.f6606u.set(rect.left + i9, rect.top + i9, rect.right + i9, rect.bottom + i9);
        g4.b bVar = materialCardView.f6608w;
        if (!((n.a) bVar.f4641u).getUseCompatPadding()) {
            bVar.C(0, 0, 0, 0);
            return;
        }
        n.b bVar2 = (n.b) ((Drawable) bVar.f4640t);
        float f9 = bVar2.f6613e;
        float f10 = bVar2.f6609a;
        int iCeil = (int) Math.ceil(n.c.a(f9, f10, bVar.v()));
        int iCeil2 = (int) Math.ceil(n.c.b(f9, f10, bVar.v()));
        bVar.C(iCeil, iCeil2, iCeil, iCeil2);
    }

    public final void k() {
        boolean z8 = this.f4206r;
        MaterialCardView materialCardView = this.f4189a;
        if (!z8) {
            materialCardView.setBackgroundInternal(d(this.f4191c));
        }
        materialCardView.setForeground(d(this.f4197i));
    }
}
