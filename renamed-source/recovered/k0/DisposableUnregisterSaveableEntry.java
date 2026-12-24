// [reconstructed] Original obfuscated name: k0.a
// [reconstructed] Recovered name: recovered.k0.DisposableUnregisterSaveableEntry (confidence: Sedang (synthetic))
// [reconstructed] Evidence: `a()` menghapus key dari LinkedHashMap registry
// [reconstructed] This comment was written during decompilation recovery;
// [reconstructed] the developer's original name/comments are NOT stored in the APK.
package recovered.k0;

import c0.v0;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DisposableUnregisterSaveableEntry implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f5738a;

    public DisposableUnregisterSaveableEntry(e eVar) {
        this.f5738a = eVar;
    }

    @Override // c0.v0
    public final void DisposableUnregisterSaveableEntry() {
        e eVar = this.f5738a;
        f fVar = eVar.f5741a;
        LinkedHashMap linkedHashMap = fVar.f5746c;
        String str = eVar.f5742b;
        List list = (List) linkedHashMap.remove(str);
        if (list != null) {
            list.remove(eVar.f5743c);
        }
        if (list == null || !(!list.isEmpty())) {
            return;
        }
        fVar.f5746c.put(str, list);
    }
}
