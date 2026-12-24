package o;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Set {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f6792s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final /* synthetic */ i.d f6793t;

    public /* synthetic */ h(i.d dVar, int i9) {
        this.f6792s = i9;
        this.f6793t = dVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.f6792s) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.f6792s) {
            case 0:
                i.d dVar = this.f6793t;
                int iG = dVar.g();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    dVar.j(entry.getKey(), entry.getValue());
                }
                return iG != dVar.g();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        int i9 = this.f6792s;
        i.d dVar = this.f6793t;
        switch (i9) {
            case 0:
                dVar.d();
                break;
            default:
                dVar.d();
                break;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        int i9 = this.f6792s;
        i.d dVar = this.f6793t;
        switch (i9) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                int iH = dVar.h(entry.getKey());
                if (iH < 0) {
                    return false;
                }
                Object objE = dVar.e(iH, 1);
                Object value = entry.getValue();
                return objE == value || (objE != null && objE.equals(value));
            default:
                return dVar.h(obj) >= 0;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.f6792s) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!contains(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                b bVarF = this.f6793t.f();
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (!bVarF.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        switch (this.f6792s) {
            case 0:
                break;
        }
        return i.d.m(this, obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        int i9 = this.f6792s;
        i.d dVar = this.f6793t;
        switch (i9) {
            case 0:
                int iHashCode = 0;
                for (int iG = dVar.g() - 1; iG >= 0; iG--) {
                    Object objE = dVar.e(iG, 0);
                    Object objE2 = dVar.e(iG, 1);
                    iHashCode += (objE == null ? 0 : objE.hashCode()) ^ (objE2 == null ? 0 : objE2.hashCode());
                }
                return iHashCode;
            default:
                int iHashCode2 = 0;
                for (int iG2 = dVar.g() - 1; iG2 >= 0; iG2--) {
                    Object objE3 = dVar.e(iG2, 0);
                    iHashCode2 += objE3 == null ? 0 : objE3.hashCode();
                }
                return iHashCode2;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        int i9 = this.f6792s;
        i.d dVar = this.f6793t;
        switch (i9) {
            case 0:
                return dVar.g() == 0;
            default:
                return dVar.g() == 0;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i9 = this.f6792s;
        i.d dVar = this.f6793t;
        switch (i9) {
            case 0:
                return new i(dVar);
            default:
                return new g(dVar, 0);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.f6792s) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                i.d dVar = this.f6793t;
                int iH = dVar.h(obj);
                if (iH < 0) {
                    return false;
                }
                dVar.k(iH);
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.f6792s) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                b bVarF = this.f6793t.f();
                int i9 = bVarF.f6805u;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    bVarF.remove(it.next());
                }
                return i9 != bVarF.f6805u;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.f6792s) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return i.d.r(this.f6793t.f(), collection);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        int i9 = this.f6792s;
        i.d dVar = this.f6793t;
        switch (i9) {
            case 0:
                break;
        }
        return dVar.g();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.f6792s) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                i.d dVar = this.f6793t;
                int iG = dVar.g();
                Object[] objArr = new Object[iG];
                for (int i9 = 0; i9 < iG; i9++) {
                    objArr[i9] = dVar.e(i9, 0);
                }
                return objArr;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.f6792s) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                return this.f6793t.t(0, objArr);
        }
    }
}
