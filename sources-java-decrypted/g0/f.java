package g0;

import j7.v;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class f extends d {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final e f4444v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Object f4445w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4446x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4447y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e eVar, o[] oVarArr) {
        super(eVar.f4440u, oVarArr);
        v4.d.m(eVar, "builder");
        this.f4444v = eVar;
        this.f4447y = eVar.f4442w;
    }

    public final void c(int i9, n nVar, Object obj, int i10) {
        int i11 = i10 * 5;
        o[] oVarArr = this.f4435s;
        if (i11 <= 30) {
            int iP = 1 << j7.h.p(i9, i11);
            if (nVar.h(iP)) {
                int iF = nVar.f(iP);
                o oVar = oVarArr[i10];
                Object[] objArr = nVar.f4460d;
                int iBitCount = Integer.bitCount(nVar.f4457a) * 2;
                oVar.getClass();
                v4.d.m(objArr, "buffer");
                oVar.f4461s = objArr;
                oVar.f4462t = iBitCount;
                oVar.f4463u = iF;
                this.f4436t = i10;
                return;
            }
            int iT = nVar.t(iP);
            n nVarS = nVar.s(iT);
            o oVar2 = oVarArr[i10];
            Object[] objArr2 = nVar.f4460d;
            int iBitCount2 = Integer.bitCount(nVar.f4457a) * 2;
            oVar2.getClass();
            v4.d.m(objArr2, "buffer");
            oVar2.f4461s = objArr2;
            oVar2.f4462t = iBitCount2;
            oVar2.f4463u = iT;
            c(i9, nVarS, obj, i10 + 1);
            return;
        }
        o oVar3 = oVarArr[i10];
        Object[] objArr3 = nVar.f4460d;
        int length = objArr3.length;
        oVar3.getClass();
        oVar3.f4461s = objArr3;
        oVar3.f4462t = length;
        oVar3.f4463u = 0;
        while (true) {
            o oVar4 = oVarArr[i10];
            if (v4.d.c(oVar4.f4461s[oVar4.f4463u], obj)) {
                this.f4436t = i10;
                return;
            } else {
                oVarArr[i10].f4463u += 2;
            }
        }
    }

    @Override // g0.d, java.util.Iterator
    public final Object next() {
        if (this.f4444v.f4442w != this.f4447y) {
            throw new ConcurrentModificationException();
        }
        if (!this.f4437u) {
            throw new NoSuchElementException();
        }
        o oVar = this.f4435s[this.f4436t];
        this.f4445w = oVar.f4461s[oVar.f4463u];
        this.f4446x = true;
        return super.next();
    }

    @Override // g0.d, java.util.Iterator
    public final void remove() {
        if (!this.f4446x) {
            throw new IllegalStateException();
        }
        boolean z = this.f4437u;
        e eVar = this.f4444v;
        if (!z) {
            Object obj = this.f4445w;
            v.c(eVar);
            eVar.remove(obj);
        } else {
            if (!z) {
                throw new NoSuchElementException();
            }
            o oVar = this.f4435s[this.f4436t];
            Object obj2 = oVar.f4461s[oVar.f4463u];
            Object obj3 = this.f4445w;
            v.c(eVar);
            eVar.remove(obj3);
            c(obj2 != null ? obj2.hashCode() : 0, eVar.f4440u, obj2, 0);
        }
        this.f4445w = null;
        this.f4446x = false;
        this.f4447y = eVar.f4442w;
    }
}
