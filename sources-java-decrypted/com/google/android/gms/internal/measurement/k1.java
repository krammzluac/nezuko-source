package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class k1 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2974b;

    public k1() {
        this.f2973a = 1;
        this.f2974b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f2973a) {
            case 0:
                Thread threadNewThread = ((ThreadFactory) this.f2974b).newThread(runnable);
                threadNewThread.setName("ScionFrontendApi");
                return threadNewThread;
            default:
                return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(((AtomicInteger) this.f2974b).getAndIncrement())));
        }
    }

    public k1(int i9) {
        this.f2973a = 0;
        this.f2974b = Executors.defaultThreadFactory();
    }
}
