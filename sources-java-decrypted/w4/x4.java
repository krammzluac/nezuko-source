package w4;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Pair;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class x4 extends w5 {
    public static final Pair A = new Pair("", 0L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f10280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f10282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z4 f10283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a5 f10284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0.a0 f10285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f10286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a5 f10289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y4 f10290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a0.a0 f10291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final h.h f10292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final y4 f10293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final a5 f10294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a5 f10295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f10296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final y4 f10297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final y4 f10298u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a5 f10299v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a0.a0 f10300w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a0.a0 f10301x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final a5 f10302y;
    public final h.h z;

    public x4(o5 o5Var) {
        super(o5Var);
        this.f10281d = new Object();
        this.f10289l = new a5(this, "session_timeout", 1800000L);
        this.f10290m = new y4(this, "start_new_session", true);
        this.f10294q = new a5(this, "last_pause_time", 0L);
        this.f10295r = new a5(this, "session_id", 0L);
        this.f10291n = new a0.a0(this, "non_personalized_ads");
        this.f10292o = new h.h(this, "last_received_uri_timestamps_by_source");
        this.f10293p = new y4(this, "allow_remote_dynamite", false);
        this.f10284g = new a5(this, "first_open_time", 0L);
        q4.a.r("app_install_time");
        this.f10285h = new a0.a0(this, "app_instance_id");
        this.f10297t = new y4(this, "app_backgrounded", false);
        this.f10298u = new y4(this, "deep_link_retrieval_complete", false);
        this.f10299v = new a5(this, "deep_link_retrieval_attempts", 0L);
        this.f10300w = new a0.a0(this, "firebase_feature_rollouts");
        this.f10301x = new a0.a0(this, "deferred_attribution_cache");
        this.f10302y = new a5(this, "deferred_attribution_cache_timestamp", 0L);
        this.z = new h.h(this, "default_event_parameters");
    }

    @Override // w4.w5
    public final boolean r() {
        return true;
    }

    public final boolean s(int i9) {
        return a6.h(i9, x().getInt("consent_source", 100));
    }

    public final boolean t(long j5) {
        return j5 - this.f10289l.a() > this.f10294q.a();
    }

    public final void u() {
        SharedPreferences sharedPreferences = b().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f10280c = sharedPreferences;
        boolean z = sharedPreferences.getBoolean("has_been_opened", false);
        this.f10296s = z;
        if (!z) {
            SharedPreferences.Editor editorEdit = this.f10280c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.f10283f = new z4(this, Math.max(0L, ((Long) y.f10315d.a(null)).longValue()));
    }

    public final void v(boolean z) {
        o();
        p4 p4VarE = e();
        p4VarE.f10090n.c(Boolean.valueOf(z), "App measurement setting deferred collection");
        SharedPreferences.Editor editorEdit = x().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z);
        editorEdit.apply();
    }

    public final SharedPreferences w() {
        o();
        p();
        if (this.f10282e == null) {
            synchronized (this.f10281d) {
                try {
                    if (this.f10282e == null) {
                        String str = b().getPackageName() + "_preferences";
                        e().f10090n.c(str, "Default prefs file");
                        this.f10282e = b().getSharedPreferences(str, 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f10282e;
    }

    public final SharedPreferences x() {
        o();
        p();
        q4.a.v(this.f10280c);
        return this.f10280c;
    }

    public final SparseArray y() {
        Bundle bundleS = this.f10292o.s();
        if (bundleS == null) {
            return new SparseArray();
        }
        int[] intArray = bundleS.getIntArray("uriSources");
        long[] longArray = bundleS.getLongArray("uriTimestamps");
        if (intArray == null || longArray == null) {
            return new SparseArray();
        }
        if (intArray.length != longArray.length) {
            e().f10082f.d("Trigger URI source and timestamp array lengths do not match");
            return new SparseArray();
        }
        SparseArray sparseArray = new SparseArray();
        for (int i9 = 0; i9 < intArray.length; i9++) {
            sparseArray.put(intArray[i9], Long.valueOf(longArray[i9]));
        }
        return sparseArray;
    }

    public final a6 z() {
        o();
        return a6.f(x().getInt("consent_source", 100), x().getString("consent_settings", "G1"));
    }
}
