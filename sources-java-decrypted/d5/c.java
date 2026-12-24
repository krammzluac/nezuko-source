package d5;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import com.google.android.material.button.MaterialButton;
import com.nezukosamp.game.R;
import java.util.WeakHashMap;
import r2.i0;
import r2.y0;
import s5.f;
import s5.g;
import s5.k;
import s5.v;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final boolean f3989u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f3990v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f3991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f3992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f3999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f4002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f4003m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4007q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LayerDrawable f4009s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4010t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4004n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4005o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4006p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4008r = true;

    static {
        int i9 = Build.VERSION.SDK_INT;
        f3989u = true;
        f3990v = i9 <= 22;
    }

    public c(MaterialButton materialButton, k kVar) {
        this.f3991a = materialButton;
        this.f3992b = kVar;
    }

    public final v a() {
        LayerDrawable layerDrawable = this.f4009s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (v) (this.f4009s.getNumberOfLayers() > 2 ? this.f4009s.getDrawable(2) : this.f4009s.getDrawable(1));
    }

    public final g b(boolean z) {
        LayerDrawable layerDrawable = this.f4009s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) (f3989u ? (LayerDrawable) ((InsetDrawable) this.f4009s.getDrawable(0)).getDrawable() : this.f4009s).getDrawable(!z ? 1 : 0);
    }

    public final void c(k kVar) {
        this.f3992b = kVar;
        if (!f3990v || this.f4005o) {
            if (b(false) != null) {
                b(false).setShapeAppearanceModel(kVar);
            }
            if (b(true) != null) {
                b(true).setShapeAppearanceModel(kVar);
            }
            if (a() != null) {
                a().setShapeAppearanceModel(kVar);
                return;
            }
            return;
        }
        WeakHashMap weakHashMap = y0.f7923a;
        MaterialButton materialButton = this.f3991a;
        int iF = i0.f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iE = i0.e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        e();
        i0.k(materialButton, iF, paddingTop, iE, paddingBottom);
    }

    public final void d(int i9, int i10) {
        WeakHashMap weakHashMap = y0.f7923a;
        MaterialButton materialButton = this.f3991a;
        int iF = i0.f(materialButton);
        int paddingTop = materialButton.getPaddingTop();
        int iE = i0.e(materialButton);
        int paddingBottom = materialButton.getPaddingBottom();
        int i11 = this.f3995e;
        int i12 = this.f3996f;
        this.f3996f = i10;
        this.f3995e = i9;
        if (!this.f4005o) {
            e();
        }
        i0.k(materialButton, iF, (paddingTop + i9) - i11, iE, (paddingBottom + i10) - i12);
    }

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
    public final void e() {
        Drawable insetDrawable;
        g gVar = new g(this.f3992b);
        MaterialButton materialButton = this.f3991a;
        gVar.j(materialButton.getContext());
        l2.b.h(gVar, this.f4000j);
        PorterDuff.Mode mode = this.f3999i;
        if (mode != null) {
            l2.b.i(gVar, mode);
        }
        float f9 = this.f3998h;
        ColorStateList colorStateList = this.f4001k;
        gVar.f8527s.f8516k = f9;
        gVar.invalidateSelf();
        f fVar = gVar.f8527s;
        if (fVar.f8509d != colorStateList) {
            fVar.f8509d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f3992b);
        gVar2.setTint(0);
        float f10 = this.f3998h;
        int iA = this.f4004n ? i8.d.A(materialButton, R.attr.colorSurface) : 0;
        gVar2.f8527s.f8516k = f10;
        gVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iA);
        f fVar2 = gVar2.f8527s;
        if (fVar2.f8509d != colorStateListValueOf) {
            fVar2.f8509d = colorStateListValueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        if (f3989u) {
            g gVar3 = new g(this.f3992b);
            this.f4003m = gVar3;
            l2.b.g(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(q5.d.a(this.f4002l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f3993c, this.f3995e, this.f3994d, this.f3996f), this.f4003m);
            this.f4009s = rippleDrawable;
            insetDrawable = rippleDrawable;
        } else {
            g gVar4 = new g(this.f3992b);
            q5.a aVar = new q5.a();
            aVar.f7448a = gVar4;
            aVar.f7449b = false;
            q5.b bVar = new q5.b(aVar);
            this.f4003m = bVar;
            l2.b.h(bVar, q5.d.a(this.f4002l));
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f4003m});
            this.f4009s = layerDrawable;
            insetDrawable = new InsetDrawable((Drawable) layerDrawable, this.f3993c, this.f3995e, this.f3994d, this.f3996f);
        }
        materialButton.setInternalBackground(insetDrawable);
        g gVarB = b(false);
        if (gVarB != null) {
            gVarB.l(this.f4010t);
            gVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f9 = this.f3998h;
            ColorStateList colorStateList = this.f4001k;
            gVarB.f8527s.f8516k = f9;
            gVarB.invalidateSelf();
            f fVar = gVarB.f8527s;
            if (fVar.f8509d != colorStateList) {
                fVar.f8509d = colorStateList;
                gVarB.onStateChange(gVarB.getState());
            }
            if (gVarB2 != null) {
                float f10 = this.f3998h;
                int iA = this.f4004n ? i8.d.A(this.f3991a, R.attr.colorSurface) : 0;
                gVarB2.f8527s.f8516k = f10;
                gVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iA);
                f fVar2 = gVarB2.f8527s;
                if (fVar2.f8509d != colorStateListValueOf) {
                    fVar2.f8509d = colorStateListValueOf;
                    gVarB2.onStateChange(gVarB2.getState());
                }
            }
        }
    }
}
