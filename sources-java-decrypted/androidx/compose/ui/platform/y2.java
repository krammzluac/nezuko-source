package androidx.compose.ui.platform;

import android.content.Context;
import android.view.View;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class y2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1149s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f1150t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ j7.s f1151u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c0.b2 f1152v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.v f1153w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 f1154x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ View f1155y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(j7.s sVar, c0.b2 b2Var, androidx.lifecycle.v vVar, WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2, View view, c7.e eVar) {
        super(2, eVar);
        this.f1151u = sVar;
        this.f1152v = b2Var;
        this.f1153w = vVar;
        this.f1154x = windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
        this.f1155y = view;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        y2 y2Var = new y2(this.f1151u, this.f1152v, this.f1153w, this.f1154x, this.f1155y, eVar);
        y2Var.f1150t = obj;
        return y2Var;
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((y2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
    @Override // e7.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        s7.x0 x0Var;
        s7.n1 n1VarO;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f1149s;
        y6.l lVar = y6.l.f10897a;
        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 = this.f1154x;
        androidx.lifecycle.v vVar = this.f1153w;
        if (i9 != 0) {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (s7.x0) this.f1150t;
            try {
                c6.w(obj);
                if (x0Var != null) {
                    x0Var.a(null);
                }
                vVar.getLifecycle().b(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                return lVar;
            } catch (Throwable th) {
                th = th;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                vVar.getLifecycle().b(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                throw th;
            }
        }
        c6.w(obj);
        s7.y yVar = (s7.y) this.f1150t;
        try {
            s1 s1Var = (s1) this.f1151u.f5715s;
            if (s1Var != null) {
                Context applicationContext = this.f1155y.getContext().getApplicationContext();
                v4.d.l(applicationContext, "context.applicationContext");
                v7.n0 n0VarA = b3.a(applicationContext);
                s1Var.f1087s.a(Float.valueOf(((Number) n0VarA.getValue()).floatValue()));
                n1VarO = j7.v.o(yVar, null, 0, new x2(n0VarA, s1Var, null), 3);
            } else {
                n1VarO = null;
            }
            try {
                c0.b2 b2Var = this.f1152v;
                this.f1150t = n1VarO;
                this.f1149s = 1;
                b2Var.getClass();
                Object objW = j7.v.w(b2Var.f2403a, new c0.z1(b2Var, new c0.a2(b2Var, null), c0.e0.v(getContext()), null), this);
                if (objW != aVar) {
                    objW = lVar;
                }
                if (objW != aVar) {
                    objW = lVar;
                }
                if (objW == aVar) {
                    return aVar;
                }
                x0Var = n1VarO;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                vVar.getLifecycle().b(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                return lVar;
            } catch (Throwable th2) {
                x0Var = n1VarO;
                th = th2;
                if (x0Var != null) {
                    x0Var.a(null);
                }
                vVar.getLifecycle().b(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            x0Var = null;
        }
    }
}
