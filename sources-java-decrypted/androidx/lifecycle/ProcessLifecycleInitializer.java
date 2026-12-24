package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements u3.b {
    @Override // u3.b
    public final List a() {
        return z6.q.f11103s;
    }

    @Override // u3.b
    public final Object b(Context context) {
        v4.d.m(context, "context");
        u3.a aVarC = u3.a.c(context);
        v4.d.l(aVarC, "getInstance(context)");
        if (!aVarC.f8970b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
        }
        if (!s.f1593a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            v4.d.k(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new r());
        }
        h0 h0Var = h0.A;
        h0Var.getClass();
        h0Var.f1555w = new Handler();
        h0Var.f1556x.e(n.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        v4.d.k(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new f0(h0Var));
        return h0Var;
    }
}
