package a3;

import android.view.View;
import com.nezukosamp.game.ui.widgets.nezukomenu.NezukoMenu;

/* JADX INFO: loaded from: classes.dex */
public final class e extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f265b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i9, String str) {
        super(str);
        this.f265b = i9;
    }

    @Override // p2.g
    public final /* bridge */ /* synthetic */ float h(Object obj) {
        switch (this.f265b) {
            case 2:
                break;
            case NezukoMenu.$stable /* 8 */:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
        }
        return p((View) obj);
    }

    @Override // p2.g
    public final /* bridge */ /* synthetic */ void j(float f9, Object obj) {
        switch (this.f265b) {
            case 2:
                q((View) obj, f9);
                break;
            case NezukoMenu.$stable /* 8 */:
                q((View) obj, f9);
                break;
            case 9:
                q((View) obj, f9);
                break;
            case 10:
                q((View) obj, f9);
                break;
            case 11:
                q((View) obj, f9);
                break;
            default:
                q((View) obj, f9);
                break;
        }
    }

    public final float p(View view) {
        switch (this.f265b) {
            case 2:
                return view.getAlpha();
            case NezukoMenu.$stable /* 8 */:
                return view.getScaleX();
            case 9:
                return view.getScaleY();
            case 10:
                return view.getRotation();
            case 11:
                return view.getRotationX();
            default:
                return view.getRotationY();
        }
    }

    public final void q(View view, float f9) {
        switch (this.f265b) {
            case 2:
                view.setAlpha(f9);
                break;
            case NezukoMenu.$stable /* 8 */:
                view.setScaleX(f9);
                break;
            case 9:
                view.setScaleY(f9);
                break;
            case 10:
                view.setRotation(f9);
                break;
            case 11:
                view.setRotationX(f9);
                break;
            default:
                view.setRotationY(f9);
                break;
        }
    }
}
