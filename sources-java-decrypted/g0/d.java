package g0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class d implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final o[] f4435s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4436t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4437u;

    public d(n nVar, o[] oVarArr) {
        v4.d.m(nVar, "node");
        this.f4435s = oVarArr;
        this.f4437u = true;
        o oVar = oVarArr[0];
        Object[] objArr = nVar.f4460d;
        int iBitCount = Integer.bitCount(nVar.f4457a) * 2;
        oVar.getClass();
        v4.d.m(objArr, "buffer");
        oVar.f4461s = objArr;
        oVar.f4462t = iBitCount;
        oVar.f4463u = 0;
        this.f4436t = 0;
        a();
    }

    public final void a() {
        int i9 = this.f4436t;
        o[] oVarArr = this.f4435s;
        o oVar = oVarArr[i9];
        if (oVar.f4463u < oVar.f4462t) {
            return;
        }
        while (-1 < i9) {
            int iB = b(i9);
            if (iB == -1) {
                o oVar2 = oVarArr[i9];
                int i10 = oVar2.f4463u;
                Object[] objArr = oVar2.f4461s;
                if (i10 < objArr.length) {
                    int length = objArr.length;
                    oVar2.f4463u = i10 + 1;
                    iB = b(i9);
                }
            }
            if (iB != -1) {
                this.f4436t = iB;
                return;
            }
            if (i9 > 0) {
                o oVar3 = oVarArr[i9 - 1];
                int i11 = oVar3.f4463u;
                int length2 = oVar3.f4461s.length;
                oVar3.f4463u = i11 + 1;
            }
            o oVar4 = oVarArr[i9];
            Object[] objArr2 = n.f4456e.f4460d;
            oVar4.getClass();
            v4.d.m(objArr2, "buffer");
            oVar4.f4461s = objArr2;
            oVar4.f4462t = 0;
            oVar4.f4463u = 0;
            i9--;
        }
        this.f4437u = false;
    }

    public final int b(int i9) {
        o oVar;
        o[] oVarArr = this.f4435s;
        o oVar2 = oVarArr[i9];
        int i10 = oVar2.f4463u;
        if (i10 < oVar2.f4462t) {
            return i9;
        }
        Object[] objArr = oVar2.f4461s;
        if (i10 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i10];
        v4.d.k(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        n nVar = (n) obj;
        if (i9 == 6) {
            oVar = oVarArr[i9 + 1];
            Object[] objArr2 = nVar.f4460d;
            int length2 = objArr2.length;
            oVar.getClass();
            oVar.f4461s = objArr2;
            oVar.f4462t = length2;
        } else {
            oVar = oVarArr[i9 + 1];
            Object[] objArr3 = nVar.f4460d;
            int iBitCount = Integer.bitCount(nVar.f4457a) * 2;
            oVar.getClass();
            v4.d.m(objArr3, "buffer");
            oVar.f4461s = objArr3;
            oVar.f4462t = iBitCount;
        }
        oVar.f4463u = 0;
        return b(i9 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4437u;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f4437u) {
            throw new NoSuchElementException();
        }
        Object next = this.f4435s[this.f4436t].next();
        a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
