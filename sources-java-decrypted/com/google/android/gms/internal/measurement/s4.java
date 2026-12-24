package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;

/* JADX INFO: loaded from: classes.dex */
public final class s4 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        v4.f3176j.incrementAndGet();
    }
}
