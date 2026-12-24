package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public class f0 extends d implements Menu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m2.a f5041d;

    public f0(Context context, m2.a aVar) {
        super(context);
        if (aVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f5041d = aVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9) {
        return n(((o) this.f5041d).add(i9));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i9, int i10, int i11, ComponentName componentName, Intent[] intentArr, Intent intent, int i12, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = ((o) this.f5041d).addIntentOptions(i9, i10, i11, componentName, intentArr, intent, i12, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i13 = 0; i13 < length; i13++) {
                menuItemArr[i13] = n(menuItemArr2[i13]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9) {
        return ((o) this.f5041d).addSubMenu(i9);
    }

    @Override // android.view.Menu
    public final void clear() {
        o.k kVar = (o.k) this.f5035b;
        if (kVar != null) {
            kVar.clear();
        }
        o.k kVar2 = (o.k) this.f5036c;
        if (kVar2 != null) {
            kVar2.clear();
        }
        ((o) this.f5041d).clear();
    }

    @Override // android.view.Menu
    public final void close() {
        ((o) this.f5041d).c(true);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i9) {
        return n(((o) this.f5041d).findItem(i9));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i9) {
        return n(((o) this.f5041d).getItem(i9));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return ((o) this.f5041d).hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i9, KeyEvent keyEvent) {
        return ((o) this.f5041d).isShortcutKey(i9, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i9, int i10) {
        return ((o) this.f5041d).performIdentifierAction(i9, i10);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i9, KeyEvent keyEvent, int i10) {
        return ((o) this.f5041d).performShortcut(i9, keyEvent, i10);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i9) {
        if (((o.k) this.f5035b) != null) {
            int i10 = 0;
            while (true) {
                o.k kVar = (o.k) this.f5035b;
                if (i10 >= kVar.f6805u) {
                    break;
                }
                if (((m2.b) kVar.h(i10)).getGroupId() == i9) {
                    ((o.k) this.f5035b).i(i10);
                    i10--;
                }
                i10++;
            }
        }
        ((o) this.f5041d).removeGroup(i9);
    }

    @Override // android.view.Menu
    public final void removeItem(int i9) {
        if (((o.k) this.f5035b) != null) {
            int i10 = 0;
            while (true) {
                o.k kVar = (o.k) this.f5035b;
                if (i10 >= kVar.f6805u) {
                    break;
                }
                if (((m2.b) kVar.h(i10)).getItemId() == i9) {
                    ((o.k) this.f5035b).i(i10);
                    break;
                }
                i10++;
            }
        }
        ((o) this.f5041d).removeItem(i9);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i9, boolean z, boolean z8) {
        ((o) this.f5041d).setGroupCheckable(i9, z, z8);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i9, boolean z) {
        ((o) this.f5041d).setGroupEnabled(i9, z);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i9, boolean z) {
        ((o) this.f5041d).setGroupVisible(i9, z);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f5041d.setQwertyMode(z);
    }

    @Override // android.view.Menu
    public final int size() {
        return ((o) this.f5041d).f5082f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9, int i10, int i11, int i12) {
        return n(((o) this.f5041d).add(i9, i10, i11, i12));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, int i12) {
        return ((o) this.f5041d).addSubMenu(i9, i10, i11, i12);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9, int i10, int i11, CharSequence charSequence) {
        return n(((o) this.f5041d).a(i9, i10, i11, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, CharSequence charSequence) {
        return ((o) this.f5041d).addSubMenu(i9, i10, i11, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return ((o) this.f5041d).addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return n(((o) this.f5041d).a(0, 0, 0, charSequence));
    }
}
