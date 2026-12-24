package w4;

import android.content.SharedPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f10412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f10413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f10414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x5 f10415e;

    public z4(x4 x4Var, long j5) {
        this.f10415e = x4Var;
        q4.a.r("health_monitor");
        q4.a.o(j5 > 0);
        this.f10412b = "health_monitor:start";
        this.f10413c = "health_monitor:count";
        this.f10414d = "health_monitor:value";
        this.f10411a = j5;
    }

    public final void a(com.google.android.gms.internal.measurement.p3 p3Var) {
        this.f10412b = p3Var;
    }

    public final boolean b(long j5, com.google.android.gms.internal.measurement.g3 g3Var) {
        if (((List) this.f10414d) == null) {
            this.f10414d = new ArrayList();
        }
        if (((List) this.f10413c) == null) {
            this.f10413c = new ArrayList();
        }
        if (!((List) this.f10414d).isEmpty() && ((((com.google.android.gms.internal.measurement.g3) ((List) this.f10414d).get(0)).D() / 1000) / 60) / 60 != ((g3Var.D() / 1000) / 60) / 60) {
            return false;
        }
        long jA = this.f10411a + ((long) g3Var.a(null));
        y7 y7Var = (y7) this.f10415e;
        y7Var.Q();
        if (jA >= Math.max(0, ((Integer) y.f10327j.a(null)).intValue())) {
            return false;
        }
        this.f10411a = jA;
        ((List) this.f10414d).add(g3Var);
        ((List) this.f10413c).add(Long.valueOf(j5));
        int size = ((List) this.f10414d).size();
        y7Var.Q();
        return size < Math.max(1, ((Integer) y.f10329k.a(null)).intValue());
    }

    public final void c() {
        x4 x4Var = (x4) this.f10415e;
        x4Var.o();
        ((p4.b) x4Var.g()).getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = x4Var.x().edit();
        editorEdit.remove((String) this.f10413c);
        editorEdit.remove((String) this.f10414d);
        editorEdit.putLong((String) this.f10412b, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public z4(y7 y7Var) {
        this.f10415e = y7Var;
    }
}
