package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends f1 {
    public final /* synthetic */ h1 A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ String f2805w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ String f2806x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Context f2807y;
    public final /* synthetic */ Bundle z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h1 h1Var, Context context, Bundle bundle) {
        super(h1Var, true);
        this.f2807y = context;
        this.z = bundle;
        this.A = h1Var;
    }

    @Override // com.google.android.gms.internal.measurement.f1
    public final void a() {
        boolean z;
        String str;
        String str2;
        String str3;
        try {
            h1 h1Var = this.A;
            String str4 = this.f2805w;
            String str5 = this.f2806x;
            h1Var.getClass();
            if (str5 != null && str4 != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, h1.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    z = true;
                }
            }
            z = false;
            s0 s0VarAsInterface = null;
            if (z) {
                str3 = this.f2806x;
                str2 = this.f2805w;
                str = this.A.f2910a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            q4.a.v(this.f2807y);
            h1 h1Var2 = this.A;
            Context context = this.f2807y;
            h1Var2.getClass();
            try {
                s0VarAsInterface = v0.asInterface(s4.f.c(context, s4.f.f8474b, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (s4.b e9) {
                h1Var2.c(e9, true, false);
            }
            h1Var2.f2916g = s0VarAsInterface;
            if (this.A.f2916g == null) {
                Log.w(this.A.f2910a, "Failed to connect to measurement client.");
                return;
            }
            int iA = s4.f.a(this.f2807y, ModuleDescriptor.MODULE_ID);
            int iD = s4.f.d(this.f2807y, ModuleDescriptor.MODULE_ID, false);
            d1 d1Var = new d1(87000L, Math.max(iA, iD), iD < iA, str, str2, str3, this.z, m4.h.b(this.f2807y));
            s0 s0Var = this.A.f2916g;
            q4.a.v(s0Var);
            s0Var.initialize(new r4.b(this.f2807y), d1Var, this.f2868s);
        } catch (Exception e10) {
            this.A.c(e10, true, false);
        }
    }
}
