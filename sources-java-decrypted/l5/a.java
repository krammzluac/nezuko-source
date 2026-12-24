package l5;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.imageview.ShapeableImageView;
import s5.g;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f6340a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShapeableImageView f6341b;

    public a(ShapeableImageView shapeableImageView) {
        this.f6341b = shapeableImageView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ShapeableImageView shapeableImageView = this.f6341b;
        if (shapeableImageView.D == null) {
            return;
        }
        if (shapeableImageView.C == null) {
            shapeableImageView.C = new g(shapeableImageView.D);
        }
        RectF rectF = shapeableImageView.f3394w;
        Rect rect = this.f6340a;
        rectF.round(rect);
        shapeableImageView.C.setBounds(rect);
        shapeableImageView.C.getOutline(outline);
    }
}
