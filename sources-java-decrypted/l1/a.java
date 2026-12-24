package l1;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final BoringLayout a(CharSequence charSequence, TextPaint textPaint, int i9, Layout.Alignment alignment, float f9, float f10, BoringLayout.Metrics metrics, boolean z, boolean z8, TextUtils.TruncateAt truncateAt, int i10) {
        v4.d.m(charSequence, "text");
        v4.d.m(textPaint, "paint");
        v4.d.m(alignment, "alignment");
        v4.d.m(metrics, "metrics");
        return androidx.activity.n.e(charSequence, textPaint, i9, alignment, f9, f10, metrics, z, truncateAt, i10, z8);
    }

    public static final BoringLayout.Metrics b(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        v4.d.m(charSequence, "text");
        v4.d.m(textPaint, "paint");
        v4.d.m(textDirectionHeuristic, "textDir");
        return BoringLayout.isBoring(charSequence, textPaint, textDirectionHeuristic, true, null);
    }
}
