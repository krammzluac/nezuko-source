package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import d2.d;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {
    public Guideline(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i9, int i10) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i9) {
        d dVar = (d) getLayoutParams();
        dVar.f3828a = i9;
        setLayoutParams(dVar);
    }

    public void setGuidelineEnd(int i9) {
        d dVar = (d) getLayoutParams();
        dVar.f3830b = i9;
        setLayoutParams(dVar);
    }

    public void setGuidelinePercent(float f9) {
        d dVar = (d) getLayoutParams();
        dVar.f3832c = f9;
        setLayoutParams(dVar);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
