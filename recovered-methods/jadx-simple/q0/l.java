package q0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f7365b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f7366c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0.h f7367a;

    static {
        f7365b = new l();
        f7366c = new l();
    }

    public l() {
        d0.h r8 = new d0.h();
        r8.f3807s = new m[16];
        r8.f3809u = 0;
        this.f7367a = r8;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0062 -> B:15:0x0048). Please report as a decompilation issue!!! */
    public final boolean a(i7.c r10) {
        v4.d.m(r10, "onFound");
        if ((!v4.d.c(this, f7365b)) == false) goto L42;
        if ((!v4.d.c(this, f7366c)) == false) goto L40;
        d0.h r8 = this.f7367a;
        if (r8.k() == false) goto L38;
        int r9 = r8.f3809u;
        if (r9 <= 0) goto L36;
        Object[] r11 = r8.f3807s;
        int r12 = 0;
        boolean r13 = false;
    L11:
        n0.n r14 = ((n0.n) ((m) r11[r12])).f6639s;
        if (r14.B == false) goto L35;
        d0.h r15 = new d0.h();
        r15.f3807s = new n0.n[16];
        r15.f3809u = 0;
        n0.n r16 = r14.f6643w;
        if (r16 != null) goto L16;
    L15:
        g1.h.b(r15, r14);
    L18:
        if (r15.k() == false) goto L31;
        r14 = (n0.n) r15.m(r15.f3809u - 1);
        if ((r14.f6641u & 1024) == 0) goto L15;
    L22:
        if (r14 == null) goto L18;
        if ((r14.f6640t & 1024) != 0) goto L26;
        r14 = r14.f6643w;
        goto L22
    L26:
        if ((r14 instanceof q) == false) goto L18;
        if (((Boolean) r10.invoke((q) r14)).booleanValue() == false) goto L18;
        r13 = true;
    L31:
        r12 = r12 + 1;
        if (r12 < r9) goto L11;
        return r13;
    L16:
        r15.b(r16);
        goto L18
    L35:
        throw new IllegalStateException("Check failed.".toString());
    L36:
        return false;
    L38:
        throw new IllegalStateException("\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n".toString());
    L40:
        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
    L42:
        throw new IllegalStateException("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n".toString());
    }
}
