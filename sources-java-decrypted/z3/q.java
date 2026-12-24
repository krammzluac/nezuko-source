package z3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class q extends h {
    public static final PorterDuff.Mode B = PorterDuff.Mode.SRC_IN;
    public final Rect A;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public o f11073t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PorterDuffColorFilter f11074u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorFilter f11075v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11076w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f11077x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float[] f11078y;
    public final Matrix z;

    public q() {
        this.f11077x = true;
        this.f11078y = new float[9];
        this.z = new Matrix();
        this.A = new Rect();
        o oVar = new o();
        oVar.f11062c = null;
        oVar.f11063d = B;
        oVar.f11061b = new n();
        this.f11073t = oVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f11016s;
        if (drawable == null) {
            return false;
        }
        l2.b.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.A;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f11075v;
        if (colorFilter == null) {
            colorFilter = this.f11074u;
        }
        Matrix matrix = this.z;
        canvas.getMatrix(matrix);
        float[] fArr = this.f11078y;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && s4.h.F(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        o oVar = this.f11073t;
        Bitmap bitmap = oVar.f11065f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != oVar.f11065f.getHeight()) {
            oVar.f11065f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            oVar.f11070k = true;
        }
        if (this.f11077x) {
            o oVar2 = this.f11073t;
            if (oVar2.f11070k || oVar2.f11066g != oVar2.f11062c || oVar2.f11067h != oVar2.f11063d || oVar2.f11069j != oVar2.f11064e || oVar2.f11068i != oVar2.f11061b.getRootAlpha()) {
                o oVar3 = this.f11073t;
                oVar3.f11065f.eraseColor(0);
                Canvas canvas2 = new Canvas(oVar3.f11065f);
                n nVar = oVar3.f11061b;
                nVar.a(nVar.f11051g, n.f11044p, canvas2, iMin, iMin2);
                o oVar4 = this.f11073t;
                oVar4.f11066g = oVar4.f11062c;
                oVar4.f11067h = oVar4.f11063d;
                oVar4.f11068i = oVar4.f11061b.getRootAlpha();
                oVar4.f11069j = oVar4.f11064e;
                oVar4.f11070k = false;
            }
        } else {
            o oVar5 = this.f11073t;
            oVar5.f11065f.eraseColor(0);
            Canvas canvas3 = new Canvas(oVar5.f11065f);
            n nVar2 = oVar5.f11061b;
            nVar2.a(nVar2.f11051g, n.f11044p, canvas3, iMin, iMin2);
        }
        o oVar6 = this.f11073t;
        if (oVar6.f11061b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (oVar6.f11071l == null) {
                Paint paint2 = new Paint();
                oVar6.f11071l = paint2;
                paint2.setFilterBitmap(true);
            }
            oVar6.f11071l.setAlpha(oVar6.f11061b.getRootAlpha());
            oVar6.f11071l.setColorFilter(colorFilter);
            paint = oVar6.f11071l;
        }
        canvas.drawBitmap(oVar6.f11065f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f11016s;
        return drawable != null ? l2.a.a(drawable) : this.f11073t.f11061b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f11073t.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f11016s;
        return drawable != null ? l2.b.c(drawable) : this.f11075v;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f11016s != null && Build.VERSION.SDK_INT >= 24) {
            return new p(this.f11016s.getConstantState());
        }
        this.f11073t.f11060a = getChangingConfigurations();
        return this.f11073t;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f11073t.f11061b.f11053i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f11073t.f11061b.f11052h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f11016s;
        return drawable != null ? l2.a.d(drawable) : this.f11073t.f11064e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            o oVar = this.f11073t;
            if (oVar != null) {
                n nVar = oVar.f11061b;
                if (nVar.f11058n == null) {
                    nVar.f11058n = Boolean.valueOf(nVar.f11051g.a());
                }
                if (nVar.f11058n.booleanValue() || ((colorStateList = this.f11073t.f11062c) != null && colorStateList.isStateful())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f11076w && super.mutate() == this) {
            o oVar = this.f11073t;
            o oVar2 = new o();
            oVar2.f11062c = null;
            oVar2.f11063d = B;
            if (oVar != null) {
                oVar2.f11060a = oVar.f11060a;
                n nVar = new n(oVar.f11061b);
                oVar2.f11061b = nVar;
                if (oVar.f11061b.f11049e != null) {
                    nVar.f11049e = new Paint(oVar.f11061b.f11049e);
                }
                if (oVar.f11061b.f11048d != null) {
                    oVar2.f11061b.f11048d = new Paint(oVar.f11061b.f11048d);
                }
                oVar2.f11062c = oVar.f11062c;
                oVar2.f11063d = oVar.f11063d;
                oVar2.f11064e = oVar.f11064e;
            }
            this.f11073t = oVar2;
            this.f11076w = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        o oVar = this.f11073t;
        ColorStateList colorStateList = oVar.f11062c;
        if (colorStateList == null || (mode = oVar.f11063d) == null) {
            z = false;
        } else {
            this.f11074u = a(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        n nVar = oVar.f11061b;
        if (nVar.f11058n == null) {
            nVar.f11058n = Boolean.valueOf(nVar.f11051g.a());
        }
        if (nVar.f11058n.booleanValue()) {
            boolean zB = oVar.f11061b.f11051g.b(iArr);
            oVar.f11070k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j5) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j5);
        } else {
            super.scheduleSelf(runnable, j5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.setAlpha(i9);
        } else if (this.f11073t.f11061b.getRootAlpha() != i9) {
            this.f11073t.f11061b.setRootAlpha(i9);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            l2.a.e(drawable, z);
        } else {
            this.f11073t.f11064e = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f11075v = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            s4.h.l0(drawable, i9);
        } else {
            setTintList(ColorStateList.valueOf(i9));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            l2.b.h(drawable, colorStateList);
            return;
        }
        o oVar = this.f11073t;
        if (oVar.f11062c != colorStateList) {
            oVar.f11062c = colorStateList;
            this.f11074u = a(colorStateList, oVar.f11063d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            l2.b.i(drawable, mode);
            return;
        }
        o oVar = this.f11073t;
        if (oVar.f11063d != mode) {
            oVar.f11063d = mode;
            this.f11074u = a(oVar.f11062c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z8) {
        Drawable drawable = this.f11016s;
        return drawable != null ? drawable.setVisible(z, z8) : super.setVisible(z, z8);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public q(o oVar) {
        this.f11077x = true;
        this.f11078y = new float[9];
        this.z = new Matrix();
        this.A = new Rect();
        this.f11073t = oVar;
        this.f11074u = a(oVar.f11062c, oVar.f11063d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        n nVar;
        int i9;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f11016s;
        if (drawable != null) {
            l2.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        o oVar = this.f11073t;
        oVar.f11061b = new n();
        TypedArray typedArrayT = s4.h.T(resources, theme, attributeSet, a.f10991a);
        o oVar2 = this.f11073t;
        n nVar2 = oVar2.f11061b;
        int i10 = !s4.h.M(xmlPullParser, "tintMode") ? -1 : typedArrayT.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i10 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i10 != 5) {
            if (i10 != 9) {
                switch (i10) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        oVar2.f11063d = mode;
        int i11 = 1;
        ColorStateList colorStateListA = null;
        if (s4.h.M(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayT.getValue(1, typedValue);
            int i12 = typedValue.type;
            if (i12 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i12 < 28 || i12 > 31) {
                Resources resources2 = typedArrayT.getResources();
                int resourceId = typedArrayT.getResourceId(1, 0);
                ThreadLocal threadLocal = j2.c.f5629a;
                try {
                    colorStateListA = j2.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e9) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e9);
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            oVar2.f11062c = colorStateList;
        }
        boolean z = oVar2.f11064e;
        if (s4.h.M(xmlPullParser, "autoMirrored")) {
            z = typedArrayT.getBoolean(5, z);
        }
        oVar2.f11064e = z;
        float f9 = nVar2.f11054j;
        if (s4.h.M(xmlPullParser, "viewportWidth")) {
            f9 = typedArrayT.getFloat(7, f9);
        }
        nVar2.f11054j = f9;
        float f10 = nVar2.f11055k;
        if (s4.h.M(xmlPullParser, "viewportHeight")) {
            f10 = typedArrayT.getFloat(8, f10);
        }
        nVar2.f11055k = f10;
        if (nVar2.f11054j <= 0.0f) {
            throw new XmlPullParserException(typedArrayT.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f10 <= 0.0f) {
            throw new XmlPullParserException(typedArrayT.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        nVar2.f11052h = typedArrayT.getDimension(3, nVar2.f11052h);
        float dimension = typedArrayT.getDimension(2, nVar2.f11053i);
        nVar2.f11053i = dimension;
        if (nVar2.f11052h <= 0.0f) {
            throw new XmlPullParserException(typedArrayT.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayT.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = nVar2.getAlpha();
        if (s4.h.M(xmlPullParser, "alpha")) {
            alpha = typedArrayT.getFloat(4, alpha);
        }
        nVar2.setAlpha(alpha);
        String string = typedArrayT.getString(0);
        if (string != null) {
            nVar2.f11057m = string;
            nVar2.f11059o.put(string, nVar2);
        }
        typedArrayT.recycle();
        oVar.f11060a = getChangingConfigurations();
        oVar.f11070k = true;
        o oVar3 = this.f11073t;
        n nVar3 = oVar3.f11061b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(nVar3.f11051g);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z8 = true;
        for (int i13 = 3; eventType != i11 && (xmlPullParser.getDepth() >= depth || eventType != i13); i13 = 3) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                k kVar = (k) arrayDeque.peek();
                boolean zEquals = "path".equals(name);
                i9 = depth;
                o.b bVar = nVar3.f11059o;
                if (zEquals) {
                    j jVar = new j();
                    jVar.f11018f = 0.0f;
                    jVar.f11020h = 1.0f;
                    jVar.f11021i = 1.0f;
                    jVar.f11022j = 0.0f;
                    jVar.f11023k = 1.0f;
                    jVar.f11024l = 0.0f;
                    Paint.Cap cap2 = Paint.Cap.BUTT;
                    jVar.f11025m = cap2;
                    Paint.Join join2 = Paint.Join.MITER;
                    jVar.f11026n = join2;
                    nVar = nVar3;
                    jVar.f11027o = 4.0f;
                    TypedArray typedArrayT2 = s4.h.T(resources, theme, attributeSet, a.f10993c);
                    if (s4.h.M(xmlPullParser, "pathData")) {
                        String string2 = typedArrayT2.getString(0);
                        if (string2 != null) {
                            jVar.f11041b = string2;
                        }
                        String string3 = typedArrayT2.getString(2);
                        if (string3 != null) {
                            jVar.f11040a = a6.b.m(string3);
                        }
                        jVar.f11019g = s4.h.G(typedArrayT2, xmlPullParser, theme, "fillColor", 1);
                        float f11 = jVar.f11021i;
                        if (s4.h.M(xmlPullParser, "fillAlpha")) {
                            f11 = typedArrayT2.getFloat(12, f11);
                        }
                        jVar.f11021i = f11;
                        int i14 = !s4.h.M(xmlPullParser, "strokeLineCap") ? -1 : typedArrayT2.getInt(8, -1);
                        Paint.Cap cap3 = jVar.f11025m;
                        if (i14 == 0) {
                            cap = cap2;
                        } else if (i14 != 1) {
                            cap = i14 != 2 ? cap3 : Paint.Cap.SQUARE;
                        } else {
                            cap = Paint.Cap.ROUND;
                        }
                        jVar.f11025m = cap;
                        int i15 = !s4.h.M(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayT2.getInt(9, -1);
                        Paint.Join join3 = jVar.f11026n;
                        if (i15 == 0) {
                            join = join2;
                        } else if (i15 != 1) {
                            join = i15 != 2 ? join3 : Paint.Join.BEVEL;
                        } else {
                            join = Paint.Join.ROUND;
                        }
                        jVar.f11026n = join;
                        float f12 = jVar.f11027o;
                        if (s4.h.M(xmlPullParser, "strokeMiterLimit")) {
                            f12 = typedArrayT2.getFloat(10, f12);
                        }
                        jVar.f11027o = f12;
                        jVar.f11017e = s4.h.G(typedArrayT2, xmlPullParser, theme, "strokeColor", 3);
                        float f13 = jVar.f11020h;
                        if (s4.h.M(xmlPullParser, "strokeAlpha")) {
                            f13 = typedArrayT2.getFloat(11, f13);
                        }
                        jVar.f11020h = f13;
                        float f14 = jVar.f11018f;
                        if (s4.h.M(xmlPullParser, "strokeWidth")) {
                            f14 = typedArrayT2.getFloat(4, f14);
                        }
                        jVar.f11018f = f14;
                        float f15 = jVar.f11023k;
                        if (s4.h.M(xmlPullParser, "trimPathEnd")) {
                            f15 = typedArrayT2.getFloat(6, f15);
                        }
                        jVar.f11023k = f15;
                        float f16 = jVar.f11024l;
                        if (s4.h.M(xmlPullParser, "trimPathOffset")) {
                            f16 = typedArrayT2.getFloat(7, f16);
                        }
                        jVar.f11024l = f16;
                        float f17 = jVar.f11022j;
                        if (s4.h.M(xmlPullParser, "trimPathStart")) {
                            f17 = typedArrayT2.getFloat(5, f17);
                        }
                        jVar.f11022j = f17;
                        int i16 = jVar.f11042c;
                        if (s4.h.M(xmlPullParser, "fillType")) {
                            i16 = typedArrayT2.getInt(13, i16);
                        }
                        jVar.f11042c = i16;
                    }
                    typedArrayT2.recycle();
                    kVar.f11029b.add(jVar);
                    if (jVar.getPathName() != null) {
                        bVar.put(jVar.getPathName(), jVar);
                    }
                    oVar3.f11060a |= jVar.f11043d;
                    z8 = false;
                } else {
                    nVar = nVar3;
                    if ("clip-path".equals(name)) {
                        i iVar = new i();
                        if (s4.h.M(xmlPullParser, "pathData")) {
                            TypedArray typedArrayT3 = s4.h.T(resources, theme, attributeSet, a.f10994d);
                            String string4 = typedArrayT3.getString(0);
                            if (string4 != null) {
                                iVar.f11041b = string4;
                            }
                            String string5 = typedArrayT3.getString(1);
                            if (string5 != null) {
                                iVar.f11040a = a6.b.m(string5);
                            }
                            iVar.f11042c = !s4.h.M(xmlPullParser, "fillType") ? 0 : typedArrayT3.getInt(2, 0);
                            typedArrayT3.recycle();
                        }
                        kVar.f11029b.add(iVar);
                        if (iVar.getPathName() != null) {
                            bVar.put(iVar.getPathName(), iVar);
                        }
                        oVar3.f11060a = iVar.f11043d | oVar3.f11060a;
                    } else if ("group".equals(name)) {
                        k kVar2 = new k();
                        TypedArray typedArrayT4 = s4.h.T(resources, theme, attributeSet, a.f10992b);
                        float f18 = kVar2.f11030c;
                        if (s4.h.M(xmlPullParser, "rotation")) {
                            f18 = typedArrayT4.getFloat(5, f18);
                        }
                        kVar2.f11030c = f18;
                        kVar2.f11031d = typedArrayT4.getFloat(1, kVar2.f11031d);
                        kVar2.f11032e = typedArrayT4.getFloat(2, kVar2.f11032e);
                        float f19 = kVar2.f11033f;
                        if (s4.h.M(xmlPullParser, "scaleX")) {
                            f19 = typedArrayT4.getFloat(3, f19);
                        }
                        kVar2.f11033f = f19;
                        float f20 = kVar2.f11034g;
                        if (s4.h.M(xmlPullParser, "scaleY")) {
                            f20 = typedArrayT4.getFloat(4, f20);
                        }
                        kVar2.f11034g = f20;
                        float f21 = kVar2.f11035h;
                        if (s4.h.M(xmlPullParser, "translateX")) {
                            f21 = typedArrayT4.getFloat(6, f21);
                        }
                        kVar2.f11035h = f21;
                        float f22 = kVar2.f11036i;
                        if (s4.h.M(xmlPullParser, "translateY")) {
                            f22 = typedArrayT4.getFloat(7, f22);
                        }
                        kVar2.f11036i = f22;
                        String string6 = typedArrayT4.getString(0);
                        if (string6 != null) {
                            kVar2.f11039l = string6;
                        }
                        kVar2.c();
                        typedArrayT4.recycle();
                        kVar.f11029b.add(kVar2);
                        arrayDeque.push(kVar2);
                        if (kVar2.getGroupName() != null) {
                            bVar.put(kVar2.getGroupName(), kVar2);
                        }
                        oVar3.f11060a = kVar2.f11038k | oVar3.f11060a;
                    }
                }
            } else {
                nVar = nVar3;
                i9 = depth;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            depth = i9;
            nVar3 = nVar;
            i11 = 1;
        }
        if (z8) {
            throw new XmlPullParserException("no path defined");
        }
        this.f11074u = a(oVar.f11062c, oVar.f11063d);
    }
}
