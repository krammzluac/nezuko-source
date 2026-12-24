package l1;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;

/* JADX INFO: loaded from: classes.dex */
public final class r extends Canvas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f6301a;

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path path) {
        v4.d.m(path, "path");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipOutPath(path);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float f9, float f10, float f11, float f12) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipOutRect(f9, f10, f11, f12);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path) {
        v4.d.m(path, "path");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipPath(path);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f9, float f10, float f11, float f12) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipRect(f9, f10, f11, f12);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix matrix) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.concat(matrix);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.disableZ();
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int i9, int i10, int i11, int i12) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawARGB(i9, i10, i11, i12);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float f9, float f10, float f11, float f12, float f13, float f14, boolean z, Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawArc(f9, f10, f11, f12, f13, f14, z, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, float f9, float f10, Paint paint) {
        v4.d.m(bitmap, "bitmap");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap bitmap, int i9, int i10, float[] fArr, int i11, int[] iArr, int i12, Paint paint) {
        v4.d.m(bitmap, "bitmap");
        v4.d.m(fArr, "verts");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawBitmapMesh(bitmap, i9, i10, fArr, i11, iArr, i12, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float f9, float f10, float f11, Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawCircle(f9, f10, f11, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i9) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawColor(i9);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float f9, float f10, RectF rectF2, float f11, float f12, Paint paint) {
        v4.d.m(rectF, "outer");
        v4.d.m(rectF2, "inner");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawDoubleRoundRect(rectF, f9, f10, rectF2, f11, f12, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] iArr, int i9, float[] fArr, int i10, int i11, Font font, Paint paint) {
        v4.d.m(iArr, "glyphIds");
        v4.d.m(fArr, "positions");
        v4.d.m(font, "font");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawGlyphs(iArr, i9, fArr, i10, i11, font, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float f9, float f10, float f11, float f12, Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawLine(f9, f10, f11, f12, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, int i9, int i10, Paint paint) {
        v4.d.m(fArr, "pts");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawLines(fArr, i9, i10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float f9, float f10, float f11, float f12, Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawOval(f9, f10, f11, f12, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPaint(paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        v4.d.m(ninePatch, "patch");
        v4.d.m(rect, "dst");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPatch(ninePatch, rect, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path path, Paint paint) {
        v4.d.m(path, "path");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPath(path, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        v4.d.m(picture, "picture");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPicture(picture);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float f9, float f10, Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPoint(f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, int i9, int i10, Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPoints(fArr, i9, i10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String str, float[] fArr, Paint paint) {
        v4.d.m(str, "text");
        v4.d.m(fArr, "pos");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPosText(str, fArr, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int i9, int i10, int i11) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawRGB(i9, i10, i11);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f9, float f10, float f11, float f12, Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawRect(f9, f10, f11, f12, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode renderNode) {
        v4.d.m(renderNode, "renderNode");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawRenderNode(renderNode);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f9, float f10, float f11, float f12, float f13, float f14, Paint paint) {
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawRoundRect(f9, f10, f11, f12, f13, f14, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence charSequence, int i9, int i10, float f9, float f10, Paint paint) {
        v4.d.m(charSequence, "text");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawText(charSequence, i9, i10, f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String str, Path path, float f9, float f10, Paint paint) {
        v4.d.m(str, "text");
        v4.d.m(path, "path");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawTextOnPath(str, path, f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText measuredText, int i9, int i10, int i11, int i12, float f9, float f10, boolean z, Paint paint) {
        v4.d.m(measuredText, "text");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawTextRun(measuredText, i9, i10, i11, i12, f9, f10, z, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode vertexMode, int i9, float[] fArr, int i10, float[] fArr2, int i11, int[] iArr, int i12, short[] sArr, int i13, int i14, Paint paint) {
        v4.d.m(vertexMode, "mode");
        v4.d.m(fArr, "verts");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawVertices(vertexMode, i9, fArr, i10, fArr2, i11, iArr, i12, sArr, i13, i14, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.enableZ();
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect rect) {
        v4.d.m(rect, "bounds");
        Canvas canvas = this.f6301a;
        if (canvas == null) {
            v4.d.q0("nativeCanvas");
            throw null;
        }
        boolean clipBounds = canvas.getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.getDensity();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.getDrawFilter();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.getHeight();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix matrix) {
        v4.d.m(matrix, "ctm");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.getMatrix(matrix);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.getMaximumBitmapHeight();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.getMaximumBitmapWidth();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.getSaveCount();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.getWidth();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.isOpaque();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f9, float f10, float f11, float f12) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.quickReject(f9, f10, f11, f12);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.restore();
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int i9) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.restoreToCount(i9);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void rotate(float f9) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.rotate(f9);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int save() {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.save();
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f9, float f10, float f11, float f12, Paint paint) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.saveLayer(f9, f10, f11, f12, paint);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f9, float f10, float f11, float f12, int i9) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f9, f10, f11, f12, i9);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void scale(float f9, float f10) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.scale(f9, f10);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap bitmap) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.setBitmap(bitmap);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int i9) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.setDensity(i9);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter drawFilter) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.setDrawFilter(drawFilter);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix matrix) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.setMatrix(matrix);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void skew(float f9, float f10) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.skew(f9, f10);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void translate(float f9, float f10) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.translate(f9, f10);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int i9, int i10, int i11, int i12) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipOutRect(i9, i10, i11, i12);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path, Region.Op op) {
        v4.d.m(path, "path");
        v4.d.m(op, "op");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipPath(path, op);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f9, float f10, float f11, float f12, Region.Op op) {
        v4.d.m(op, "op");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipRect(f9, f10, f11, f12, op);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF rectF, float f9, float f10, boolean z, Paint paint) {
        v4.d.m(rectF, "oval");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawArc(rectF, f9, f10, z, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        v4.d.m(bitmap, "bitmap");
        v4.d.m(matrix, "matrix");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, matrix, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i9, BlendMode blendMode) {
        v4.d.m(blendMode, "mode");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawColor(i9, blendMode);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        v4.d.m(rectF, "outer");
        v4.d.m(fArr, "outerRadii");
        v4.d.m(rectF2, "inner");
        v4.d.m(fArr2, "innerRadii");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawDoubleRoundRect(rectF, fArr, rectF2, fArr2, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, Paint paint) {
        v4.d.m(fArr, "pts");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawLines(fArr, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF rectF, Paint paint) {
        v4.d.m(rectF, "oval");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawOval(rectF, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        v4.d.m(ninePatch, "patch");
        v4.d.m(rectF, "dst");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPatch(ninePatch, rectF, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect rect) {
        v4.d.m(picture, "picture");
        v4.d.m(rect, "dst");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPicture(picture, rect);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, Paint paint) {
        v4.d.m(fArr, "pts");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPoints(fArr, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] cArr, int i9, int i10, float[] fArr, Paint paint) {
        v4.d.m(cArr, "text");
        v4.d.m(fArr, "pos");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPosText(cArr, i9, i10, fArr, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect rect, Paint paint) {
        v4.d.m(rect, "r");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawRect(rect, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF rectF, float f9, float f10, Paint paint) {
        v4.d.m(rectF, "rect");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawRoundRect(rectF, f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, float f9, float f10, Paint paint) {
        v4.d.m(str, "text");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawText(str, f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] cArr, int i9, int i10, Path path, float f9, float f10, Paint paint) {
        v4.d.m(cArr, "text");
        v4.d.m(path, "path");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawTextOnPath(cArr, i9, i10, path, f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence charSequence, int i9, int i10, int i11, int i12, float f9, float f10, boolean z, Paint paint) {
        v4.d.m(charSequence, "text");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawTextRun(charSequence, i9, i10, i11, i12, f9, f10, z, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f9, float f10, float f11, float f12, Canvas.EdgeType edgeType) {
        v4.d.m(edgeType, "type");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.quickReject(f9, f10, f11, f12, edgeType);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f9, float f10, float f11, float f12, Paint paint, int i9) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.saveLayer(f9, f10, f11, f12, paint, i9);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f9, float f10, float f11, float f12, int i9, int i10) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f9, f10, f11, f12, i9, i10);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect rect) {
        v4.d.m(rect, "rect");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipOutRect(rect);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int i9, int i10, int i11, int i12) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipRect(i9, i10, i11, i12);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        v4.d.m(bitmap, "bitmap");
        v4.d.m(rect2, "dst");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rect2, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i9, PorterDuff.Mode mode) {
        v4.d.m(mode, "mode");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawColor(i9, mode);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF rectF) {
        v4.d.m(picture, "picture");
        v4.d.m(rectF, "dst");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawPicture(picture, rectF);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF rectF, Paint paint) {
        v4.d.m(rectF, "rect");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawRect(rectF, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, int i9, int i10, float f9, float f10, Paint paint) {
        v4.d.m(str, "text");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawText(str, i9, i10, f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] cArr, int i9, int i10, int i11, int i12, float f9, float f10, boolean z, Paint paint) {
        v4.d.m(cArr, "text");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawTextRun(cArr, i9, i10, i11, i12, f9, f10, z, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path) {
        v4.d.m(path, "path");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.quickReject(path);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i9) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i9);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF rectF) {
        v4.d.m(rectF, "rect");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipOutRect(rectF);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect) {
        v4.d.m(rect, "rect");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipRect(rect);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        v4.d.m(bitmap, "bitmap");
        v4.d.m(rectF, "dst");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rectF, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j5) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawColor(j5);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] cArr, int i9, int i10, float f9, float f10, Paint paint) {
        v4.d.m(cArr, "text");
        v4.d.m(paint, "paint");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawText(cArr, i9, i10, f9, f10, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        v4.d.m(path, "path");
        v4.d.m(edgeType, "type");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.quickReject(path, edgeType);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint, int i9) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint, i9);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i9, int i10) {
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i9, i10);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect, Region.Op op) {
        v4.d.m(rect, "rect");
        v4.d.m(op, "op");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipRect(rect, op);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i9, int i10, float f9, float f10, int i11, int i12, boolean z, Paint paint) {
        v4.d.m(iArr, "colors");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i9, i10, f9, f10, i11, i12, z, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j5, BlendMode blendMode) {
        v4.d.m(blendMode, "mode");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawColor(j5, blendMode);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF) {
        v4.d.m(rectF, "rect");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.quickReject(rectF);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF) {
        v4.d.m(rectF, "rect");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipRect(rectF);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i9, int i10, int i11, int i12, int i13, int i14, boolean z, Paint paint) {
        v4.d.m(iArr, "colors");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i9, i10, i11, i12, i13, i14, z, paint);
        } else {
            v4.d.q0("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        v4.d.m(rectF, "rect");
        v4.d.m(edgeType, "type");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.quickReject(rectF, edgeType);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF, Region.Op op) {
        v4.d.m(rectF, "rect");
        v4.d.m(op, "op");
        Canvas canvas = this.f6301a;
        if (canvas != null) {
            return canvas.clipRect(rectF, op);
        }
        v4.d.q0("nativeCanvas");
        throw null;
    }
}
