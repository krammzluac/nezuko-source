package v7;

import s7.x0;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends e7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public b0 f9290s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public f f9291t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d0 f9292u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public x0 f9293v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public /* synthetic */ Object f9294w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ b0 f9295x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f9296y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var, c7.e eVar) {
        super(eVar);
        this.f9295x = b0Var;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        this.f9294w = obj;
        this.f9296y |= Integer.MIN_VALUE;
        return b0.m(this.f9295x, null, this);
    }
}
