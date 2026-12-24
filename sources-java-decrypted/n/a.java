package n;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import j6.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends FrameLayout {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f6602x = {R.attr.colorBackground};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final d f6603y = new d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f6604s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f6605t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f6606u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f6607v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final g4.b f6608w;

    public a(Context context, AttributeSet attributeSet) {
        Resources resources;
        int i9;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, com.nezukosamp.game.R.attr.materialCardViewStyle);
        Rect rect = new Rect();
        this.f6606u = rect;
        this.f6607v = new Rect();
        g4.b bVar = new g4.b(this);
        this.f6608w = bVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.a.f6366a, com.nezukosamp.game.R.attr.materialCardViewStyle, com.nezukosamp.game.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f6602x);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            if (fArr[2] > 0.5f) {
                resources = getResources();
                i9 = com.nezukosamp.game.R.color.cardview_light_background;
            } else {
                resources = getResources();
                i9 = com.nezukosamp.game.R.color.cardview_dark_background;
            }
            colorStateListValueOf = ColorStateList.valueOf(resources.getColor(i9));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f6604s = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f6605t = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        d dVar = f6603y;
        b bVar2 = new b(dimension, colorStateListValueOf);
        bVar.f4640t = bVar2;
        setBackgroundDrawable(bVar2);
        setClipToOutline(true);
        setElevation(dimension2);
        dVar.j(bVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((b) ((Drawable) this.f6608w.f4640t)).f6616h;
    }

    public float getCardElevation() {
        return ((a) this.f6608w.f4641u).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f6606u.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f6606u.left;
    }

    public int getContentPaddingRight() {
        return this.f6606u.right;
    }

    public int getContentPaddingTop() {
        return this.f6606u.top;
    }

    public float getMaxCardElevation() {
        return ((b) ((Drawable) this.f6608w.f4640t)).f6613e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f6605t;
    }

    public float getRadius() {
        return ((b) ((Drawable) this.f6608w.f4640t)).f6609a;
    }

    public boolean getUseCompatPadding() {
        return this.f6604s;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
    }

    public void setCardBackgroundColor(int i9) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i9);
        b bVar = (b) ((Drawable) this.f6608w.f4640t);
        if (colorStateListValueOf == null) {
            bVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        bVar.f6616h = colorStateListValueOf;
        bVar.f6610b.setColor(colorStateListValueOf.getColorForState(bVar.getState(), bVar.f6616h.getDefaultColor()));
        bVar.invalidateSelf();
    }

    public void setCardElevation(float f9) {
        ((a) this.f6608w.f4641u).setElevation(f9);
    }

    public void setMaxCardElevation(float f9) {
        f6603y.j(this.f6608w, f9);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i9) {
        super.setMinimumHeight(i9);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i9) {
        super.setMinimumWidth(i9);
    }

    @Override // android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i9, int i10, int i11, int i12) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.f6605t) {
            this.f6605t = z;
            d dVar = f6603y;
            g4.b bVar = this.f6608w;
            dVar.j(bVar, ((b) ((Drawable) bVar.f4640t)).f6613e);
        }
    }

    public void setRadius(float f9) {
        b bVar = (b) ((Drawable) this.f6608w.f4640t);
        if (f9 == bVar.f6609a) {
            return;
        }
        bVar.f6609a = f9;
        bVar.b(null);
        bVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.f6604s != z) {
            this.f6604s = z;
            d dVar = f6603y;
            g4.b bVar = this.f6608w;
            dVar.j(bVar, ((b) ((Drawable) bVar.f4640t)).f6613e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        b bVar = (b) ((Drawable) this.f6608w.f4640t);
        if (colorStateList == null) {
            bVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        bVar.f6616h = colorStateList;
        bVar.f6610b.setColor(colorStateList.getColorForState(bVar.getState(), bVar.f6616h.getDefaultColor()));
        bVar.invalidateSelf();
    }
}
