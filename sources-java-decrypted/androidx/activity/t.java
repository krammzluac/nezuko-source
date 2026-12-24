package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f599a = new t();

    public final OnBackInvokedCallback a(final i7.a aVar) {
        v4.d.m(aVar, "onBackInvoked");
        return new OnBackInvokedCallback() { // from class: androidx.activity.s
            @Override // android.window.OnBackInvokedCallback
            public final void onBackInvoked() {
                i7.a aVar2 = aVar;
                v4.d.m(aVar2, "$onBackInvoked");
                aVar2.invoke();
            }
        };
    }

    public final void b(Object obj, int i9, Object obj2) {
        v4.d.m(obj, "dispatcher");
        v4.d.m(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(i9, (OnBackInvokedCallback) obj2);
    }

    public final void c(Object obj, Object obj2) {
        v4.d.m(obj, "dispatcher");
        v4.d.m(obj2, "callback");
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
    }
}
