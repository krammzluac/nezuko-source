package androidx.activity;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.p0;

/* JADX INFO: loaded from: classes.dex */
public final class h extends androidx.activity.result.h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f549i;

    public h(androidx.fragment.app.u uVar) {
        this.f549i = uVar;
    }

    @Override // androidx.activity.result.h
    public final void b(int i9, b.a aVar, Object obj) {
        Bundle bundle;
        m mVar = this.f549i;
        p0 p0VarB = aVar.b(mVar, obj);
        int i10 = 0;
        if (p0VarB != null) {
            new Handler(Looper.getMainLooper()).post(new g(this, i9, p0VarB, i10));
            return;
        }
        Intent intentA = aVar.a(mVar, obj);
        if (intentA.getExtras() != null && intentA.getExtras().getClassLoader() == null) {
            intentA.setExtrasClassLoader(mVar.getClassLoader());
        }
        if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
            String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            h2.g.d(mVar, stringArrayExtra, i9);
            return;
        }
        if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
            int i11 = h2.g.f4794b;
            h2.a.b(mVar, intentA, i9, bundle);
            return;
        }
        androidx.activity.result.k kVar = (androidx.activity.result.k) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
        try {
            IntentSender intentSender = kVar.f594s;
            Intent intent = kVar.f595t;
            int i12 = kVar.f596u;
            int i13 = kVar.f597v;
            int i14 = h2.g.f4794b;
            h2.a.c(mVar, intentSender, i9, intent, i12, i13, 0, bundle);
        } catch (IntentSender.SendIntentException e9) {
            new Handler(Looper.getMainLooper()).post(new g(this, i9, e9, 1));
        }
    }
}
