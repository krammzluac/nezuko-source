package q6;

import a8.b0;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile c f7457b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f7458a;

    public c(int i9) {
        if (i9 != 1) {
            this.f7458a = new HashSet();
        } else {
            this.f7458a = new LinkedHashSet();
        }
    }

    public final synchronized void a(b0 b0Var) {
        v4.d.m(b0Var, "route");
        this.f7458a.remove(b0Var);
    }

    public final Set b() {
        Set setUnmodifiableSet;
        synchronized (this.f7458a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f7458a);
        }
        return setUnmodifiableSet;
    }
}
