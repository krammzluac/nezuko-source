package n1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import l1.r;
import l1.t;

/* JADX INFO: loaded from: classes.dex */
public final class c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i9, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14, int i15, boolean z, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i14)) != layout.getLineCount() - 1) {
            return;
        }
        r rVar = t.f6317a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fE = s4.h.E(layout, lineForOffset, paint) + s4.h.D(layout, lineForOffset, paint);
            if (fE == 0.0f) {
                return;
            }
            v4.d.j(canvas);
            canvas.translate(fE, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        return 0;
    }
}
