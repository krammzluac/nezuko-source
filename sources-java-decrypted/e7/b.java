package e7;

import c7.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c7.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final b f4213s = new b();

    @Override // c7.e
    public final j getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // c7.e
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
