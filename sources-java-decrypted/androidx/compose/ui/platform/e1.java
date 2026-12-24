package androidx.compose.ui.platform;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public final class e1 extends a {
    public final c0.m1 A;
    public boolean B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(Activity activity) {
        super(activity, null, 0);
        v4.d.m(activity, "context");
        setClipChildren(false);
        setClipToPadding(false);
        i.f fVar = new i.f(3, this);
        addOnAttachStateChangeListener(fVar);
        n1 n1Var = new n1();
        a6.b.x(this).f10574a.add(n1Var);
        this.f906w = new v.o(this, fVar, n1Var, 4);
        this.A = c0.e0.z(null, c0.v2.f2645a);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // androidx.compose.ui.platform.a
    public final void a(c0.m mVar, int i9) {
        c0.d0 d0Var = (c0.d0) mVar;
        d0Var.V(420213850);
        i7.e eVar = (i7.e) this.A.getValue();
        if (eVar != null) {
            eVar.invoke(d0Var, 0);
        }
        c0.u1 u1VarS = d0Var.s();
        if (u1VarS == null) {
            return;
        }
        u1VarS.f2632d = new u.i(i9, 2, this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return e1.class.getName();
    }

    @Override // androidx.compose.ui.platform.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.B;
    }

    public final void setContent(i7.e eVar) {
        v4.d.m(eVar, "content");
        this.B = true;
        this.A.a(eVar);
        if (isAttachedToWindow()) {
            if (this.f905v == null && !isAttachedToWindow()) {
                throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.".toString());
            }
            c();
        }
    }
}
