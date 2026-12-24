package o;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class m implements Iterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6811s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6812t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Object f6813u;

    public /* synthetic */ m(int i9, Object obj) {
        this.f6811s = i9;
        this.f6813u = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i9 = this.f6811s;
        Object obj = this.f6813u;
        switch (i9) {
            case 0:
                return this.f6812t < ((l) obj).h();
            case 1:
                return this.f6812t < ((d0.c) obj).f3795s;
            case 2:
                return this.f6812t < ((z6.d) obj).b();
            case 3:
                return this.f6812t < ((Object[]) obj).length;
        }
        while (this.f6812t > 0) {
            Iterator it = (Iterator) obj;
            if (!it.hasNext()) {
                return ((Iterator) obj).hasNext();
            }
            it.next();
            this.f6812t--;
        }
        return ((Iterator) obj).hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i9 = this.f6811s;
        Object obj = this.f6813u;
        switch (i9) {
            case 0:
                int i10 = this.f6812t;
                this.f6812t = i10 + 1;
                return ((l) obj).i(i10);
            case 1:
                Object[] objArr = ((d0.c) obj).f3796t;
                int i11 = this.f6812t;
                this.f6812t = i11 + 1;
                Object obj2 = objArr[i11];
                v4.d.k(obj2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet");
                return obj2;
            case 2:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i12 = this.f6812t;
                this.f6812t = i12 + 1;
                return ((z6.d) obj).get(i12);
            case 3:
                try {
                    int i13 = this.f6812t;
                    this.f6812t = i13 + 1;
                    return ((Object[]) obj)[i13];
                } catch (ArrayIndexOutOfBoundsException e9) {
                    this.f6812t--;
                    throw new NoSuchElementException(e9.getMessage());
                }
        }
        while (this.f6812t > 0) {
            Iterator it = (Iterator) obj;
            if (!it.hasNext()) {
                return ((Iterator) obj).next();
            }
            it.next();
            this.f6812t--;
        }
        return ((Iterator) obj).next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f6811s) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public m(q7.b bVar) {
        this.f6811s = 4;
        this.f6813u = bVar.f7463a.iterator();
        this.f6812t = bVar.f7464b;
    }

    public m(Object[] objArr) {
        this.f6811s = 3;
        v4.d.m(objArr, "array");
        this.f6813u = objArr;
    }
}
