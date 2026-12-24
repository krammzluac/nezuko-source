package j;

import android.text.StaticLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class k1 extends j1 {
    @Override // j.j1, j.l1
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // j.l1
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
