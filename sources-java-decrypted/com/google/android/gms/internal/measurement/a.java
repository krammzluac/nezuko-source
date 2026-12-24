package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2752b;

    public /* synthetic */ a(int i9, Object obj) {
        this.f2751a = i9;
        this.f2752b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object obj = this.f2752b;
        switch (this.f2751a) {
            case 0:
                return new h6(((w) obj).f3193d);
            case 1:
                return new h6(((w) obj).f3192c);
            default:
                return new h6(((w4.e5) obj).f9790k);
        }
    }
}
