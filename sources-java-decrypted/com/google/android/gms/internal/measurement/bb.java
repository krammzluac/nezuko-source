package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class bb implements ya {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b5 f2768a;

    static {
        c5 c5Var = new c5(null, w4.a("com.google.android.gms.measurement"), "", "", true, false, true, false, null);
        c5Var.b("measurement.client.sessions.background_sessions_enabled", true);
        f2768a = c5Var.b("measurement.client.sessions.enable_fix_background_engagement", false);
        c5Var.b("measurement.client.sessions.immediate_start_enabled_foreground", true);
        c5Var.b("measurement.client.sessions.remove_expired_session_properties_enabled", true);
        c5Var.b("measurement.client.sessions.session_id_enabled", true);
        c5Var.a("measurement.id.client.sessions.enable_fix_background_engagement", 0L);
    }
}
