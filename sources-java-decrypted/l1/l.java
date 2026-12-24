package l1;

import android.graphics.text.LineBreakConfig;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final boolean a(StaticLayout staticLayout) {
        v4.d.m(staticLayout, "layout");
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i9, int i10) {
        v4.d.m(builder, "builder");
        LineBreakConfig lineBreakConfigBuild = androidx.activity.n.a().setLineBreakStyle(i9).setLineBreakWordStyle(i10).build();
        v4.d.l(lineBreakConfigBuild, "Builder()\n              …\n                .build()");
        builder.setLineBreakConfig(lineBreakConfigBuild);
    }
}
