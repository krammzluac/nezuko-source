package j;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f5394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f5395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f5396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f5397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f5399i;

    public l0(SeekBar seekBar) {
        super(seekBar);
        this.f5396f = null;
        this.f5397g = null;
        this.f5398h = false;
        this.f5399i = false;
        this.f5394d = seekBar;
    }

    @Override // j.g0
    public final void a(AttributeSet attributeSet, int i9) {
        super.a(attributeSet, R.attr.seekBarStyle);
        SeekBar seekBar = this.f5394d;
        Context context = seekBar.getContext();
        int[] iArr = c.a.f2359g;
        d.e eVarY = d.e.y(context, attributeSet, iArr, R.attr.seekBarStyle);
        r2.y0.o(seekBar, seekBar.getContext(), iArr, attributeSet, (TypedArray) eVarY.f3640u, R.attr.seekBarStyle);
        Drawable drawableO = eVarY.o(0);
        if (drawableO != null) {
            seekBar.setThumb(drawableO);
        }
        Drawable drawableM = eVarY.m(1);
        Drawable drawable = this.f5395e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f5395e = drawableM;
        if (drawableM != null) {
            drawableM.setCallback(seekBar);
            s4.h.i0(drawableM, r2.i0.d(seekBar));
            if (drawableM.isStateful()) {
                drawableM.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (eVarY.v(3)) {
            this.f5397g = t1.c(eVarY.q(3, -1), this.f5397g);
            this.f5399i = true;
        }
        if (eVarY.v(2)) {
            this.f5396f = eVarY.j(2);
            this.f5398h = true;
        }
        eVarY.z();
        c();
    }

    public final void c() {
        Drawable drawable = this.f5395e;
        if (drawable != null) {
            if (this.f5398h || this.f5399i) {
                Drawable drawableS0 = s4.h.s0(drawable.mutate());
                this.f5395e = drawableS0;
                if (this.f5398h) {
                    l2.b.h(drawableS0, this.f5396f);
                }
                if (this.f5399i) {
                    l2.b.i(this.f5395e, this.f5397g);
                }
                if (this.f5395e.isStateful()) {
                    this.f5395e.setState(this.f5394d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.f5395e != null) {
            SeekBar seekBar = this.f5394d;
            int max = seekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f5395e.getIntrinsicWidth();
                int intrinsicHeight = this.f5395e.getIntrinsicHeight();
                int i9 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i10 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f5395e.setBounds(-i9, -i10, i9, i10);
                float width = ((seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(seekBar.getPaddingLeft(), seekBar.getHeight() / 2);
                for (int i11 = 0; i11 <= max; i11++) {
                    this.f5395e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
