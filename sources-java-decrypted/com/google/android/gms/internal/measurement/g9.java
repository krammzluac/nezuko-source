package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class g9 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b5 f2902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b5 f2903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b5 f2904c;

    static {
        c5 c5Var = new c5(null, w4.a("com.google.android.gms.measurement"), "", "", true, false, true, false, null);
        c5Var.b("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f2902a = c5Var.b("measurement.audience.refresh_event_count_filters_timestamp", false);
        f2903b = c5Var.b("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f2904c = c5Var.b("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }
}
