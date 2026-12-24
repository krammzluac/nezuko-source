package e0;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface d extends b, Collection, k7.a {
    @Override // java.util.List
    d add(int i9, Object obj);

    @Override // java.util.List, java.util.Collection
    d add(Object obj);

    @Override // java.util.List, java.util.Collection
    d addAll(Collection collection);

    d k(f0.b bVar);

    d l(int i9);

    f0.f m();

    @Override // java.util.List
    d set(int i9, Object obj);
}
