package androidx.compose.ui.platform;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes.dex */
public final class i2 extends ViewOutlineProvider {
    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        v4.d.m(view, "view");
        v4.d.m(outline, "outline");
        Outline outlineB = ((k2) view).f1031w.b();
        v4.d.j(outlineB);
        outline.set(outlineB);
    }
}
