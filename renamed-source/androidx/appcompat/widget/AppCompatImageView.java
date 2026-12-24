// [reconstructed] Original obfuscated name: j.c0
// [reconstructed] Recovered name: androidx.appcompat.widget.AppCompatImageView (confidence: Tinggi)
// [reconstructed] Evidence: `getSupportImageTintList/Mode`, `getSupportBackgroundTintList`; tipe star_1..star_6 WantedLevel
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final r f5296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final b0 f5297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5298u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        s3.a(context);
        this.f5298u = false;
        r3.a(this, getContext());
        r rVar = new r(this);
        this.f5296s = rVar;
        rVar.e(attributeSet, i9);
        b0 b0Var = new b0(this);
        this.f5297t = b0Var;
        b0Var.c(attributeSet, i9);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        r rVar = this.f5296s;
        if (rVar != null) {
            rVar.a();
        }
        b0 b0Var = this.f5297t;
        if (b0Var != null) {
            b0Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        r rVar = this.f5296s;
        if (rVar != null) {
            return rVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        r rVar = this.f5296s;
        if (rVar != null) {
            return rVar.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        t3 t3Var;
        b0 b0Var = this.f5297t;
        if (b0Var == null || (t3Var = (t3) b0Var.f5287u) == null) {
            return null;
        }
        return (ColorStateList) t3Var.f5505c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        t3 t3Var;
        b0 b0Var = this.f5297t;
        if (b0Var == null || (t3Var = (t3) b0Var.f5287u) == null) {
            return null;
        }
        return (PorterDuff.Mode) t3Var.f5506d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return ((((ImageView) this.f5297t.f5286t).getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        supeandroidx.compose.foundation.BorderStrokeetBackgroundDrawable(drawable);
        r rVar = this.f5296s;
        if (rVar != null) {
            rVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        supeandroidx.compose.foundation.BorderStrokeetBackgroundResource(i9);
        r rVar = this.f5296s;
        if (rVar != null) {
            rVar.g(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        supeandroidx.compose.foundation.BorderStrokeetImageBitmap(bitmap);
        b0 b0Var = this.f5297t;
        if (b0Var != null) {
            b0Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        b0 b0Var = this.f5297t;
        if (b0Var != null && drawable != null && !this.f5298u) {
            b0Var.f5285s = drawable.getLevel();
        }
        supeandroidx.compose.foundation.BorderStrokeetImageDrawable(drawable);
        if (b0Var != null) {
            b0Var.a();
            if (this.f5298u) {
                return;
            }
            ImageView imageView = (ImageView) b0Var.f5286t;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(b0Var.f5285s);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i9) {
        supeandroidx.compose.foundation.BorderStrokeetImageLevel(i9);
        this.f5298u = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i9) {
        b0 b0Var = this.f5297t;
        if (b0Var != null) {
            b0Var.d(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        supeandroidx.compose.foundation.BorderStrokeetImageURI(uri);
        b0 b0Var = this.f5297t;
        if (b0Var != null) {
            b0Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        r rVar = this.f5296s;
        if (rVar != null) {
            rVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        r rVar = this.f5296s;
        if (rVar != null) {
            rVar.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        b0 b0Var = this.f5297t;
        if (b0Var != null) {
            if (((t3) b0Var.f5287u) == null) {
                b0Var.f5287u = new t3();
            }
            t3 t3Var = (t3) b0Var.f5287u;
            t3Var.f5505c = colorStateList;
            t3Var.f5504b = true;
            b0Var.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        b0 b0Var = this.f5297t;
        if (b0Var != null) {
            if (((t3) b0Var.f5287u) == null) {
                b0Var.f5287u = new t3();
            }
            t3 t3Var = (t3) b0Var.f5287u;
            t3Var.f5506d = mode;
            t3Var.f5503a = true;
            b0Var.a();
        }
    }
}
