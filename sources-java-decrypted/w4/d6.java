package w4;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f9751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f9752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.measurement.d1 f9753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9754h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f9755i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f9756j;

    public d6(Context context, com.google.android.gms.internal.measurement.d1 d1Var, Long l9) {
        this.f9754h = true;
        q4.a.v(context);
        Context applicationContext = context.getApplicationContext();
        q4.a.v(applicationContext);
        this.f9747a = applicationContext;
        this.f9755i = l9;
        if (d1Var != null) {
            this.f9753g = d1Var;
            this.f9748b = d1Var.f2793x;
            this.f9749c = d1Var.f2792w;
            this.f9750d = d1Var.f2791v;
            this.f9754h = d1Var.f2790u;
            this.f9752f = d1Var.f2789t;
            this.f9756j = d1Var.z;
            Bundle bundle = d1Var.f2794y;
            if (bundle != null) {
                this.f9751e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
