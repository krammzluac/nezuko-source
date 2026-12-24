package l0;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements ListIterator, k7.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6148s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f6149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f6150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f6151v;

    public a0(a7.a aVar, int i9) {
        v4.d.m(aVar, "list");
        this.f6151v = aVar;
        this.f6149t = i9;
        this.f6150u = -1;
    }

    public final void a() {
        if (((s) this.f6151v).g() != this.f6150u) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        Object obj2 = this.f6151v;
        switch (this.f6148s) {
            case 0:
                a();
                s sVar = (s) obj2;
                sVar.add(this.f6149t + 1, obj);
                this.f6149t++;
                this.f6150u = sVar.g();
                break;
            default:
                int i9 = this.f6149t;
                this.f6149t = i9 + 1;
                ((a7.a) obj2).add(i9, obj);
                this.f6150u = -1;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        Object obj = this.f6151v;
        switch (this.f6148s) {
            case 0:
                return this.f6149t < ((s) obj).size() - 1;
            default:
                return this.f6149t < ((a7.a) obj).f365u;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f6148s) {
            case 0:
                return this.f6149t >= 0;
            default:
                return this.f6149t > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        Object obj = this.f6151v;
        switch (this.f6148s) {
            case 0:
                a();
                int i9 = this.f6149t + 1;
                s sVar = (s) obj;
                t.a(i9, sVar.size());
                Object obj2 = sVar.get(i9);
                this.f6149t = i9;
                return obj2;
            default:
                int i10 = this.f6149t;
                a7.a aVar = (a7.a) obj;
                if (i10 >= aVar.f365u) {
                    throw new NoSuchElementException();
                }
                this.f6149t = i10 + 1;
                this.f6150u = i10;
                return aVar.f363s[aVar.f364t + i10];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f6148s) {
            case 0:
                return this.f6149t + 1;
            default:
                return this.f6149t;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        Object obj = this.f6151v;
        switch (this.f6148s) {
            case 0:
                a();
                s sVar = (s) obj;
                t.a(this.f6149t, sVar.size());
                Object obj2 = sVar.get(this.f6149t);
                this.f6149t--;
                return obj2;
            default:
                int i9 = this.f6149t;
                if (i9 <= 0) {
                    throw new NoSuchElementException();
                }
                int i10 = i9 - 1;
                this.f6149t = i10;
                this.f6150u = i10;
                a7.a aVar = (a7.a) obj;
                return aVar.f363s[aVar.f364t + i10];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f6148s) {
            case 0:
                return this.f6149t;
            default:
                return this.f6149t - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        Object obj = this.f6151v;
        switch (this.f6148s) {
            case 0:
                a();
                s sVar = (s) obj;
                sVar.remove(this.f6149t);
                this.f6149t--;
                this.f6150u = sVar.g();
                return;
            default:
                int i9 = this.f6150u;
                if (i9 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.".toString());
                }
                ((a7.a) obj).d(i9);
                this.f6149t = this.f6150u;
                this.f6150u = -1;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        Object obj2 = this.f6151v;
        switch (this.f6148s) {
            case 0:
                a();
                s sVar = (s) obj2;
                sVar.set(this.f6149t, obj);
                this.f6150u = sVar.g();
                return;
            default:
                int i9 = this.f6150u;
                if (i9 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.".toString());
                }
                ((a7.a) obj2).set(i9, obj);
                return;
        }
    }

    public a0(s sVar, int i9) {
        v4.d.m(sVar, "list");
        this.f6151v = sVar;
        this.f6149t = i9 - 1;
        this.f6150u = sVar.g();
    }
}
