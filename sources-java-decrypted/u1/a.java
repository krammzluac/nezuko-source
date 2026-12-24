package u1;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import s0.h0;
import s0.i0;
import u0.e;
import u0.j;
import u0.k;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f8958a;

    public a(e eVar) {
        this.f8958a = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            j jVar = j.f8953b;
            e eVar = this.f8958a;
            if (d.c(eVar, jVar)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (eVar instanceof k) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((k) eVar).f8954b);
                textPaint.setStrokeMiter(((k) eVar).f8955c);
                int i9 = ((k) eVar).f8957e;
                if (i0.a(i9, 0)) {
                    join = Paint.Join.MITER;
                } else if (i0.a(i9, 1)) {
                    join = Paint.Join.ROUND;
                } else if (i0.a(i9, 2)) {
                    join = Paint.Join.BEVEL;
                } else {
                    join = Paint.Join.MITER;
                }
                textPaint.setStrokeJoin(join);
                int i10 = ((k) eVar).f8956d;
                if (h0.a(i10, 0)) {
                    cap = Paint.Cap.BUTT;
                } else if (h0.a(i10, 1)) {
                    cap = Paint.Cap.ROUND;
                } else if (h0.a(i10, 2)) {
                    cap = Paint.Cap.SQUARE;
                } else {
                    cap = Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                ((k) eVar).getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
