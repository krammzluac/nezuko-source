package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class pa implements ma {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b5 f3099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b5 f3100b;

    static {
        c5 c5Var = new c5(null, w4.a("com.google.android.gms.measurement"), "", "", true, false, true, false, null);
        c5Var.b("measurement.redaction.app_instance_id", true);
        c5Var.b("measurement.redaction.client_ephemeral_aiid_generation", true);
        c5Var.b("measurement.redaction.config_redacted_fields", true);
        c5Var.b("measurement.redaction.device_info", true);
        c5Var.b("measurement.redaction.e_tag", true);
        c5Var.b("measurement.redaction.enhanced_uid", true);
        c5Var.b("measurement.redaction.populate_ephemeral_app_instance_id", true);
        c5Var.b("measurement.redaction.google_signals", true);
        c5Var.b("measurement.redaction.no_aiid_in_config_request", true);
        f3099a = c5Var.b("measurement.redaction.retain_major_os_version", true);
        f3100b = c5Var.b("measurement.redaction.scion_payload_generator", true);
        c5Var.b("measurement.redaction.upload_redacted_fields", true);
        c5Var.b("measurement.redaction.upload_subdomain_override", true);
        c5Var.b("measurement.redaction.user_id", true);
    }
}
