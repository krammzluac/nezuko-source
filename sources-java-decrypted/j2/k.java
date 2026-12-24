package j2;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f5641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Configuration f5642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5643c;

    public k(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.f5641a = colorStateList;
        this.f5642b = configuration;
        this.f5643c = theme == null ? 0 : theme.hashCode();
    }
}
