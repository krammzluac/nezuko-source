package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e5 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2810b;

    public /* synthetic */ e5(int i9, Object obj) {
        this.f2809a = i9;
        this.f2810b = obj;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        switch (this.f2809a) {
            case 0:
                f5 f5Var = (f5) this.f2810b;
                synchronized (f5Var.f2878v) {
                    f5Var.f2879w = null;
                    f5Var.f2876t.run();
                    break;
                }
                synchronized (f5Var) {
                    try {
                        Iterator it = f5Var.f2880x.iterator();
                        if (it.hasNext()) {
                            a2.a.v(it.next());
                            throw null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                w4.e6 e6Var = (w4.e6) this.f2810b;
                e6Var.getClass();
                if ("IABTCF_TCString".equals(str)) {
                    e6Var.e().f10090n.d("IABTCF_TCString change picked up in listener.");
                    w4.m6 m6Var = e6Var.f9809r;
                    q4.a.v(m6Var);
                    m6Var.b(500L);
                    return;
                }
                return;
        }
    }
}
