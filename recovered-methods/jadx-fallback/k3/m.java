package k3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements androidx.lifecycle.t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6007s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6008t;

    public /* synthetic */ m(int r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f6007s = r1
            r0.f6008t = r2
            return
    }

    @Override // androidx.lifecycle.t
    public final void f(androidx.lifecycle.v r7, androidx.lifecycle.n r8) {
            r6 = this;
            int r0 = r6.f6007s
            r1 = 0
            java.lang.String r2 = "this$0"
            java.lang.Object r3 = r6.f6008t
            switch(r0) {
                case 0: goto Leb;
                case 1: goto L1e;
                default: goto La;
            }
        La:
            t3.c r3 = (t3.c) r3
            v4.d.m(r3, r2)
            androidx.lifecycle.n r7 = androidx.lifecycle.n.ON_START
            if (r8 != r7) goto L17
            r7 = 1
            r3.f8792f = r7
            goto L1d
        L17:
            androidx.lifecycle.n r7 = androidx.lifecycle.n.ON_STOP
            if (r8 != r7) goto L1d
            r3.f8792f = r1
        L1d:
            return
        L1e:
            m3.c r3 = (m3.c) r3
            v4.d.m(r3, r2)
            androidx.lifecycle.n r0 = androidx.lifecycle.n.ON_CREATE
            if (r8 != r0) goto L66
            androidx.fragment.app.m r7 = (androidx.fragment.app.m) r7
            k3.n r8 = r3.b()
            v7.x r8 = r8.f6013e
            v7.n0 r8 = r8.f9393s
            java.lang.Object r8 = r8.getValue()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r0 = r8 instanceof java.util.Collection
            if (r0 == 0) goto L45
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L45
            goto L61
        L45:
            java.util.Iterator r8 = r8.iterator()
        L49:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r8.next()
            k3.k r0 = (k3.k) r0
            java.lang.String r0 = r0.f5989x
            java.lang.String r2 = r7.Q
            boolean r0 = v4.d.c(r0, r2)
            if (r0 == 0) goto L49
            goto Lea
        L61:
            r7.I(r1, r1)
            goto Lea
        L66:
            androidx.lifecycle.n r0 = androidx.lifecycle.n.ON_STOP
            if (r8 != r0) goto Lea
            androidx.fragment.app.m r7 = (androidx.fragment.app.m) r7
            android.app.Dialog r8 = r7.K()
            boolean r8 = r8.isShowing()
            if (r8 != 0) goto Lea
            k3.n r8 = r3.b()
            v7.x r8 = r8.f6013e
            v7.n0 r8 = r8.f9393s
            java.lang.Object r8 = r8.getValue()
            java.util.List r8 = (java.util.List) r8
            int r0 = r8.size()
            java.util.ListIterator r0 = r8.listIterator(r0)
        L8c:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto La4
            java.lang.Object r2 = r0.previous()
            r4 = r2
            k3.k r4 = (k3.k) r4
            java.lang.String r4 = r4.f5989x
            java.lang.String r5 = r7.Q
            boolean r4 = v4.d.c(r4, r5)
            if (r4 == 0) goto L8c
            goto La5
        La4:
            r2 = 0
        La5:
            java.lang.String r0 = "Dialog "
            if (r2 == 0) goto Lcf
            k3.k r2 = (k3.k) r2
            java.lang.Object r8 = z6.o.K0(r8)
            boolean r8 = v4.d.c(r8, r2)
            if (r8 != 0) goto Lcb
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "DialogFragmentNavigator"
            android.util.Log.i(r8, r7)
        Lcb:
            r3.h(r2, r1)
            goto Lea
        Lcf:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = " has already been popped off of the Navigation back stack"
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        Lea:
            return
        Leb:
            k3.a0 r3 = (k3.a0) r3
            v4.d.m(r3, r2)
            androidx.lifecycle.o r7 = r8.a()
            r3.f5932q = r7
            k3.y r7 = r3.f5918c
            if (r7 == 0) goto L119
            z6.j r7 = r3.f5922g
            java.util.Iterator r7 = r7.iterator()
        L100:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L119
            java.lang.Object r0 = r7.next()
            k3.k r0 = (k3.k) r0
            r0.getClass()
            androidx.lifecycle.o r1 = r8.a()
            r0.f5987v = r1
            r0.b()
            goto L100
        L119:
            return
    }
}
