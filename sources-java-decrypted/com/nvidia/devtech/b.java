package com.nvidia.devtech;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3581s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ NvEventQueueActivity f3582t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f3583u;

    public /* synthetic */ b(NvEventQueueActivity nvEventQueueActivity, int i9, int i10) {
        this.f3581s = i10;
        this.f3582t = nvEventQueueActivity;
        this.f3583u = i9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = this.f3581s;
        int i10 = this.f3583u;
        NvEventQueueActivity nvEventQueueActivity = this.f3582t;
        switch (i9) {
            case 0:
                nvEventQueueActivity.lambda$setCursorSize$2(i10);
                break;
            default:
                nvEventQueueActivity.lambda$setCaretPosition$3(i10);
                break;
        }
    }
}
