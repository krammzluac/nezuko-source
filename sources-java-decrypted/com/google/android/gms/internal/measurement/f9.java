package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class f9 implements c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b5 f2886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b5 f2887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b5 f2888c;

    static {
        c5 c5Var = new c5(null, w4.a("com.google.android.gms.measurement"), "", "", true, false, true, false, null);
        c5Var.b("measurement.client.ad_id_consent_fix", true);
        f2886a = c5Var.b("measurement.service.consent.aiid_reset_fix", true);
        f2887b = c5Var.b("measurement.service.consent.app_start_fix", true);
        f2888c = c5Var.b("measurement.service.consent.pfo_on_fx", true);
    }
}
