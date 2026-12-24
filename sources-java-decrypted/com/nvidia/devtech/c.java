package com.nvidia.devtech;

import a6.g;
import android.text.TextUtils;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import l6.f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3584s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f3585t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ boolean f3586u;

    public /* synthetic */ c(Object obj, boolean z, int i9) {
        this.f3584s = i9;
        this.f3585t = obj;
        this.f3586u = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m6.a aVarH;
        m6.a aVarB;
        switch (this.f3584s) {
            case 0:
                ((NvEventQueueActivity) this.f3585t).lambda$setDialogMode$1(this.f3586u);
                return;
            case 1:
                ((NvEventQueueActivity) this.f3585t).lambda$showSoftwareKeyboard$0(this.f3586u);
                return;
            default:
                l6.a aVar = (l6.a) this.f3585t;
                boolean z = this.f3586u;
                Object obj = l6.a.f6342m;
                aVar.getClass();
                synchronized (l6.a.f6342m) {
                    try {
                        g gVar = aVar.f6344a;
                        gVar.a();
                        g4.b bVarA = g4.b.a(gVar.f342a);
                        try {
                            aVarH = aVar.f6346c.h();
                            if (bVarA != null) {
                                bVarA.A();
                            }
                        } catch (Throwable th) {
                            if (bVarA != null) {
                                bVarA.A();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    m6.c cVar = m6.c.f6543w;
                    m6.c cVar2 = aVarH.f6530b;
                    if (cVar2 == cVar || cVar2 == m6.c.f6541u) {
                        aVarB = aVar.g(aVarH);
                    } else {
                        if (!z) {
                            f fVar = aVar.f6347d;
                            fVar.getClass();
                            if (!TextUtils.isEmpty(aVarH.f6531c)) {
                                long j5 = aVarH.f6534f + aVarH.f6533e;
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                fVar.f6362a.getClass();
                                if (j5 >= timeUnit.toSeconds(System.currentTimeMillis()) + f.f6359b) {
                                    return;
                                }
                            }
                        }
                        aVarB = aVar.b(aVarH);
                    }
                    aVar.e(aVarB);
                    aVar.k(aVarH, aVarB);
                    if (aVarB.f6530b == m6.c.f6542v) {
                        aVar.j(aVarB.f6529a);
                    }
                    m6.c cVar3 = aVarB.f6530b;
                    if (cVar3 == cVar) {
                        new l6.c();
                    } else {
                        if (cVar3 != m6.c.f6540t && cVar3 != m6.c.f6539s) {
                            aVar.i(aVarB);
                            return;
                        }
                        new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request.");
                    }
                } catch (l6.c unused) {
                }
                aVar.h();
                return;
        }
    }
}
