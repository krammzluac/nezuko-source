package f0;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final /* synthetic */ int f4300u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f4301v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(int i9, int i10, Object[] objArr) {
        super(i9, i10);
        v4.d.m(objArr, "buffer");
        this.f4301v = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i9 = this.f4300u;
        Object obj = this.f4301v;
        switch (i9) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f4296s;
                this.f4296s = i10 + 1;
                return ((Object[]) obj)[i10];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f4296s++;
                return obj;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i9 = this.f4300u;
        Object obj = this.f4301v;
        switch (i9) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f4296s - 1;
                this.f4296s = i10;
                return ((Object[]) obj)[i10];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f4296s--;
                return obj;
        }
    }

    public d(int i9, Object obj) {
        super(i9, 1);
        this.f4301v = obj;
    }
}
