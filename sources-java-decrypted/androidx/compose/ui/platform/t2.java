package androidx.compose.ui.platform;

import android.view.View;
import com.nezukosamp.game.R;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class t2 extends e7.i implements i7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1115s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ c0.b2 f1116t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ View f1117u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(c0.b2 b2Var, View view, c7.e eVar) {
        super(2, eVar);
        this.f1116t = b2Var;
        this.f1117u = view;
    }

    @Override // e7.a
    public final c7.e create(Object obj, c7.e eVar) {
        return new t2(this.f1116t, this.f1117u, eVar);
    }

    @Override // i7.e
    public final Object invoke(Object obj, Object obj2) {
        return ((t2) create((s7.y) obj, (c7.e) obj2)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f1115s;
        y6.l lVar = y6.l.f10897a;
        c0.b2 b2Var = this.f1116t;
        View view = this.f1117u;
        try {
            if (i9 == 0) {
                c6.w(obj);
                this.f1115s = 1;
                Object objF = v4.d.F(b2Var.f2417o, new c0.w1(2, null), this);
                if (objF != aVar) {
                    objF = lVar;
                }
                if (objF == aVar) {
                    return aVar;
                }
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6.w(obj);
            }
            if (b3.b(view) == b2Var) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            return lVar;
        } catch (Throwable th) {
            if (b3.b(view) == b2Var) {
                view.setTag(R.id.androidx_compose_ui_view_composition_context, null);
            }
            throw th;
        }
    }
}
