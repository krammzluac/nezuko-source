package k5;

import android.content.Context;
import com.nezukosamp.game.R;
import v4.d;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6123f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f6128e;

    public a(Context context) {
        boolean zG0 = d.g0(context, R.attr.elevationOverlayEnabled, false);
        int iZ = i8.d.z(context, R.attr.elevationOverlayColor, 0);
        int iZ2 = i8.d.z(context, R.attr.elevationOverlayAccentColor, 0);
        int iZ3 = i8.d.z(context, R.attr.colorSurface, 0);
        float f9 = context.getResources().getDisplayMetrics().density;
        this.f6124a = zG0;
        this.f6125b = iZ;
        this.f6126c = iZ2;
        this.f6127d = iZ3;
        this.f6128e = f9;
    }
}
