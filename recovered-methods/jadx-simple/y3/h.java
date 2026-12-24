package y3;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.compose.ui.platform.m2;
import com.nezukosamp.game.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends r {
    public static final String[] Q = null;
    public int P;

    static {
        Q = new String[]{"android:visibility:visibility", "android:visibility:parent"};
    }

    public h(int r8) {
        this.P = 3;
        if ((r8 & (-4)) != 0) goto L7;
        this.P = r8;
        return;
    L7:
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    public static void I(y r8) {
        int r9 = r8.f10815b.getVisibility();
        HashMap r10 = r8.f10814a;
        r10.put("android:visibility:visibility", Integer.valueOf(r9));
        View r11 = r8.f10815b;
        r10.put("android:visibility:parent", r11.getParent());
        int[] r12 = new int[2];
        r11.getLocationOnScreen(r12);
        r10.put("android:visibility:screenLocation", r12);
    }

    public static i0 K(y r8, y r9) {
        i0 r10 = new i0();
        r10.f10772a = false;
        r10.f10773b = false;
        ViewGroup r11 = null;
        if (r8 == null) goto L7;
        HashMap r12 = r8.f10814a;
        if (r12.containsKey("android:visibility:visibility") == false) goto L7;
        r10.f10774c = ((Integer) r12.get("android:visibility:visibility")).intValue();
        r10.f10776e = (ViewGroup) r12.get("android:visibility:parent");
    L8:
        if (r9 == null) goto L13;
        HashMap r13 = r9.f10814a;
        if (r13.containsKey("android:visibility:visibility") == false) goto L13;
        r10.f10775d = ((Integer) r13.get("android:visibility:visibility")).intValue();
        r11 = (ViewGroup) r13.get("android:visibility:parent");
    L12:
        r10.f10777f = r11;
        if (r8 == null) goto L34;
        if (r9 == null) goto L34;
        int r14 = r10.f10774c;
        int r15 = r10.f10775d;
        if (r14 == r15) goto L20;
    L22:
        if (r14 == r15) goto L29;
        if (r14 != 0) goto L26;
    L24:
        r10.f10773b = false;
    L25:
        r10.f10772a = true;
    L42:
        return r10;
    L26:
        if (r15 != 0) goto L42;
    L27:
        r10.f10773b = true;
        goto L25
    L29:
        if (r10.f10777f == null) goto L24;
        if (r10.f10776e != null) goto L42;
    L20:
        if (r10.f10776e != r10.f10777f) goto L22;
    L34:
        if (r8 == null) goto L36;
    L38:
        if (r9 != null) goto L42;
        if (r10.f10774c != 0) goto L42;
    L36:
        if (r10.f10775d != 0) goto L38;
    L13:
        r10.f10775d = -1;
    L7:
        r10.f10774c = -1;
        r10.f10776e = null;
        goto L8
    }

    public final ObjectAnimator J(View r8, float r9, float r10) {
        if (r9 != r10) goto L6;
        return null;
    L6:
        a0.f10744a.n(r8, r9);
        ObjectAnimator r11 = ObjectAnimator.ofFloat(r8, a0.f10745b, new float[]{r10});
        r11.addListener(new androidx.recyclerview.widget.o(r8));
        a(new g(this, 0, r8));
        return r11;
    }

    @Override // y3.r
    public final void e(y r8) {
        I(r8);
    }

    @Override // y3.r
    public final void h(y r8) {
        I(r8);
        r8.f10814a.put("android:fade:transitionAlpha", Float.valueOf(a0.f10744a.m(r8.f10815b)));
    }

    @Override // y3.r
    public final Animator l(ViewGroup r23, y r24, y r25) {
        i0 r8 = K(r24, r25);
        if (r8.f10772a == false) goto L120;
        if (r8.f10776e == null) goto L7;
    L8:
        float r9 = 0.0f;
        boolean r10 = false;
        if (r8.f10773b == true) goto L11;
        int r11 = r8.f10775d;
        if ((this.P & 2) != 2) goto L120;
        if (r24 == null) goto L120;
        if (r25 == null) goto L37;
        View r12 = r25.f10815b;
    L38:
        View r13 = r24.f10815b;
        View r14 = (View) r13.getTag(R.id.save_overlay_view);
        if (r14 == null) goto L41;
        r24 = r24;
        int r19 = r11;
        Object r18 = "android:fade:transitionAlpha";
        View r15 = null;
        r10 = true;
    L95:
        HashMap r16 = r24.f10814a;
        if (r14 == null) goto L109;
        if (r10 == true) goto L99;
        int[] r17 = (int[]) r16.get("android:visibility:screenLocation");
        int r20 = r17[0];
        int r21 = r17[1];
        int[] r22 = new int[2];
        r23.getLocationOnScreen(r22);
        r14.offsetLeftAndRight((r20 - r22[0]) - r14.getLeft());
        r14.offsetTopAndBottom((r21 - r22[1]) - r14.getTop());
        r23.getOverlay().add(r14);
    L99:
        a0.f10744a.getClass();
        Float r26 = (Float) r16.get(r18);
        if (r26 == null) goto L103;
        float r27 = r26.floatValue();
        float r28 = 0.0f;
    L104:
        ObjectAnimator r29 = J(r14, r27, r28);
        if (r10 == true) goto L123;
        if (r29 != null) goto L108;
        r23.getOverlay().remove(r14);
        return r29;
    L108:
        r13.setTag(R.id.save_overlay_view, r14);
        a(new g0(this, r23, r14, r13));
        return r29;
    L123:
        return r29;
    L103:
        r28 = 0.0f;
        r27 = 1.0f;
        goto L104
    L109:
        Object r30 = r18;
        if (r15 == null) goto L120;
        int r31 = r15.getVisibility();
        c0 r32 = a0.f10744a;
        r32.l(r15, 0);
        r32.getClass();
        Float r33 = (Float) r16.get(r30);
        if (r33 == null) goto L114;
        float r34 = r33.floatValue();
        float r35 = 0.0f;
    L115:
        ObjectAnimator r36 = J(r15, r34, r35);
        if (r36 == null) goto L118;
        h0 r37 = new h0(r15, r19);
        r36.addListener(r37);
        r36.addPauseListener(r37);
        a(r37);
    L126:
        return r36;
    L118:
        r32.l(r15, r31);
        goto L126
    L114:
        r35 = 0.0f;
        r34 = 1.0f;
        goto L115
    L41:
        if (r12 != null) goto L43;
    L52:
        if (r12 != null) goto L53;
    L51:
        r12 = null;
        View r110 = null;
        boolean r111 = true;
    L54:
        if (r111 == true) goto L56;
    L93:
        r19 = r11;
        r18 = "android:fade:transitionAlpha";
        r110 = r110;
    L94:
        r14 = r12;
    L87:
        r15 = r110;
        r10 = false;
        goto L95
    L56:
        if (r13.getParent() != null) goto L59;
        r24 = r24;
        r19 = r11;
        r18 = "android:fade:transitionAlpha";
        r15 = r110;
        r14 = r13;
        goto L95
    L59:
        if ((r13.getParent() instanceof View) == false) goto L93;
        View r112 = (View) r13.getParent();
        if (K(r(r112, true), o(r112, true)).f10772a == true) goto L88;
        boolean r38 = x.f10811a;
        Matrix r39 = new Matrix();
        r39.setTranslate(-r112.getScrollX(), -r112.getScrollY());
        c0 r40 = a0.f10744a;
        r40.o(r13, r39);
        r40.p(r23, r39);
        RectF r41 = new RectF(0.0f, 0.0f, r13.getWidth(), r13.getHeight());
        r39.mapRect(r41);
        int r113 = Math.round(r41.left);
        int r114 = Math.round(r41.top);
        int r42 = Math.round(r41.right);
        int r115 = Math.round(r41.bottom);
        ImageView r116 = new ImageView(r13.getContext());
        r116.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (x.f10811a == false) goto L65;
        boolean r43 = !r13.isAttachedToWindow();
        boolean r117 = r23.isAttachedToWindow();
    L66:
        boolean r118 = x.f10812b;
        if (r118 == false) goto L72;
        if (r43 == false) goto L72;
        if (r117 == true) goto L71;
        r19 = r11;
        r18 = "android:fade:transitionAlpha";
        r110 = r110;
        Bitmap r44 = null;
    L84:
        if (r44 == null) goto L86;
        r116.setImageBitmap(r44);
    L86:
        r116.measure(View.MeasureSpec.makeMeasureSpec(r42 - r113, 1073741824), View.MeasureSpec.makeMeasureSpec(r115 - r114, 1073741824));
        r116.layout(r113, r114, r42, r115);
        r14 = r116;
        goto L87
    L71:
        ViewGroup r119 = (ViewGroup) r13.getParent();
        int r120 = r119.indexOfChild(r13);
        r23.getOverlay().add(r13);
        ViewGroup r121 = r119;
        int r122 = r120;
    L73:
        r19 = r11;
        int r45 = Math.round(r41.width());
        int r46 = Math.round(r41.height());
        if (r45 <= 0) goto L80;
        if (r46 <= 0) goto L80;
        r18 = "android:fade:transitionAlpha";
        float r47 = Math.min(1.0f, 1048576.0f / (r45 * r46));
        int r48 = Math.round(r45 * r47);
        int r49 = Math.round(r46 * r47);
        r39.postTranslate(-r41.left, -r41.top);
        r39.postScale(r47, r47);
        if (x.f10813c == false) goto L79;
        Picture r50 = new Picture();
        Canvas r51 = r50.beginRecording(r48, r49);
        r51.concat(r39);
        r13.draw(r51);
        r50.endRecording();
        r44 = m2.d(r50);
    L81:
        if (r118 == false) goto L84;
        if (r43 == false) goto L84;
        r23.getOverlay().remove(r13);
        r121.addView(r13, r122);
        goto L84
    L79:
        r44 = Bitmap.createBitmap(r48, r49, Bitmap.Config.ARGB_8888);
        Canvas r52 = new Canvas(r44);
        r52.concat(r39);
        r13.draw(r52);
    L80:
        r18 = "android:fade:transitionAlpha";
        r44 = null;
    L72:
        r121 = null;
        r122 = 0;
        goto L73
    L65:
        r43 = false;
        r117 = false;
        goto L66
    L88:
        r19 = r11;
        r18 = "android:fade:transitionAlpha";
        r110 = r110;
        int r53 = r112.getId();
        if (r112.getParent() != null) goto L94;
        if (r53 == (-1)) goto L94;
        r23.findViewById(r53);
        goto L94
    L53:
        r110 = null;
    L50:
        r111 = false;
        goto L54
    L43:
        if (r12.getParent() == null) goto L52;
        if (r11 == 4) goto L49;
        if (r13 != r12) goto L51;
    L49:
        r110 = r12;
        r12 = null;
        goto L50
    L37:
        r12 = null;
        goto L38
    L11:
        if ((this.P & 1) != 1) goto L18;
        if (r25 == null) goto L18;
        View r54 = r25.f10815b;
        if (r24 != null) goto L19;
        View r55 = (View) r54.getParent();
        if (K(o(r55, false), r(r55, false)).f10772a == true) goto L18;
    L19:
        if (r24 == null) goto L23;
        Float r56 = (Float) r24.f10814a.get("android:fade:transitionAlpha");
        if (r56 == null) goto L23;
        float r57 = r56.floatValue();
    L25:
        if (r57 == 1.0f) goto L28;
        r9 = r57;
    L28:
        ObjectAnimator r58 = J(r54, r9, 1.0f);
    L122:
        return r58;
    L23:
        r57 = 0.0f;
    L18:
        r58 = null;
        goto L122
    L7:
        if (r8.f10777f != null) goto L8;
    L120:
        return null;
    }

    @Override // y3.r
    public final /* bridge */ /* synthetic */ String[] q() {
        return Q;
    }

    @Override // y3.r
    public final boolean s(y r8, y r9) {
        if (r8 != null) goto L6;
        if (r9 != null) goto L6;
        return false;
    L6:
        if (r8 == null) goto L11;
        if (r9 == null) goto L11;
        if (r9.f10814a.containsKey("android:visibility:visibility") == r8.f10814a.containsKey("android:visibility:visibility")) goto L11;
        return false;
    L11:
        i0 r10 = K(r8, r9);
        if (r10.f10772a == true) goto L14;
        return false;
    L14:
        if (r10.f10774c != 0) goto L16;
    L17:
        return true;
    L16:
        if (r10.f10775d == 0) goto L17;
        return false;
    }
}
