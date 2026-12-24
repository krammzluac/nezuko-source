package c7;

import s7.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final i7.c f2735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final i f2736t;

    public b(i iVar, s sVar) {
        v4.d.m(iVar, "baseKey");
        this.f2735s = sVar;
        this.f2736t = iVar instanceof b ? ((b) iVar).f2736t : iVar;
    }
}
