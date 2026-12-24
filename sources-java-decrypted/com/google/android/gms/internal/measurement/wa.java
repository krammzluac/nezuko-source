package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class wa implements xa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b5 f3201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b5 f3202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b5 f3203c;

    static {
        c5 c5Var = new c5(null, w4.a("com.google.android.gms.measurement"), "", "", true, false, true, false, null);
        f3201a = c5Var.b("measurement.collection.enable_session_stitching_token.client.dev", true);
        f3202b = c5Var.b("measurement.collection.enable_session_stitching_token.first_open_fix", true);
        f3203c = c5Var.b("measurement.session_stitching_token_enabled", false);
        c5Var.b("measurement.link_sst_to_sid", true);
    }
}
