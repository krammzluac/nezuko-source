package q;

import java.util.concurrent.CancellationException;
import w4.c6;

/* JADX INFO: loaded from: classes.dex */
public final class b extends e7.i implements i7.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public m f7114s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public j7.o f7115t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f7116u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ c f7117v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final /* synthetic */ Object f7118w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ h f7119x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ long f7120y;
    public final /* synthetic */ i7.c z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Object obj, h hVar, long j5, i7.c cVar2, c7.e eVar) {
        super(1, eVar);
        this.f7117v = cVar;
        this.f7118w = obj;
        this.f7119x = hVar;
        this.f7120y = j5;
        this.z = cVar2;
    }

    @Override // e7.a
    public final c7.e create(c7.e eVar) {
        return new b(this.f7117v, this.f7118w, this.f7119x, this.f7120y, this.z, eVar);
    }

    @Override // i7.c
    public final Object invoke(Object obj) {
        return ((b) create((c7.e) obj)).invokeSuspend(y6.l.f10897a);
    }

    @Override // e7.a
    public final Object invokeSuspend(Object obj) {
        j7.o oVar;
        m mVar;
        d7.a aVar = d7.a.f4017s;
        int i9 = this.f7116u;
        int i10 = 1;
        c cVar = this.f7117v;
        try {
            if (i9 == 0) {
                c6.w(obj);
                m mVar2 = cVar.f7127c;
                q qVar = (q) cVar.f7125a.f7187a.invoke(this.f7118w);
                mVar2.getClass();
                v4.d.m(qVar, "<set-?>");
                mVar2.f7244u = qVar;
                cVar.f7129e.a(this.f7119x.e());
                cVar.f7128d.a(Boolean.TRUE);
                m mVar3 = cVar.f7127c;
                m mVar4 = new m(mVar3.f7242s, mVar3.f7243t.getValue(), i8.d.n(mVar3.f7244u), mVar3.f7245v, Long.MIN_VALUE, mVar3.f7247x);
                j7.o oVar2 = new j7.o();
                h hVar = this.f7119x;
                long j5 = this.f7120y;
                a aVar2 = new a(this.f7117v, mVar4, this.z, oVar2, 0);
                this.f7114s = mVar4;
                this.f7115t = oVar2;
                this.f7116u = 1;
                if (i8.d.c(mVar4, hVar, j5, aVar2, this) == aVar) {
                    return aVar;
                }
                oVar = oVar2;
                mVar = mVar4;
            } else {
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar = this.f7115t;
                mVar = this.f7114s;
                c6.w(obj);
            }
            if (!oVar.f5711s) {
                i10 = 2;
            }
            m mVar5 = cVar.f7127c;
            mVar5.f7244u.d();
            mVar5.f7245v = Long.MIN_VALUE;
            cVar.f7128d.a(Boolean.FALSE);
            return new j(mVar, i10);
        } catch (CancellationException e9) {
            m mVar6 = cVar.f7127c;
            mVar6.f7244u.d();
            mVar6.f7245v = Long.MIN_VALUE;
            cVar.f7128d.a(Boolean.FALSE);
            throw e9;
        }
    }
}
