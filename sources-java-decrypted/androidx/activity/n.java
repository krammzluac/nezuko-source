package androidx.activity;

import android.graphics.text.LineBreakConfig;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class n {
    public static /* synthetic */ LineBreakConfig.Builder a() {
        return new LineBreakConfig.Builder();
    }

    public static /* synthetic */ BoringLayout e(CharSequence charSequence, TextPaint textPaint, int i9, Layout.Alignment alignment, float f9, float f10, BoringLayout.Metrics metrics, boolean z, TextUtils.TruncateAt truncateAt, int i10, boolean z8) {
        return new BoringLayout(charSequence, textPaint, i9, alignment, f9, f10, metrics, z, truncateAt, i10, z8);
    }
}
