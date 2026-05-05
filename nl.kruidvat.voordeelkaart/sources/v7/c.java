package v7;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* JADX INFO: compiled from: ViewDragHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Interpolator f80258x = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f80259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80260b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f80262d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float[] f80263e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float[] f80264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f80265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int[] f80266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f80267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f80268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f80269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private VelocityTracker f80270l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f80271m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f80272n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f80273o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f80274p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f80275q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OverScroller f80276r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC1180c f80277s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private View f80278t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f80279u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final ViewGroup f80280v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f80261c = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f80281w = new b();

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12 = f11 - 1.0f;
            return (f12 * f12 * f12 * f12 * f12) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.F(0);
        }
    }

    private c(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull AbstractC1180c abstractC1180c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC1180c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f80280v = viewGroup;
        this.f80277s = abstractC1180c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i11 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f80274p = i11;
        this.f80273o = i11;
        this.f80260b = viewConfiguration.getScaledTouchSlop();
        this.f80271m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f80272n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f80276r = new OverScroller(context, f80258x);
    }

    private void B() {
        this.f80270l.computeCurrentVelocity(1000, this.f80271m);
        n(e(this.f80270l.getXVelocity(this.f80261c), this.f80272n, this.f80271m), e(this.f80270l.getYVelocity(this.f80261c), this.f80272n, this.f80271m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [v7.c$c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void C(float f11, float f12, int i11) {
        boolean zC = c(f11, f12, i11, 1);
        ?? r02 = zC;
        if (c(f12, f11, i11, 4)) {
            r02 = (zC ? 1 : 0) | 4;
        }
        ?? r03 = r02;
        if (c(f11, f12, i11, 2)) {
            r03 = (r02 == true ? 1 : 0) | 2;
        }
        ?? r04 = r03;
        if (c(f12, f11, i11, 8)) {
            r04 = (r03 == true ? 1 : 0) | 8;
        }
        if (r04 != 0) {
            int[] iArr = this.f80267i;
            iArr[i11] = iArr[i11] | r04;
            this.f80277s.f(r04, i11);
        }
    }

    private void D(float f11, float f12, int i11) {
        q(i11);
        float[] fArr = this.f80262d;
        this.f80264f[i11] = f11;
        fArr[i11] = f11;
        float[] fArr2 = this.f80263e;
        this.f80265g[i11] = f12;
        fArr2[i11] = f12;
        this.f80266h[i11] = t((int) f11, (int) f12);
        this.f80269k |= 1 << i11;
    }

    private void E(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int pointerId = motionEvent.getPointerId(i11);
            if (y(pointerId)) {
                float x11 = motionEvent.getX(i11);
                float y11 = motionEvent.getY(i11);
                this.f80264f[pointerId] = x11;
                this.f80265g[pointerId] = y11;
            }
        }
    }

    private boolean c(float f11, float f12, int i11, int i12) {
        float fAbs = Math.abs(f11);
        float fAbs2 = Math.abs(f12);
        if ((this.f80266h[i11] & i12) == i12 && (this.f80275q & i12) != 0 && (this.f80268j[i11] & i12) != i12 && (this.f80267i[i11] & i12) != i12) {
            int i13 = this.f80260b;
            if (fAbs > i13 || fAbs2 > i13) {
                if (fAbs < fAbs2 * 0.5f && this.f80277s.g(i12)) {
                    int[] iArr = this.f80268j;
                    iArr[i11] = iArr[i11] | i12;
                    return false;
                }
                if ((this.f80267i[i11] & i12) == 0 && fAbs > this.f80260b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean d(View view, float f11, float f12) {
        if (view == null) {
            return false;
        }
        boolean z11 = this.f80277s.d(view) > 0;
        boolean z12 = this.f80277s.e(view) > 0;
        if (!z11 || !z12) {
            return z11 ? Math.abs(f11) > ((float) this.f80260b) : z12 && Math.abs(f12) > ((float) this.f80260b);
        }
        float f13 = (f11 * f11) + (f12 * f12);
        int i11 = this.f80260b;
        return f13 > ((float) (i11 * i11));
    }

    private float e(float f11, float f12, float f13) {
        float fAbs = Math.abs(f11);
        if (fAbs < f12) {
            return 0.0f;
        }
        return fAbs > f13 ? f11 > 0.0f ? f13 : -f13 : f11;
    }

    private int f(int i11, int i12, int i13) {
        int iAbs = Math.abs(i11);
        if (iAbs < i12) {
            return 0;
        }
        return iAbs > i13 ? i11 > 0 ? i13 : -i13 : i11;
    }

    private void g() {
        float[] fArr = this.f80262d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f80263e, 0.0f);
        Arrays.fill(this.f80264f, 0.0f);
        Arrays.fill(this.f80265g, 0.0f);
        Arrays.fill(this.f80266h, 0);
        Arrays.fill(this.f80267i, 0);
        Arrays.fill(this.f80268j, 0);
        this.f80269k = 0;
    }

    private void h(int i11) {
        if (this.f80262d == null || !x(i11)) {
            return;
        }
        this.f80262d[i11] = 0.0f;
        this.f80263e[i11] = 0.0f;
        this.f80264f[i11] = 0.0f;
        this.f80265g[i11] = 0.0f;
        this.f80266h[i11] = 0;
        this.f80267i[i11] = 0;
        this.f80268j[i11] = 0;
        this.f80269k = (~(1 << i11)) & this.f80269k;
    }

    private int i(int i11, int i12, int i13) {
        if (i11 == 0) {
            return 0;
        }
        int width = this.f80280v.getWidth();
        float f11 = width / 2;
        float fO = f11 + (o(Math.min(1.0f, Math.abs(i11) / width)) * f11);
        int iAbs = Math.abs(i12);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fO / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i11) / i13) + 1.0f) * 256.0f), 600);
    }

    private int j(View view, int i11, int i12, int i13, int i14) {
        float f11;
        float f12;
        float f13;
        float f14;
        int iF = f(i13, (int) this.f80272n, (int) this.f80271m);
        int iF2 = f(i14, (int) this.f80272n, (int) this.f80271m);
        int iAbs = Math.abs(i11);
        int iAbs2 = Math.abs(i12);
        int iAbs3 = Math.abs(iF);
        int iAbs4 = Math.abs(iF2);
        int i15 = iAbs3 + iAbs4;
        int i16 = iAbs + iAbs2;
        if (iF != 0) {
            f11 = iAbs3;
            f12 = i15;
        } else {
            f11 = iAbs;
            f12 = i16;
        }
        float f15 = f11 / f12;
        if (iF2 != 0) {
            f13 = iAbs4;
            f14 = i15;
        } else {
            f13 = iAbs2;
            f14 = i16;
        }
        return (int) ((i(i11, iF, this.f80277s.d(view)) * f15) + (i(i12, iF2, this.f80277s.e(view)) * (f13 / f14)));
    }

    public static c l(@NonNull ViewGroup viewGroup, float f11, @NonNull AbstractC1180c abstractC1180c) {
        c cVarM = m(viewGroup, abstractC1180c);
        cVarM.f80260b = (int) (cVarM.f80260b * (1.0f / f11));
        return cVarM;
    }

    public static c m(@NonNull ViewGroup viewGroup, @NonNull AbstractC1180c abstractC1180c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC1180c);
    }

    private void n(float f11, float f12) {
        this.f80279u = true;
        this.f80277s.l(this.f80278t, f11, f12);
        this.f80279u = false;
        if (this.f80259a == 1) {
            F(0);
        }
    }

    private float o(float f11) {
        return (float) Math.sin((f11 - 0.5f) * 0.47123894f);
    }

    private void p(int i11, int i12, int i13, int i14) {
        int left = this.f80278t.getLeft();
        int top = this.f80278t.getTop();
        if (i13 != 0) {
            i11 = this.f80277s.a(this.f80278t, i11, i13);
            ViewCompat.S(this.f80278t, i11 - left);
        }
        int i15 = i11;
        if (i14 != 0) {
            i12 = this.f80277s.b(this.f80278t, i12, i14);
            ViewCompat.T(this.f80278t, i12 - top);
        }
        int i16 = i12;
        if (i13 == 0 && i14 == 0) {
            return;
        }
        this.f80277s.k(this.f80278t, i15, i16, i15 - left, i16 - top);
    }

    private void q(int i11) {
        float[] fArr = this.f80262d;
        if (fArr == null || fArr.length <= i11) {
            int i12 = i11 + 1;
            float[] fArr2 = new float[i12];
            float[] fArr3 = new float[i12];
            float[] fArr4 = new float[i12];
            float[] fArr5 = new float[i12];
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            int[] iArr3 = new int[i12];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f80263e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f80264f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f80265g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f80266h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f80267i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f80268j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f80262d = fArr2;
            this.f80263e = fArr3;
            this.f80264f = fArr4;
            this.f80265g = fArr5;
            this.f80266h = iArr;
            this.f80267i = iArr2;
            this.f80268j = iArr3;
        }
    }

    private boolean s(int i11, int i12, int i13, int i14) {
        int left = this.f80278t.getLeft();
        int top = this.f80278t.getTop();
        int i15 = i11 - left;
        int i16 = i12 - top;
        if (i15 == 0 && i16 == 0) {
            this.f80276r.abortAnimation();
            F(0);
            return false;
        }
        this.f80276r.startScroll(left, top, i15, i16, j(this.f80278t, i15, i16, i13, i14));
        F(2);
        return true;
    }

    private int t(int i11, int i12) {
        int i13 = i11 < this.f80280v.getLeft() + this.f80273o ? 1 : 0;
        if (i12 < this.f80280v.getTop() + this.f80273o) {
            i13 |= 4;
        }
        if (i11 > this.f80280v.getRight() - this.f80273o) {
            i13 |= 2;
        }
        return i12 > this.f80280v.getBottom() - this.f80273o ? i13 | 8 : i13;
    }

    private boolean y(int i11) {
        if (x(i11)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i11 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public void A(@NonNull MotionEvent motionEvent) {
        int i11;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f80270l == null) {
            this.f80270l = VelocityTracker.obtain();
        }
        this.f80270l.addMovement(motionEvent);
        int i12 = 0;
        if (actionMasked == 0) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewR = r((int) x11, (int) y11);
            D(x11, y11, pointerId);
            K(viewR, pointerId);
            int i13 = this.f80266h[pointerId];
            int i14 = this.f80275q;
            if ((i13 & i14) != 0) {
                this.f80277s.h(i13 & i14, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f80259a == 1) {
                B();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f80259a == 1) {
                if (y(this.f80261c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f80261c);
                    float x12 = motionEvent.getX(iFindPointerIndex);
                    float y12 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f80264f;
                    int i15 = this.f80261c;
                    int i16 = (int) (x12 - fArr[i15]);
                    int i17 = (int) (y12 - this.f80265g[i15]);
                    p(this.f80278t.getLeft() + i16, this.f80278t.getTop() + i17, i16, i17);
                    E(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i12 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i12);
                if (y(pointerId2)) {
                    float x13 = motionEvent.getX(i12);
                    float y13 = motionEvent.getY(i12);
                    float f11 = x13 - this.f80262d[pointerId2];
                    float f12 = y13 - this.f80263e[pointerId2];
                    C(f11, f12, pointerId2);
                    if (this.f80259a != 1) {
                        View viewR2 = r((int) x13, (int) y13);
                        if (d(viewR2, f11, f12) && K(viewR2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i12++;
            }
            E(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f80259a == 1) {
                n(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x14 = motionEvent.getX(actionIndex);
            float y14 = motionEvent.getY(actionIndex);
            D(x14, y14, pointerId3);
            if (this.f80259a != 0) {
                if (w((int) x14, (int) y14)) {
                    K(this.f80278t, pointerId3);
                    return;
                }
                return;
            } else {
                K(r((int) x14, (int) y14), pointerId3);
                int i18 = this.f80266h[pointerId3];
                int i19 = this.f80275q;
                if ((i18 & i19) != 0) {
                    this.f80277s.h(i18 & i19, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f80259a == 1 && pointerId4 == this.f80261c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i12 >= pointerCount2) {
                    i11 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i12);
                if (pointerId5 != this.f80261c) {
                    View viewR3 = r((int) motionEvent.getX(i12), (int) motionEvent.getY(i12));
                    View view = this.f80278t;
                    if (viewR3 == view && K(view, pointerId5)) {
                        i11 = this.f80261c;
                        break;
                    }
                }
                i12++;
            }
            if (i11 == -1) {
                B();
            }
        }
        h(pointerId4);
    }

    void F(int i11) {
        this.f80280v.removeCallbacks(this.f80281w);
        if (this.f80259a != i11) {
            this.f80259a = i11;
            this.f80277s.j(i11);
            if (this.f80259a == 0) {
                this.f80278t = null;
            }
        }
    }

    public void G(int i11) {
        this.f80275q = i11;
    }

    public boolean H(int i11, int i12) {
        if (this.f80279u) {
            return s(i11, i12, (int) this.f80270l.getXVelocity(this.f80261c), (int) this.f80270l.getYVelocity(this.f80261c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean I(@androidx.annotation.NonNull android.view.MotionEvent r18) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.c.I(android.view.MotionEvent):boolean");
    }

    public boolean J(@NonNull View view, int i11, int i12) {
        this.f80278t = view;
        this.f80261c = -1;
        boolean zS = s(i11, i12, 0, 0);
        if (!zS && this.f80259a == 0 && this.f80278t != null) {
            this.f80278t = null;
        }
        return zS;
    }

    boolean K(View view, int i11) {
        if (view == this.f80278t && this.f80261c == i11) {
            return true;
        }
        if (view == null || !this.f80277s.m(view, i11)) {
            return false;
        }
        this.f80261c = i11;
        b(view, i11);
        return true;
    }

    public void a() {
        this.f80261c = -1;
        g();
        VelocityTracker velocityTracker = this.f80270l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f80270l = null;
        }
    }

    public void b(@NonNull View view, int i11) {
        if (view.getParent() == this.f80280v) {
            this.f80278t = view;
            this.f80261c = i11;
            this.f80277s.i(view, i11);
            F(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f80280v + ")");
    }

    public boolean k(boolean z11) {
        if (this.f80259a == 2) {
            boolean zComputeScrollOffset = this.f80276r.computeScrollOffset();
            int currX = this.f80276r.getCurrX();
            int currY = this.f80276r.getCurrY();
            int left = currX - this.f80278t.getLeft();
            int top = currY - this.f80278t.getTop();
            if (left != 0) {
                ViewCompat.S(this.f80278t, left);
            }
            if (top != 0) {
                ViewCompat.T(this.f80278t, top);
            }
            if (left != 0 || top != 0) {
                this.f80277s.k(this.f80278t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f80276r.getFinalX() && currY == this.f80276r.getFinalY()) {
                this.f80276r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z11) {
                    this.f80280v.post(this.f80281w);
                } else {
                    F(0);
                }
            }
        }
        return this.f80259a == 2;
    }

    public View r(int i11, int i12) {
        for (int childCount = this.f80280v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f80280v.getChildAt(this.f80277s.c(childCount));
            if (i11 >= childAt.getLeft() && i11 < childAt.getRight() && i12 >= childAt.getTop() && i12 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public int u() {
        return this.f80260b;
    }

    public int v() {
        return this.f80259a;
    }

    public boolean w(int i11, int i12) {
        return z(this.f80278t, i11, i12);
    }

    public boolean x(int i11) {
        return ((1 << i11) & this.f80269k) != 0;
    }

    public boolean z(View view, int i11, int i12) {
        return view != null && i11 >= view.getLeft() && i11 < view.getRight() && i12 >= view.getTop() && i12 < view.getBottom();
    }

    /* JADX INFO: renamed from: v7.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewDragHelper.java */
    public static abstract class AbstractC1180c {
        public abstract int a(@NonNull View view, int i11, int i12);

        public int b(@NonNull View view, int i11, int i12) {
            return 0;
        }

        public int d(@NonNull View view) {
            return 0;
        }

        public int e(@NonNull View view) {
            return 0;
        }

        public boolean g(int i11) {
            return false;
        }

        public abstract void l(@NonNull View view, float f11, float f12);

        public abstract boolean m(@NonNull View view, int i11);

        public int c(int i11) {
            return i11;
        }

        public void j(int i11) {
        }

        public void f(int i11, int i12) {
        }

        public void h(int i11, int i12) {
        }

        public void i(@NonNull View view, int i11) {
        }

        public void k(@NonNull View view, int i11, int i12, int i13, int i14) {
        }
    }
}
