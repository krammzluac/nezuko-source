package s;

import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends e7.i implements i7.f {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f8054s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(int i9, c7.e eVar) {
        super(3, eVar);
        this.f8054s = i9;
    }

    @Override // i7.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8054s) {
            case 0:
                long j5 = ((r0.c) obj2).f7787a;
                new e0(0, (c7.e) obj3).invokeSuspend(lVar);
                break;
            case 1:
                long j9 = ((w1.l) obj2).f9622a;
                new e0(1, (c7.e) obj3).invokeSuspend(lVar);
                break;
            default:
                long j10 = ((r0.c) obj2).f7787a;
                new e0(2, (c7.e) obj3).invokeSuspend(lVar);
                break;
        }
        return lVar;
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        y6.l lVar = y6.l.f10897a;
        switch (this.f8054s) {
            case 0:
                c6.w(obj);
                break;
            case 1:
                c6.w(obj);
                break;
            default:
                c6.w(obj);
                break;
        }
        return lVar;
    }
}
