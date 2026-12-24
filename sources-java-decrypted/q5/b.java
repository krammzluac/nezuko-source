package q5;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import l2.e;
import s5.k;
import s5.v;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable implements v, e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f7450s;

    public b(a aVar) {
        this.f7450s = aVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        a aVar = this.f7450s;
        if (aVar.f7449b) {
            aVar.f7448a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f7450s;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f7450s.f7448a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f7450s = new a(this.f7450s);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f7450s.f7448a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f7450s.f7448a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zB = d.b(iArr);
        a aVar = this.f7450s;
        if (aVar.f7449b == zB) {
            return zOnStateChange;
        }
        aVar.f7449b = zB;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f7450s.f7448a.setAlpha(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f7450s.f7448a.setColorFilter(colorFilter);
    }

    @Override // s5.v
    public final void setShapeAppearanceModel(k kVar) {
        this.f7450s.f7448a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        this.f7450s.f7448a.setTint(i9);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f7450s.f7448a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f7450s.f7448a.setTintMode(mode);
    }
}
