package j;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class p3 extends androidx.emoji2.text.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5439a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f5440b;

    public p3(EditText editText) {
        this.f5440b = new WeakReference(editText);
    }

    @Override // androidx.emoji2.text.j
    public final void a() {
        switch (this.f5439a) {
            case 0:
                q3 q3Var = (q3) this.f5440b.get();
                if (q3Var != null) {
                    q3Var.c();
                }
                break;
        }
    }

    @Override // androidx.emoji2.text.j
    public final void b() {
        WeakReference weakReference = this.f5440b;
        switch (this.f5439a) {
            case 0:
                q3 q3Var = (q3) weakReference.get();
                if (q3Var != null) {
                    q3Var.c();
                }
                break;
            default:
                c3.i.a((EditText) weakReference.get(), 1);
                break;
        }
    }

    public p3(q3 q3Var) {
        this.f5440b = new WeakReference(q3Var);
    }
}
