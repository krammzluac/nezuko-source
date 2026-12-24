package j;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.nezukosamp.game.R;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends SeekBar {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final l0 f5379s;

    public k0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        r3.a(this, getContext());
        l0 l0Var = new l0(this);
        this.f5379s = l0Var;
        l0Var.a(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        l0 l0Var = this.f5379s;
        Drawable drawable = l0Var.f5395e;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        SeekBar seekBar = l0Var.f5394d;
        if (drawable.setState(seekBar.getDrawableState())) {
            seekBar.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f5379s.f5395e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f5379s.d(canvas);
    }
}
