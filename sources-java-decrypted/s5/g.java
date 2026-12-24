package s5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import y3.z;

/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements l2.e, v {
    public static final Paint O;
    public final RectF A;
    public final RectF B;
    public final Region C;
    public final Region D;
    public k E;
    public final Paint F;
    public final Paint G;
    public final r5.a H;
    public final z I;
    public final m J;
    public PorterDuffColorFilter K;
    public PorterDuffColorFilter L;
    public final RectF M;
    public boolean N;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public f f8527s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final t[] f8528t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final t[] f8529u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final BitSet f8530v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f8531w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Matrix f8532x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Path f8533y;
    public final Path z;

    static {
        Paint paint = new Paint(1);
        O = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public final void a(RectF rectF, Path path) {
        m mVar = this.J;
        f fVar = this.f8527s;
        mVar.a(fVar.f8506a, fVar.f8515j, rectF, this.I, path);
        if (this.f8527s.f8514i != 1.0f) {
            Matrix matrix = this.f8532x;
            matrix.reset();
            float f9 = this.f8527s.f8514i;
            matrix.setScale(f9, f9, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.M, true);
    }

    public final PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z) {
        int color;
        int iC;
        if (colorStateList == null || mode == null) {
            return (!z || (iC = c((color = paint.getColor()))) == color) ? null : new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN);
        }
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = c(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    public final int c(int i9) {
        int i10;
        f fVar = this.f8527s;
        float f9 = fVar.f8519n + fVar.f8520o + fVar.f8518m;
        k5.a aVar = fVar.f8507b;
        if (aVar == null || !aVar.f6124a || k2.a.e(i9, 255) != aVar.f6127d) {
            return i9;
        }
        float f10 = aVar.f6128e;
        float fMin = (f10 <= 0.0f || f9 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f9 / f10)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i9);
        int iJ = i8.d.J(fMin, k2.a.e(i9, 255), aVar.f6125b);
        if (fMin > 0.0f && (i10 = aVar.f6126c) != 0) {
            iJ = k2.a.c(k2.a.e(i10, k5.a.f6123f), iJ);
        }
        return k2.a.e(iJ, iAlpha);
    }

    public final void d(Canvas canvas) {
        if (this.f8530v.cardinality() > 0) {
            Log.w("g", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i9 = this.f8527s.f8523r;
        Path path = this.f8533y;
        r5.a aVar = this.H;
        if (i9 != 0) {
            canvas.drawPath(path, aVar.f7980a);
        }
        for (int i10 = 0; i10 < 4; i10++) {
            t tVar = this.f8528t[i10];
            int i11 = this.f8527s.f8522q;
            Matrix matrix = t.f8588b;
            tVar.a(matrix, aVar, i11, canvas);
            this.f8529u[i10].a(matrix, aVar, this.f8527s.f8522q, canvas);
        }
        if (this.N) {
            f fVar = this.f8527s;
            int iSin = (int) (Math.sin(Math.toRadians(fVar.f8524s)) * ((double) fVar.f8523r));
            f fVar2 = this.f8527s;
            int iCos = (int) (Math.cos(Math.toRadians(fVar2.f8524s)) * ((double) fVar2.f8523r));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, O);
            canvas.translate(iSin, iCos);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:42:0x0121  */
    /* JADX WARN: Code duplicated, block: B:44:0x0129  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iWidth;
        Paint paint = this.F;
        paint.setColorFilter(this.K);
        int alpha = paint.getAlpha();
        int i9 = this.f8527s.f8517l;
        paint.setAlpha(((i9 + (i9 >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.G;
        paint2.setColorFilter(this.L);
        paint2.setStrokeWidth(this.f8527s.f8516k);
        int alpha2 = paint2.getAlpha();
        int i10 = this.f8527s.f8517l;
        paint2.setAlpha(((i10 + (i10 >>> 7)) * alpha2) >>> 8);
        boolean z = this.f8531w;
        Path path = this.f8533y;
        if (z) {
            float f9 = -(i() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            k kVar = this.f8527s.f8506a;
            j jVarE = kVar.e();
            c bVar = kVar.f8551e;
            if (!(bVar instanceof h)) {
                bVar = new b(f9, bVar);
            }
            jVarE.f8539e = bVar;
            c bVar2 = kVar.f8552f;
            if (!(bVar2 instanceof h)) {
                bVar2 = new b(f9, bVar2);
            }
            jVarE.f8540f = bVar2;
            c bVar3 = kVar.f8554h;
            if (!(bVar3 instanceof h)) {
                bVar3 = new b(f9, bVar3);
            }
            jVarE.f8542h = bVar3;
            c bVar4 = kVar.f8553g;
            if (!(bVar4 instanceof h)) {
                bVar4 = new b(f9, bVar4);
            }
            jVarE.f8541g = bVar4;
            k kVarA = jVarE.a();
            this.E = kVarA;
            m mVar = this.J;
            float f10 = this.f8527s.f8515j;
            RectF rectF = this.B;
            rectF.set(g());
            float strokeWidth = i() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            mVar.a(kVarA, f10, rectF, null, this.z);
            a(g(), path);
            this.f8531w = false;
        }
        f fVar = this.f8527s;
        int i11 = fVar.f8521p;
        if (i11 != 1 && fVar.f8522q > 0) {
            if (i11 != 2) {
                int i12 = Build.VERSION.SDK_INT;
                if (!k() && !path.isConvex() && i12 < 29) {
                    canvas.save();
                    f fVar2 = this.f8527s;
                    int iSin = (int) (Math.sin(Math.toRadians(fVar2.f8524s)) * ((double) fVar2.f8523r));
                    f fVar3 = this.f8527s;
                    canvas.translate(iSin, (int) (Math.cos(Math.toRadians(fVar3.f8524s)) * ((double) fVar3.f8523r)));
                    if (!this.N) {
                        RectF rectF2 = this.M;
                        iWidth = (int) (rectF2.width() - getBounds().width());
                        int iHeight = (int) (rectF2.height() - getBounds().height());
                        if (iWidth >= 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f8527s.f8522q * 2) + ((int) rectF2.width()) + iWidth, (this.f8527s.f8522q * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f11 = (getBounds().left - this.f8527s.f8522q) - iWidth;
                        float f12 = (getBounds().top - this.f8527s.f8522q) - iHeight;
                        canvas2.translate(-f11, -f12);
                        d(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f11, f12, (Paint) null);
                        bitmapCreateBitmap.recycle();
                    } else {
                        d(canvas);
                    }
                    canvas.restore();
                }
            } else {
                canvas.save();
                f fVar4 = this.f8527s;
                int iSin2 = (int) (Math.sin(Math.toRadians(fVar4.f8524s)) * ((double) fVar4.f8523r));
                f fVar5 = this.f8527s;
                canvas.translate(iSin2, (int) (Math.cos(Math.toRadians(fVar5.f8524s)) * ((double) fVar5.f8523r)));
                if (!this.N) {
                    RectF rectF3 = this.M;
                    iWidth = (int) (rectF3.width() - getBounds().width());
                    int iHeight2 = (int) (rectF3.height() - getBounds().height());
                    if (iWidth >= 0) {
                    }
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                d(canvas);
                canvas.restore();
            }
        }
        f fVar6 = this.f8527s;
        Paint.Style style = fVar6.f8526u;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, fVar6.f8506a, g());
        }
        if (i()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.f8552f.a(rectF) * this.f8527s.f8515j;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(Canvas canvas) {
        Paint paint = this.G;
        Path path = this.z;
        k kVar = this.E;
        RectF rectF = this.B;
        rectF.set(g());
        float strokeWidth = i() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, path, kVar, rectF);
    }

    public final RectF g() {
        RectF rectF = this.A;
        rectF.set(getBounds());
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f8527s.f8517l;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f8527s;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f8527s.f8521p == 2) {
            return;
        }
        if (k()) {
            outline.setRoundRect(getBounds(), h() * this.f8527s.f8515j);
            return;
        }
        RectF rectFG = g();
        Path path = this.f8533y;
        a(rectFG, path);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 30) {
            outline.setPath(path);
            return;
        }
        if (i9 >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            outline.setConvexPath(path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f8527s.f8513h;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.C;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.f8533y;
        a(rectFG, path);
        Region region2 = this.D;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final float h() {
        return this.f8527s.f8506a.f8551e.a(g());
    }

    public final boolean i() {
        Paint.Style style = this.f8527s.f8526u;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.G.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f8531w = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f8527s.f8511f) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f8527s.f8510e) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f8527s.f8509d) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f8527s.f8508c) != null && colorStateList4.isStateful())));
    }

    public final void j(Context context) {
        this.f8527s.f8507b = new k5.a(context);
        r();
    }

    public final boolean k() {
        return this.f8527s.f8506a.d(g());
    }

    public final void l(float f9) {
        f fVar = this.f8527s;
        if (fVar.f8519n != f9) {
            fVar.f8519n = f9;
            r();
        }
    }

    public final void m(ColorStateList colorStateList) {
        f fVar = this.f8527s;
        if (fVar.f8508c != colorStateList) {
            fVar.f8508c = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f8527s = new f(this.f8527s);
        return this;
    }

    public final void n(float f9) {
        f fVar = this.f8527s;
        if (fVar.f8515j != f9) {
            fVar.f8515j = f9;
            this.f8531w = true;
            invalidateSelf();
        }
    }

    public final void o() {
        this.H.a(-12303292);
        this.f8527s.f8525t = false;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f8531w = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z = p(iArr) || q();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final boolean p(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f8527s.f8508c == null || color2 == (colorForState2 = this.f8527s.f8508c.getColorForState(iArr, (color2 = (paint2 = this.F).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.f8527s.f8509d == null || color == (colorForState = this.f8527s.f8509d.getColorForState(iArr, (color = (paint = this.G).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean q() {
        PorterDuffColorFilter porterDuffColorFilter = this.K;
        PorterDuffColorFilter porterDuffColorFilter2 = this.L;
        f fVar = this.f8527s;
        this.K = b(fVar.f8511f, fVar.f8512g, this.F, true);
        f fVar2 = this.f8527s;
        this.L = b(fVar2.f8510e, fVar2.f8512g, this.G, false);
        f fVar3 = this.f8527s;
        if (fVar3.f8525t) {
            this.H.a(fVar3.f8511f.getColorForState(getState(), 0));
        }
        return (q2.b.a(porterDuffColorFilter, this.K) && q2.b.a(porterDuffColorFilter2, this.L)) ? false : true;
    }

    public final void r() {
        f fVar = this.f8527s;
        float f9 = fVar.f8519n + fVar.f8520o;
        fVar.f8522q = (int) Math.ceil(0.75f * f9);
        this.f8527s.f8523r = (int) Math.ceil(f9 * 0.25f);
        q();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i9) {
        f fVar = this.f8527s;
        if (fVar.f8517l != i9) {
            fVar.f8517l = i9;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f8527s.getClass();
        super.invalidateSelf();
    }

    @Override // s5.v
    public final void setShapeAppearanceModel(k kVar) {
        this.f8527s.f8506a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i9) {
        setTintList(ColorStateList.valueOf(i9));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f8527s.f8511f = colorStateList;
        q();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f8527s;
        if (fVar.f8512g != mode) {
            fVar.f8512g = mode;
            q();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i9, int i10) {
        this(k.b(context, attributeSet, i9, i10).a());
    }

    public g(f fVar) {
        m mVar;
        this.f8528t = new t[4];
        this.f8529u = new t[4];
        this.f8530v = new BitSet(8);
        this.f8532x = new Matrix();
        this.f8533y = new Path();
        this.z = new Path();
        this.A = new RectF();
        this.B = new RectF();
        this.C = new Region();
        this.D = new Region();
        Paint paint = new Paint(1);
        this.F = paint;
        Paint paint2 = new Paint(1);
        this.G = paint2;
        this.H = new r5.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mVar = l.f8559a;
        } else {
            mVar = new m();
        }
        this.J = mVar;
        this.M = new RectF();
        this.N = true;
        this.f8527s = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        q();
        p(getState());
        this.I = new z(19, this);
    }

    public g(k kVar) {
        this(new f(kVar));
    }
}
