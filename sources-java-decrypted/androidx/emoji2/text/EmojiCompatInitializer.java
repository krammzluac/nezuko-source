package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements u3.b {
    @Override // u3.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // u3.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Boolean b(Context context) {
        v vVar = new v(new h.a(context, 1));
        vVar.f1228b = 1;
        if (l.f1231k == null) {
            synchronized (l.f1230j) {
                try {
                    if (l.f1231k == null) {
                        l.f1231k = new l(vVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        d(context);
        return Boolean.TRUE;
    }

    public final void d(Context context) {
        Object objB;
        u3.a aVarC = u3.a.c(context);
        aVarC.getClass();
        synchronized (u3.a.f8968e) {
            try {
                objB = aVarC.f8969a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        final androidx.lifecycle.p lifecycle = ((androidx.lifecycle.v) objB).getLifecycle();
        lifecycle.a(new androidx.lifecycle.f() { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.f
            public final void b(androidx.lifecycle.v vVar) {
                EmojiCompatInitializer.this.getClass();
                (Build.VERSION.SDK_INT >= 28 ? b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new n(), 500L);
                lifecycle.b(this);
            }

            @Override // androidx.lifecycle.f
            public final void c(androidx.lifecycle.v vVar) {
            }

            @Override // androidx.lifecycle.f
            public final void d(androidx.lifecycle.v vVar) {
            }

            @Override // androidx.lifecycle.f
            public final void h(androidx.lifecycle.v vVar) {
            }

            @Override // androidx.lifecycle.f
            public final void i(androidx.lifecycle.v vVar) {
            }

            @Override // androidx.lifecycle.f
            public final void j(androidx.lifecycle.v vVar) {
            }
        });
    }
}
