package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.fragment.app.f;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.b1;
import com.google.android.gms.internal.measurement.d1;
import com.google.android.gms.internal.measurement.fb;
import com.google.android.gms.internal.measurement.g1;
import com.google.android.gms.internal.measurement.v0;
import com.google.android.gms.internal.measurement.w0;
import com.google.android.gms.internal.measurement.x0;
import com.google.android.gms.internal.measurement.z0;
import i.g;
import j.j;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import m4.h;
import o.b;
import q4.a;
import w4.e6;
import w4.g5;
import w4.g8;
import w4.h6;
import w4.i6;
import w4.j5;
import w4.j6;
import w4.k6;
import w4.o5;
import w4.p4;
import w4.r4;
import w4.u;
import w4.v4;
import w4.v6;
import w4.w;
import w4.w6;
import w4.y;

/* JADX INFO: loaded from: classes.dex */
@DynamiteApi
public class AppMeasurementDynamiteService extends v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o5 f3252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3253b;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.f3252a = null;
        this.f3253b = new b();
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void beginAdUnitExposure(String str, long j5) {
        u();
        this.f3252a.n().x(str, j5);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.E(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void clearMeasurementEnabled(long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.v();
        e6Var.f().x(new j(e6Var, 18, (Object) null));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void endAdUnitExposure(String str, long j5) {
        u();
        this.f3252a.n().z(str, j5);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void generateEventId(w0 w0Var) {
        u();
        g8 g8Var = this.f3252a.f10052l;
        o5.h(g8Var);
        long jZ0 = g8Var.z0();
        u();
        g8 g8Var2 = this.f3252a.f10052l;
        o5.h(g8Var2);
        g8Var2.J(w0Var, jZ0);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getAppInstanceId(w0 w0Var) {
        u();
        j5 j5Var = this.f3252a.f10050j;
        o5.i(j5Var);
        j5Var.x(new g5(this, w0Var, 0));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getCachedAppInstanceId(w0 w0Var) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        v((String) e6Var.f9798g.get(), w0Var);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getConditionalUserProperties(String str, String str2, w0 w0Var) {
        u();
        j5 j5Var = this.f3252a.f10050j;
        o5.i(j5Var);
        j5Var.x(new g(this, w0Var, str, str2, 3));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getCurrentScreenClass(w0 w0Var) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        w6 w6Var = ((o5) e6Var.f7062a).f10055o;
        o5.d(w6Var);
        v6 v6Var = w6Var.f10265c;
        v(v6Var != null ? v6Var.f10246b : null, w0Var);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getCurrentScreenName(w0 w0Var) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        w6 w6Var = ((o5) e6Var.f7062a).f10055o;
        o5.d(w6Var);
        v6 v6Var = w6Var.f10265c;
        v(v6Var != null ? v6Var.f10245a : null, w0Var);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getGmpAppId(w0 w0Var) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        Object obj = e6Var.f7062a;
        o5 o5Var = (o5) obj;
        String string = o5Var.f10042b;
        if (string == null) {
            string = null;
            try {
                Context contextB = e6Var.b();
                String strB = ((o5) obj).f10059s;
                a.v(contextB);
                Resources resources = contextB.getResources();
                if (TextUtils.isEmpty(strB)) {
                    strB = h.b(contextB);
                }
                int identifier = resources.getIdentifier("google_app_id", "string", strB);
                if (identifier != 0) {
                    try {
                        string = resources.getString(identifier);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            } catch (IllegalStateException e9) {
                p4 p4Var = o5Var.f10049i;
                o5.i(p4Var);
                p4Var.f10082f.c(e9, "getGoogleAppId failed with exception");
            }
        }
        v(string, w0Var);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getMaxUserProperties(String str, w0 w0Var) {
        u();
        o5.d(this.f3252a.f10056p);
        a.r(str);
        u();
        g8 g8Var = this.f3252a.f10052l;
        o5.h(g8Var);
        g8Var.I(w0Var, 25);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getSessionId(w0 w0Var) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.f().x(new j(e6Var, 16, w0Var));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getTestFlag(w0 w0Var, int i9) {
        u();
        int i10 = 2;
        if (i9 == 0) {
            g8 g8Var = this.f3252a.f10052l;
            o5.h(g8Var);
            e6 e6Var = this.f3252a.f10056p;
            o5.d(e6Var);
            AtomicReference atomicReference = new AtomicReference();
            g8Var.O((String) e6Var.f().s(atomicReference, 15000L, "String test flag value", new h6(e6Var, atomicReference, i10)), w0Var);
            return;
        }
        int i11 = 3;
        int i12 = 1;
        if (i9 == 1) {
            g8 g8Var2 = this.f3252a.f10052l;
            o5.h(g8Var2);
            e6 e6Var2 = this.f3252a.f10056p;
            o5.d(e6Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            g8Var2.J(w0Var, ((Long) e6Var2.f().s(atomicReference2, 15000L, "long test flag value", new h6(e6Var2, atomicReference2, i11))).longValue());
            return;
        }
        int i13 = 4;
        if (i9 == 2) {
            g8 g8Var3 = this.f3252a.f10052l;
            o5.h(g8Var3);
            e6 e6Var3 = this.f3252a.f10056p;
            o5.d(e6Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            double dDoubleValue = ((Double) e6Var3.f().s(atomicReference3, 15000L, "double test flag value", new h6(e6Var3, atomicReference3, i13))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                w0Var.c(bundle);
                return;
            } catch (RemoteException e9) {
                p4 p4Var = ((o5) g8Var3.f7062a).f10049i;
                o5.i(p4Var);
                p4Var.f10085i.c(e9, "Error returning double value to wrapper");
                return;
            }
        }
        if (i9 == 3) {
            g8 g8Var4 = this.f3252a.f10052l;
            o5.h(g8Var4);
            e6 e6Var4 = this.f3252a.f10056p;
            o5.d(e6Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            g8Var4.I(w0Var, ((Integer) e6Var4.f().s(atomicReference4, 15000L, "int test flag value", new h6(e6Var4, atomicReference4, 5))).intValue());
            return;
        }
        if (i9 != 4) {
            return;
        }
        g8 g8Var5 = this.f3252a.f10052l;
        o5.h(g8Var5);
        e6 e6Var5 = this.f3252a.f10056p;
        o5.d(e6Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        g8Var5.M(w0Var, ((Boolean) e6Var5.f().s(atomicReference5, 15000L, "boolean test flag value", new h6(e6Var5, atomicReference5, i12))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void getUserProperties(String str, String str2, boolean z, w0 w0Var) {
        u();
        j5 j5Var = this.f3252a.f10050j;
        o5.i(j5Var);
        j5Var.x(new f(this, w0Var, str, str2, z));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void initForTests(Map map) {
        u();
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void initialize(r4.a aVar, d1 d1Var, long j5) {
        o5 o5Var = this.f3252a;
        if (o5Var == null) {
            Context context = (Context) r4.b.v(aVar);
            a.v(context);
            this.f3252a = o5.c(context, d1Var, Long.valueOf(j5));
        } else {
            p4 p4Var = o5Var.f10049i;
            o5.i(p4Var);
            p4Var.f10085i.d("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void isDataCollectionEnabled(w0 w0Var) {
        u();
        j5 j5Var = this.f3252a.f10050j;
        o5.i(j5Var);
        j5Var.x(new g5(this, w0Var, 1));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z8, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.F(str, str2, bundle, z, z8, j5);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void logEventAndBundle(String str, String str2, Bundle bundle, w0 w0Var, long j5) {
        u();
        a.r(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        w wVar = new w(str2, new u(bundle), "app", j5);
        j5 j5Var = this.f3252a.f10050j;
        o5.i(j5Var);
        j5Var.x(new g(this, w0Var, wVar, str, 2));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void logHealthData(int i9, String str, r4.a aVar, r4.a aVar2, r4.a aVar3) {
        u();
        Object objV = aVar == null ? null : r4.b.v(aVar);
        Object objV2 = aVar2 == null ? null : r4.b.v(aVar2);
        Object objV3 = aVar3 != null ? r4.b.v(aVar3) : null;
        p4 p4Var = this.f3252a.f10049i;
        o5.i(p4Var);
        p4Var.v(i9, true, false, str, objV, objV2, objV3);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void onActivityCreated(r4.a aVar, Bundle bundle, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        g1 g1Var = e6Var.f9794c;
        if (g1Var != null) {
            e6 e6Var2 = this.f3252a.f10056p;
            o5.d(e6Var2);
            e6Var2.Q();
            g1Var.onActivityCreated((Activity) r4.b.v(aVar), bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void onActivityDestroyed(r4.a aVar, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        g1 g1Var = e6Var.f9794c;
        if (g1Var != null) {
            e6 e6Var2 = this.f3252a.f10056p;
            o5.d(e6Var2);
            e6Var2.Q();
            g1Var.onActivityDestroyed((Activity) r4.b.v(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void onActivityPaused(r4.a aVar, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        g1 g1Var = e6Var.f9794c;
        if (g1Var != null) {
            e6 e6Var2 = this.f3252a.f10056p;
            o5.d(e6Var2);
            e6Var2.Q();
            g1Var.onActivityPaused((Activity) r4.b.v(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void onActivityResumed(r4.a aVar, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        g1 g1Var = e6Var.f9794c;
        if (g1Var != null) {
            e6 e6Var2 = this.f3252a.f10056p;
            o5.d(e6Var2);
            e6Var2.Q();
            g1Var.onActivityResumed((Activity) r4.b.v(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void onActivitySaveInstanceState(r4.a aVar, w0 w0Var, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        g1 g1Var = e6Var.f9794c;
        Bundle bundle = new Bundle();
        if (g1Var != null) {
            e6 e6Var2 = this.f3252a.f10056p;
            o5.d(e6Var2);
            e6Var2.Q();
            g1Var.onActivitySaveInstanceState((Activity) r4.b.v(aVar), bundle);
        }
        try {
            w0Var.c(bundle);
        } catch (RemoteException e9) {
            p4 p4Var = this.f3252a.f10049i;
            o5.i(p4Var);
            p4Var.f10085i.c(e9, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void onActivityStarted(r4.a aVar, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        g1 g1Var = e6Var.f9794c;
        if (g1Var != null) {
            e6 e6Var2 = this.f3252a.f10056p;
            o5.d(e6Var2);
            e6Var2.Q();
            g1Var.onActivityStarted((Activity) r4.b.v(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void onActivityStopped(r4.a aVar, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        g1 g1Var = e6Var.f9794c;
        if (g1Var != null) {
            e6 e6Var2 = this.f3252a.f10056p;
            o5.d(e6Var2);
            e6Var2.Q();
            g1Var.onActivityStopped((Activity) r4.b.v(aVar));
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void performAction(Bundle bundle, w0 w0Var, long j5) {
        u();
        w0Var.c(null);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void registerOnMeasurementEventListener(x0 x0Var) {
        w4.a aVar;
        u();
        synchronized (this.f3253b) {
            try {
                b bVar = this.f3253b;
                z0 z0Var = (z0) x0Var;
                Parcel parcelW = z0Var.w(z0Var.t(), 2);
                int i9 = parcelW.readInt();
                parcelW.recycle();
                aVar = (w4.a) bVar.getOrDefault(Integer.valueOf(i9), null);
                if (aVar == null) {
                    aVar = new w4.a(this, z0Var);
                    b bVar2 = this.f3253b;
                    Parcel parcelW2 = z0Var.w(z0Var.t(), 2);
                    int i10 = parcelW2.readInt();
                    parcelW2.recycle();
                    bVar2.put(Integer.valueOf(i10), aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.v();
        if (e6Var.f9796e.add(aVar)) {
            return;
        }
        e6Var.e().f10085i.d("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void resetAnalyticsData(long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.C(null);
        e6Var.f().x(new k6(e6Var, j5, 1));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setConditionalUserProperty(Bundle bundle, long j5) {
        u();
        if (bundle == null) {
            p4 p4Var = this.f3252a.f10049i;
            o5.i(p4Var);
            p4Var.f10082f.d("Conditional user property must not be null");
        } else {
            e6 e6Var = this.f3252a.f10056p;
            o5.d(e6Var);
            e6Var.A(bundle, j5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setConsent(Bundle bundle, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.f().y(new i6(e6Var, bundle, j5));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setConsentThirdParty(Bundle bundle, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.z(bundle, -20, j5);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setCurrentScreen(r4.a aVar, String str, String str2, long j5) {
        r4 r4Var;
        Integer numValueOf;
        String str3;
        r4 r4Var2;
        String str4;
        u();
        w6 w6Var = this.f3252a.f10055o;
        o5.d(w6Var);
        Activity activity = (Activity) r4.b.v(aVar);
        if (w6Var.k().D()) {
            v6 v6Var = w6Var.f10265c;
            if (v6Var == null) {
                r4Var2 = w6Var.e().f10087k;
                str4 = "setCurrentScreen cannot be called while no activity active";
            } else if (w6Var.f10268f.get(activity) == null) {
                r4Var2 = w6Var.e().f10087k;
                str4 = "setCurrentScreen must be called with an activity in the activity lifecycle";
            } else {
                if (str2 == null) {
                    str2 = w6Var.y(activity.getClass());
                }
                boolean zEquals = Objects.equals(v6Var.f10246b, str2);
                boolean zEquals2 = Objects.equals(v6Var.f10245a, str);
                if (!zEquals || !zEquals2) {
                    if (str != null && (str.length() <= 0 || str.length() > w6Var.k().q(null, false))) {
                        r4Var = w6Var.e().f10087k;
                        numValueOf = Integer.valueOf(str.length());
                        str3 = "Invalid screen name length in setCurrentScreen. Length";
                    } else {
                        if (str2 == null || (str2.length() > 0 && str2.length() <= w6Var.k().q(null, false))) {
                            w6Var.e().f10090n.b(str == null ? "null" : str, str2, "Setting current screen to name, class");
                            v6 v6Var2 = new v6(str, str2, w6Var.n().z0());
                            w6Var.f10268f.put(activity, v6Var2);
                            w6Var.B(activity, v6Var2, true);
                            return;
                        }
                        r4Var = w6Var.e().f10087k;
                        numValueOf = Integer.valueOf(str2.length());
                        str3 = "Invalid class name length in setCurrentScreen. Length";
                    }
                    r4Var.c(numValueOf, str3);
                    return;
                }
                r4Var2 = w6Var.e().f10087k;
                str4 = "setCurrentScreen cannot be called with the same class and name";
            }
        } else {
            r4Var2 = w6Var.e().f10087k;
            str4 = "setCurrentScreen cannot be called while screen reporting is disabled.";
        }
        r4Var2.d(str4);
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setDataCollectionEnabled(boolean z) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.v();
        e6Var.f().x(new v4(e6Var, z, 1));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setDefaultEventParameters(Bundle bundle) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.f().x(new j6(e6Var, bundle == null ? null : new Bundle(bundle), 0));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setEventInterceptor(x0 x0Var) {
        u();
        com.google.android.gms.internal.measurement.r4 r4Var = new com.google.android.gms.internal.measurement.r4(this, x0Var, 11);
        j5 j5Var = this.f3252a.f10050j;
        o5.i(j5Var);
        if (!j5Var.z()) {
            j5 j5Var2 = this.f3252a.f10050j;
            o5.i(j5Var2);
            j5Var2.x(new j(this, 19, r4Var));
            return;
        }
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.o();
        e6Var.v();
        com.google.android.gms.internal.measurement.r4 r4Var2 = e6Var.f9795d;
        if (r4Var != r4Var2) {
            a.x("EventInterceptor already set.", r4Var2 == null);
        }
        e6Var.f9795d = r4Var;
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setInstanceIdProvider(b1 b1Var) {
        u();
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setMeasurementEnabled(boolean z, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        Boolean boolValueOf = Boolean.valueOf(z);
        e6Var.v();
        e6Var.f().x(new j(e6Var, 18, boolValueOf));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setMinimumSessionDuration(long j5) {
        u();
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setSessionTimeoutDuration(long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.f().x(new k6(e6Var, j5, 0));
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setSgtmDebugInfo(Intent intent) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        fb.a();
        if (e6Var.k().A(null, y.f10350u0)) {
            Uri data = intent.getData();
            if (data == null) {
                e6Var.e().f10088l.d("Activity intent has no data. Preview Mode was not enabled.");
                return;
            }
            String queryParameter = data.getQueryParameter("sgtm_debug_enable");
            if (queryParameter == null || !queryParameter.equals("1")) {
                e6Var.e().f10088l.d("Preview Mode was not enabled.");
                e6Var.k().f9820c = null;
                return;
            }
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            e6Var.e().f10088l.c(queryParameter2, "Preview Mode was enabled. Using the sgtmPreviewKey: ");
            e6Var.k().f9820c = queryParameter2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setUserId(String str, long j5) {
        u();
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        if (str == null || !TextUtils.isEmpty(str)) {
            e6Var.f().x(new j(e6Var, str, 15));
            e6Var.H(null, "_id", str, true, j5);
        } else {
            p4 p4Var = ((o5) e6Var.f7062a).f10049i;
            o5.i(p4Var);
            p4Var.f10085i.d("User ID must be non-empty or null");
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void setUserProperty(String str, String str2, r4.a aVar, boolean z, long j5) {
        u();
        Object objV = r4.b.v(aVar);
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.H(str, str2, objV, z, j5);
    }

    public final void u() {
        if (this.f3252a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.s0
    public void unregisterOnMeasurementEventListener(x0 x0Var) {
        z0 z0Var;
        w4.a aVar;
        u();
        synchronized (this.f3253b) {
            b bVar = this.f3253b;
            z0Var = (z0) x0Var;
            Parcel parcelW = z0Var.w(z0Var.t(), 2);
            int i9 = parcelW.readInt();
            parcelW.recycle();
            aVar = (w4.a) bVar.remove(Integer.valueOf(i9));
        }
        if (aVar == null) {
            aVar = new w4.a(this, z0Var);
        }
        e6 e6Var = this.f3252a.f10056p;
        o5.d(e6Var);
        e6Var.v();
        if (e6Var.f9796e.remove(aVar)) {
            return;
        }
        e6Var.e().f10085i.d("OnEventListener had not been registered");
    }

    public final void v(String str, w0 w0Var) {
        u();
        g8 g8Var = this.f3252a.f10052l;
        o5.h(g8Var);
        g8Var.O(str, w0Var);
    }
}
