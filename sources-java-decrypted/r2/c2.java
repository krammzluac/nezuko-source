package r2;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c2 extends b2 {
    public c2(i2 i2Var, WindowInsets windowInsets) {
        super(i2Var, windowInsets);
    }

    @Override // r2.f2
    public i2 a() {
        return i2.g(null, this.f7819c.consumeDisplayCutout());
    }

    @Override // r2.f2
    public j e() {
        DisplayCutout displayCutout = this.f7819c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new j(displayCutout);
    }

    @Override // r2.a2, r2.f2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return Objects.equals(this.f7819c, c2Var.f7819c) && Objects.equals(this.f7823g, c2Var.f7823g);
    }

    @Override // r2.f2
    public int hashCode() {
        return this.f7819c.hashCode();
    }
}
