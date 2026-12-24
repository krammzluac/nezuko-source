package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Uri f2774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2778f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2779g;

    public c5(String str, Uri uri, String str2, String str3, boolean z, boolean z8, boolean z9, boolean z10, x5.b bVar) {
        this.f2773a = str;
        this.f2774b = uri;
        this.f2775c = str2;
        this.f2776d = str3;
        this.f2777e = z;
        this.f2778f = z8;
        this.f2779g = z10;
    }

    public final z4 a(String str, long j5) {
        Long lValueOf = Long.valueOf(j5);
        Object obj = v4.f3173g;
        return new z4(this, str, lValueOf);
    }

    public final b5 b(String str, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Object obj = v4.f3173g;
        return new b5(this, str, boolValueOf);
    }

    public final d5 c(String str, String str2) {
        Object obj = v4.f3173g;
        return new d5(this, str, str2);
    }
}
