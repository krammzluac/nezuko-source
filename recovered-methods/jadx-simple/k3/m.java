package k3;

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements androidx.lifecycle.t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6007s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f6008t;

    public /* synthetic */ m(int r8, Object r9) {
        this.f6007s = r8;
        this.f6008t = r9;
    }

    @Override // androidx.lifecycle.t
    public final void f(androidx.lifecycle.v r8, androidx.lifecycle.n r9) {
        int r10 = this.f6007s;
        Object r11 = this.f6008t;
        switch(r10) {
            case 0: goto L45;
            case 1: goto L11;
            default: goto L4;
        };
    L4:
        t3.c r12 = (t3.c) r11;
        v4.d.m(r12, "this$0");
        if (r9 != androidx.lifecycle.n.ON_START) goto L8;
        r12.f8792f = true;
        return;
    L8:
        if (r9 != androidx.lifecycle.n.ON_STOP) goto L60;
        r12.f8792f = false;
        return;
    L60:
        return;
    L11:
        m3.c r13 = (m3.c) r11;
        v4.d.m(r13, "this$0");
        if (r9 != androidx.lifecycle.n.ON_CREATE) goto L26;
        androidx.fragment.app.m r14 = (androidx.fragment.app.m) r8;
        Iterable r15 = (Iterable) r13.b().f6013e.f9393s.getValue();
        if ((r15 instanceof Collection) == true) goto L16;
    L18:
        Iterator r16 = r15.iterator();
    L20:
        if (r16.hasNext() == false) goto L24;
        if (v4.d.c(((k) r16.next()).f5989x, r14.Q) == false) goto L20;
        return;
    L24:
        r14.I(false, false);
        return;
    L16:
        if (((Collection) r15).isEmpty() == false) goto L18;
    L26:
        if (r9 != androidx.lifecycle.n.ON_STOP) goto L61;
        androidx.fragment.app.m r17 = (androidx.fragment.app.m) r8;
        if (r17.K().isShowing() == true) goto L62;
        List r18 = (List) r13.b().f6013e.f9393s.getValue();
        ListIterator r19 = r18.listIterator(r18.size());
    L31:
        if (r19.hasPrevious() == false) goto L35;
        Object r20 = r19.previous();
        if (v4.d.c(((k) r20).f5989x, r17.Q) == false) goto L31;
    L37:
        if (r20 == null) goto L43;
        k r21 = (k) r20;
        if (v4.d.c(z6.o.K0(r18), r21) == true) goto L41;
        Log.i("DialogFragmentNavigator", "Dialog " + r17 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
    L41:
        r13.h(r21, false);
        return;
    L43:
        throw new IllegalStateException(("Dialog " + r17 + " has already been popped off of the Navigation back stack").toString());
    L35:
        r20 = null;
        goto L37
    L62:
        return;
    L61:
        return;
    L45:
        a0 r22 = (a0) r11;
        v4.d.m(r22, "this$0");
        r22.f5932q = r9.a();
        if (r22.f5918c == null) goto L51;
        Iterator<E> r23 = r22.f5922g.iterator();
    L49:
        if (r23.hasNext() == false) goto L65;
        k r24 = (k) r23.next();
        r24.getClass();
        r24.f5987v = r9.a();
        r24.b();
        goto L49
    L65:
        return;
    }
}
