package f5;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.o0;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.nezukosamp.game.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f4360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f4361b;

    public a() {
        Paint paint = new Paint();
        this.f4360a = paint;
        this.f4361b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // androidx.recyclerview.widget.o0
    public final void c(Canvas canvas, RecyclerView recyclerView) {
        Paint paint = this.f4360a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
        for (b bVar : this.f4361b) {
            bVar.getClass();
            paint.setColor(k2.a.b(0.0f, -65281, -16776961));
            bVar.getClass();
            float fE = ((CarouselLayoutManager) recyclerView.getLayoutManager()).E();
            bVar.getClass();
            CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) recyclerView.getLayoutManager();
            canvas.drawLine(0.0f, fE, 0.0f, carouselLayoutManager.f1899o - carouselLayoutManager.B(), paint);
        }
    }
}
