package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Iterator {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f3115s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3116t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ Object f3117u;

    public /* synthetic */ r(int i9, Object obj) {
        this.f3115s = i9;
        this.f3117u = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9 = this.f3115s;
        Object obj = this.f3117u;
        switch (i9) {
            case 0:
                return this.f3116t < ((p) obj).f3085s.length();
            case 1:
                return this.f3116t < ((p) obj).f3085s.length();
            default:
                return this.f3116t < ((e) obj).r();
        }
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        int i9 = this.f3115s;
        Object obj = this.f3117u;
        switch (i9) {
            case 0:
                p pVar = (p) obj;
                if (this.f3116t >= pVar.f3085s.length()) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f3116t;
                this.f3116t = i10 + 1;
                return new p(String.valueOf(pVar.f3085s.charAt(i10)));
            case 1:
                if (this.f3116t >= ((p) obj).f3085s.length()) {
                    throw new NoSuchElementException();
                }
                int i11 = this.f3116t;
                this.f3116t = i11 + 1;
                return new p(String.valueOf(i11));
            default:
                e eVar = (e) obj;
                if (this.f3116t >= eVar.r()) {
                    throw new NoSuchElementException(a2.a.k("Out of bounds index: ", this.f3116t));
                }
                int i12 = this.f3116t;
                this.f3116t = i12 + 1;
                return eVar.p(i12);
        }
    }
}
