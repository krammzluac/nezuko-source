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
import com.nezukosamp.game.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class h extends r {
    public static final String[] Q = {"android:visibility:visibility", "android:visibility:parent"};
    public int P;

    public h(int i9) {
        this.P = 3;
        if ((i9 & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.P = i9;
    }

    public static void I(y yVar) {
        int visibility = yVar.f10815b.getVisibility();
        HashMap map = yVar.f10814a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        View view = yVar.f10815b;
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r9 == 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r0.f10776e == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008a, code lost:
    
        if (r0.f10774c == 0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i0 K(y yVar, y yVar2) {
        i0 i0Var = new i0();
        i0Var.f10772a = false;
        i0Var.f10773b = false;
        ViewGroup viewGroup = null;
        if (yVar != null) {
            HashMap map = yVar.f10814a;
            if (map.containsKey("android:visibility:visibility")) {
                i0Var.f10774c = ((Integer) map.get("android:visibility:visibility")).intValue();
                i0Var.f10776e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                i0Var.f10774c = -1;
                i0Var.f10776e = null;
            }
        } else {
            i0Var.f10774c = -1;
            i0Var.f10776e = null;
        }
        if (yVar2 != null) {
            HashMap map2 = yVar2.f10814a;
            if (map2.containsKey("android:visibility:visibility")) {
                i0Var.f10775d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                viewGroup = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                i0Var.f10775d = -1;
            }
        } else {
            i0Var.f10775d = -1;
        }
        i0Var.f10777f = viewGroup;
        if (yVar != null && yVar2 != null) {
            int i9 = i0Var.f10774c;
            int i10 = i0Var.f10775d;
            if (i9 != i10 || i0Var.f10776e != i0Var.f10777f) {
                if (i9 != i10) {
                    if (i9 == 0) {
                        i0Var.f10773b = false;
                        i0Var.f10772a = true;
                    }
                } else if (i0Var.f10777f == null) {
                    i0Var.f10773b = false;
                    i0Var.f10772a = true;
                }
            }
        } else if (yVar == null && i0Var.f10775d == 0) {
            i0Var.f10773b = true;
            i0Var.f10772a = true;
        } else if (yVar2 == null) {
        }
        return i0Var;
    }

    public final ObjectAnimator J(View view, float f9, float f10) {
        if (f9 == f10) {
            return null;
        }
        a0.f10744a.n(view, f9);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, a0.f10745b, f10);
        objectAnimatorOfFloat.addListener(new androidx.recyclerview.widget.o(view));
        a(new g(this, 0, view));
        return objectAnimatorOfFloat;
    }

    @Override // y3.r
    public final void e(y yVar) {
        I(yVar);
    }

    @Override // y3.r
    public final void h(y yVar) {
        I(yVar);
        yVar.f10814a.put("android:fade:transitionAlpha", Float.valueOf(a0.f10744a.m(yVar.f10815b)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x022e  */
    @Override // y3.r
    public final Animator l(ViewGroup viewGroup, y yVar, y yVar2) {
        View view;
        boolean z;
        int i9;
        Object obj;
        View view2;
        boolean z8;
        boolean zIsAttachedToWindow;
        ViewGroup viewGroup2;
        int i10;
        Bitmap bitmapCreateBitmap;
        float f9;
        float fFloatValue;
        float f10;
        float fFloatValue2;
        ObjectAnimator objectAnimatorJ;
        Float f11;
        i0 i0VarK = K(yVar, yVar2);
        if (i0VarK.f10772a && (i0VarK.f10776e != null || i0VarK.f10777f != null)) {
            boolean z9 = false;
            if (i0VarK.f10773b) {
                if ((this.P & 1) != 1 || yVar2 == null) {
                    objectAnimatorJ = null;
                } else {
                    View view3 = yVar2.f10815b;
                    if (yVar == null) {
                        View view4 = (View) view3.getParent();
                        if (K(o(view4, false), r(view4, false)).f10772a) {
                            objectAnimatorJ = null;
                        }
                    }
                    float fFloatValue3 = (yVar == null || (f11 = (Float) yVar.f10814a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f11.floatValue();
                    objectAnimatorJ = J(view3, fFloatValue3 != 1.0f ? fFloatValue3 : 0.0f, 1.0f);
                }
                return objectAnimatorJ;
            }
            int i11 = i0VarK.f10775d;
            if ((this.P & 2) == 2 && yVar != null) {
                View view5 = yVar2 != null ? yVar2.f10815b : null;
                View view6 = yVar.f10815b;
                View view7 = (View) view6.getTag(R.id.save_overlay_view);
                if (view7 != null) {
                    yVar = yVar;
                    i9 = i11;
                    obj = "android:fade:transitionAlpha";
                    view2 = null;
                    z9 = true;
                } else {
                    if (view5 == null || view5.getParent() == null) {
                        if (view5 != null) {
                            view = null;
                            z = false;
                        } else {
                            view5 = null;
                            view = null;
                            z = true;
                        }
                    } else if (i11 == 4 || view6 == view5) {
                        view = view5;
                        view5 = null;
                        z = false;
                    } else {
                        view5 = null;
                        view = null;
                        z = true;
                    }
                    if (!z) {
                        i9 = i11;
                        obj = "android:fade:transitionAlpha";
                        view = view;
                        view7 = view5;
                        view2 = view;
                        z9 = false;
                    } else if (view6.getParent() == null) {
                        yVar = yVar;
                        i9 = i11;
                        obj = "android:fade:transitionAlpha";
                        view2 = view;
                        view7 = view6;
                    } else {
                        if (view6.getParent() instanceof View) {
                            View view8 = (View) view6.getParent();
                            if (K(r(view8, true), o(view8, true)).f10772a) {
                                i9 = i11;
                                obj = "android:fade:transitionAlpha";
                                view = view;
                                int id = view8.getId();
                                if (view8.getParent() == null && id != -1) {
                                    viewGroup.findViewById(id);
                                }
                            } else {
                                boolean z10 = x.f10811a;
                                Matrix matrix = new Matrix();
                                matrix.setTranslate(-view8.getScrollX(), -view8.getScrollY());
                                c0 c0Var = a0.f10744a;
                                c0Var.o(view6, matrix);
                                c0Var.p(viewGroup, matrix);
                                RectF rectF = new RectF(0.0f, 0.0f, view6.getWidth(), view6.getHeight());
                                matrix.mapRect(rectF);
                                int iRound = Math.round(rectF.left);
                                int iRound2 = Math.round(rectF.top);
                                int iRound3 = Math.round(rectF.right);
                                int iRound4 = Math.round(rectF.bottom);
                                ImageView imageView = new ImageView(view6.getContext());
                                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                                if (x.f10811a) {
                                    z8 = !view6.isAttachedToWindow();
                                    zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                } else {
                                    z8 = false;
                                    zIsAttachedToWindow = false;
                                }
                                boolean z11 = x.f10812b;
                                if (z11 && z8) {
                                    if (zIsAttachedToWindow) {
                                        ViewGroup viewGroup3 = (ViewGroup) view6.getParent();
                                        int iIndexOfChild = viewGroup3.indexOfChild(view6);
                                        viewGroup.getOverlay().add(view6);
                                        viewGroup2 = viewGroup3;
                                        i10 = iIndexOfChild;
                                    } else {
                                        i9 = i11;
                                        obj = "android:fade:transitionAlpha";
                                        view = view;
                                        bitmapCreateBitmap = null;
                                    }
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824));
                                    imageView.layout(iRound, iRound2, iRound3, iRound4);
                                    view7 = imageView;
                                } else {
                                    viewGroup2 = null;
                                    i10 = 0;
                                }
                                i9 = i11;
                                int iRound5 = Math.round(rectF.width());
                                int iRound6 = Math.round(rectF.height());
                                if (iRound5 <= 0 || iRound6 <= 0) {
                                    obj = "android:fade:transitionAlpha";
                                    bitmapCreateBitmap = null;
                                } else {
                                    obj = "android:fade:transitionAlpha";
                                    float fMin = Math.min(1.0f, 1048576.0f / (iRound5 * iRound6));
                                    int iRound7 = Math.round(iRound5 * fMin);
                                    int iRound8 = Math.round(iRound6 * fMin);
                                    matrix.postTranslate(-rectF.left, -rectF.top);
                                    matrix.postScale(fMin, fMin);
                                    if (x.f10813c) {
                                        Picture picture = new Picture();
                                        Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                        canvasBeginRecording.concat(matrix);
                                        view6.draw(canvasBeginRecording);
                                        picture.endRecording();
                                        bitmapCreateBitmap = Bitmap.createBitmap(picture);
                                    } else {
                                        bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                                        canvas.concat(matrix);
                                        view6.draw(canvas);
                                    }
                                }
                                if (z11 && z8) {
                                    viewGroup.getOverlay().remove(view6);
                                    viewGroup2.addView(view6, i10);
                                }
                                if (bitmapCreateBitmap != null) {
                                    imageView.setImageBitmap(bitmapCreateBitmap);
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824));
                                imageView.layout(iRound, iRound2, iRound3, iRound4);
                                view7 = imageView;
                            }
                            view2 = view;
                            z9 = false;
                        } else {
                            i9 = i11;
                            obj = "android:fade:transitionAlpha";
                            view = view;
                        }
                        view7 = view5;
                        view2 = view;
                        z9 = false;
                    }
                }
                HashMap map = yVar.f10814a;
                if (view7 != null) {
                    if (!z9) {
                        int[] iArr = (int[]) map.get("android:visibility:screenLocation");
                        int i12 = iArr[0];
                        int i13 = iArr[1];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view7.offsetLeftAndRight((i12 - iArr2[0]) - view7.getLeft());
                        view7.offsetTopAndBottom((i13 - iArr2[1]) - view7.getTop());
                        viewGroup.getOverlay().add(view7);
                    }
                    a0.f10744a.getClass();
                    Float f12 = (Float) map.get(obj);
                    if (f12 != null) {
                        fFloatValue2 = f12.floatValue();
                        f10 = 0.0f;
                    } else {
                        f10 = 0.0f;
                        fFloatValue2 = 1.0f;
                    }
                    ObjectAnimator objectAnimatorJ2 = J(view7, fFloatValue2, f10);
                    if (z9) {
                        return objectAnimatorJ2;
                    }
                    if (objectAnimatorJ2 == null) {
                        viewGroup.getOverlay().remove(view7);
                        return objectAnimatorJ2;
                    }
                    view6.setTag(R.id.save_overlay_view, view7);
                    a(new g0(this, viewGroup, view7, view6));
                    return objectAnimatorJ2;
                }
                Object obj2 = obj;
                if (view2 != null) {
                    int visibility = view2.getVisibility();
                    c0 c0Var2 = a0.f10744a;
                    c0Var2.l(view2, 0);
                    c0Var2.getClass();
                    Float f13 = (Float) map.get(obj2);
                    if (f13 != null) {
                        fFloatValue = f13.floatValue();
                        f9 = 0.0f;
                    } else {
                        f9 = 0.0f;
                        fFloatValue = 1.0f;
                    }
                    ObjectAnimator objectAnimatorJ3 = J(view2, fFloatValue, f9);
                    if (objectAnimatorJ3 != null) {
                        h0 h0Var = new h0(view2, i9);
                        objectAnimatorJ3.addListener(h0Var);
                        objectAnimatorJ3.addPauseListener(h0Var);
                        a(h0Var);
                    } else {
                        c0Var2.l(view2, visibility);
                    }
                    return objectAnimatorJ3;
                }
            }
        }
        return null;
    }

    @Override // y3.r
    public final /* bridge */ /* synthetic */ String[] q() {
        return Q;
    }

    @Override // y3.r
    public final boolean s(y yVar, y yVar2) {
        if (yVar == null && yVar2 == null) {
            return false;
        }
        if (yVar != null && yVar2 != null && yVar2.f10814a.containsKey("android:visibility:visibility") != yVar.f10814a.containsKey("android:visibility:visibility")) {
            return false;
        }
        i0 i0VarK = K(yVar, yVar2);
        if (i0VarK.f10772a) {
            return i0VarK.f10774c == 0 || i0VarK.f10775d == 0;
        }
        return false;
    }
}
