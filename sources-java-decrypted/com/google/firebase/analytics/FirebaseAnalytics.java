package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.google.android.gms.internal.measurement.h1;
import com.google.android.gms.internal.measurement.i1;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import q4.a;
import w4.c6;
import w4.r6;

/* JADX INFO: loaded from: classes.dex */
public final class FirebaseAnalytics {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile FirebaseAnalytics f3505b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f3506a;

    public FirebaseAnalytics(h1 h1Var) {
        a.v(h1Var);
        this.f3506a = h1Var;
    }

    @Keep
    public static FirebaseAnalytics getInstance(Context context) {
        if (f3505b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (f3505b == null) {
                        f3505b = new FirebaseAnalytics(h1.a(context, null));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f3505b;
    }

    @Keep
    public static r6 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        h1 h1VarA = h1.a(context, bundle);
        if (h1VarA == null) {
            return null;
        }
        return new b6.a(h1VarA);
    }

    @Keep
    public final String getFirebaseInstanceId() {
        try {
            return (String) c6.b(l6.a.d().c(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException e9) {
            throw new IllegalStateException(e9);
        } catch (ExecutionException e10) {
            throw new IllegalStateException(e10.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Keep
    @Deprecated
    public final void setCurrentScreen(Activity activity, String str, String str2) {
        h1 h1Var = this.f3506a;
        h1Var.getClass();
        h1Var.b(new i1(h1Var, activity, str, str2));
    }
}
