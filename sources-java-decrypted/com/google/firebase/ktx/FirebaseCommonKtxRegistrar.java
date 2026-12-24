package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import e6.a;
import e6.d;
import f6.b;
import f6.c;
import f6.l;
import f6.t;
import java.util.List;
import java.util.concurrent.Executor;
import s7.u;

/* JADX INFO: loaded from: classes.dex */
@Keep
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c> getComponents() {
        b bVarA = c.a(new t(a.class, u.class));
        bVarA.a(new l(new t(a.class, Executor.class), 1, 0));
        bVarA.f4369f = p6.a.f7101t;
        b bVarA2 = c.a(new t(e6.c.class, u.class));
        bVarA2.a(new l(new t(e6.c.class, Executor.class), 1, 0));
        bVarA2.f4369f = p6.a.f7102u;
        b bVarA3 = c.a(new t(e6.b.class, u.class));
        bVarA3.a(new l(new t(e6.b.class, Executor.class), 1, 0));
        bVarA3.f4369f = p6.a.f7103v;
        b bVarA4 = c.a(new t(d.class, u.class));
        bVarA4.a(new l(new t(d.class, Executor.class), 1, 0));
        bVarA4.f4369f = p6.a.f7104w;
        return v4.d.U(bVarA.b(), bVarA2.b(), bVarA3.b(), bVarA4.b());
    }
}
