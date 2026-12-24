package l1;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f6275a;

    static {
        f6275a = Build.VERSION.SDK_INT >= 23 ? new i() : new n();
    }

    public static StaticLayout a(CharSequence charSequence, int i9, int i10, s1.d dVar, int i11, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i12, TextUtils.TruncateAt truncateAt, int i13, float f9, float f10, int i14, boolean z, boolean z8, int i15, int i16, int i17, int i18, int[] iArr, int[] iArr2) {
        v4.d.m(charSequence, "text");
        v4.d.m(dVar, "paint");
        v4.d.m(textDirectionHeuristic, "textDir");
        v4.d.m(alignment, "alignment");
        return f6275a.b(new p(charSequence, i9, i10, dVar, i11, textDirectionHeuristic, alignment, i12, truncateAt, i13, f9, f10, i14, z, z8, i15, i16, i17, i18, iArr, iArr2));
    }
}
