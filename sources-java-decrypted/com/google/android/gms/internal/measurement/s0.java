package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface s0 extends IInterface {
    void beginAdUnitExposure(String str, long j5);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j5);

    void endAdUnitExposure(String str, long j5);

    void generateEventId(w0 w0Var);

    void getAppInstanceId(w0 w0Var);

    void getCachedAppInstanceId(w0 w0Var);

    void getConditionalUserProperties(String str, String str2, w0 w0Var);

    void getCurrentScreenClass(w0 w0Var);

    void getCurrentScreenName(w0 w0Var);

    void getGmpAppId(w0 w0Var);

    void getMaxUserProperties(String str, w0 w0Var);

    void getSessionId(w0 w0Var);

    void getTestFlag(w0 w0Var, int i9);

    void getUserProperties(String str, String str2, boolean z, w0 w0Var);

    void initForTests(Map map);

    void initialize(r4.a aVar, d1 d1Var, long j5);

    void isDataCollectionEnabled(w0 w0Var);

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z8, long j5);

    void logEventAndBundle(String str, String str2, Bundle bundle, w0 w0Var, long j5);

    void logHealthData(int i9, String str, r4.a aVar, r4.a aVar2, r4.a aVar3);

    void onActivityCreated(r4.a aVar, Bundle bundle, long j5);

    void onActivityDestroyed(r4.a aVar, long j5);

    void onActivityPaused(r4.a aVar, long j5);

    void onActivityResumed(r4.a aVar, long j5);

    void onActivitySaveInstanceState(r4.a aVar, w0 w0Var, long j5);

    void onActivityStarted(r4.a aVar, long j5);

    void onActivityStopped(r4.a aVar, long j5);

    void performAction(Bundle bundle, w0 w0Var, long j5);

    void registerOnMeasurementEventListener(x0 x0Var);

    void resetAnalyticsData(long j5);

    void setConditionalUserProperty(Bundle bundle, long j5);

    void setConsent(Bundle bundle, long j5);

    void setConsentThirdParty(Bundle bundle, long j5);

    void setCurrentScreen(r4.a aVar, String str, String str2, long j5);

    void setDataCollectionEnabled(boolean z);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(x0 x0Var);

    void setInstanceIdProvider(b1 b1Var);

    void setMeasurementEnabled(boolean z, long j5);

    void setMinimumSessionDuration(long j5);

    void setSessionTimeoutDuration(long j5);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j5);

    void setUserProperty(String str, String str2, r4.a aVar, boolean z, long j5);

    void unregisterOnMeasurementEventListener(x0 x0Var);
}
