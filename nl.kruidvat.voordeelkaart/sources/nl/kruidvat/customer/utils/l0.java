package nl.kruidvat.customer.utils;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnapToBlock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 D2\u00020\u0001:\u0003\u0017\u001cEB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u0010/\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010,R\u0016\u00100\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010,R\u0016\u00102\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010,R\u0018\u00105\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010,R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010C\u001a\b\u0018\u00010@R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006F"}, d2 = {"Lnl/kruidvat/customer/utils/l0;", "Landroidx/recyclerview/widget/v;", "", "maxFlingBlocks", "<init>", "(I)V", "Landroidx/recyclerview/widget/RecyclerView$q;", "layoutManager", "Ll30/j0;", "z", "(Landroidx/recyclerview/widget/RecyclerView$q;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "v", "(Landroidx/recyclerview/widget/LinearLayoutManager;)I", "y", "x", "(Landroidx/recyclerview/widget/RecyclerView$q;)I", "trialPosition", "A", "(I)I", "B", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "b", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/view/View;", "targetView", "", "c", "(Landroidx/recyclerview/widget/RecyclerView$q;Landroid/view/View;)[I", "velocityX", "velocityY", "g", "(Landroidx/recyclerview/widget/RecyclerView$q;II)I", "f", "(Landroidx/recyclerview/widget/RecyclerView$q;)Landroid/view/View;", "Landroidx/recyclerview/widget/m;", "w", "(Landroidx/recyclerview/widget/RecyclerView$q;)Landroidx/recyclerview/widget/m;", "Lnl/kruidvat/customer/utils/l0$c;", "callback", m20.a.f49006c, "(Lnl/kruidvat/customer/utils/l0$c;)V", "d", "I", "e", "Landroidx/recyclerview/widget/RecyclerView;", "blocksize", "maxPositionsToMove", "h", "itemDimension", "i", "Lnl/kruidvat/customer/utils/l0$c;", "snapBlockCallback", "j", "priorFirstPosition", "Landroid/widget/Scroller;", "k", "Landroid/widget/Scroller;", "scroller", "Landroidx/recyclerview/widget/q;", "l", "Landroidx/recyclerview/widget/q;", "orientationHelper", "Lnl/kruidvat/customer/utils/l0$b;", "m", "Lnl/kruidvat/customer/utils/l0$b;", "layoutDirectionHelper", "n", "a", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l0 extends androidx.recyclerview.widget.v {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f54853o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Interpolator f54854p = new Interpolator() { // from class: nl.kruidvat.customer.utils.k0
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f11) {
            return l0.C(f11);
        }
    };

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f54855q = 100.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f54856r = "SnapToBlock";

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int maxFlingBlocks;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int blocksize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int maxPositionsToMove;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int itemDimension;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private c snapBlockCallback;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int priorFirstPosition = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Scroller scroller;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private androidx.recyclerview.widget.q orientationHelper;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private b layoutDirectionHelper;

    /* JADX INFO: compiled from: SnapToBlock.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lnl/kruidvat/customer/utils/l0$c;", "", "", "snapPosition", "Ll30/j0;", "a", "(I)V", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface c {
        void a(int snapPosition);

        void b(int snapPosition);
    }

    /* JADX INFO: compiled from: SnapToBlock.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"nl/kruidvat/customer/utils/l0$d", "Landroidx/recyclerview/widget/m;", "Landroid/view/View;", "targetView", "Landroidx/recyclerview/widget/RecyclerView$c0;", "state", "Landroidx/recyclerview/widget/RecyclerView$b0$a;", "action", "Ll30/j0;", "o", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$c0;Landroidx/recyclerview/widget/RecyclerView$b0$a;)V", "Landroid/util/DisplayMetrics;", "displayMetrics", "", "v", "(Landroid/util/DisplayMetrics;)F", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends androidx.recyclerview.widget.m {
        d(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.m, androidx.recyclerview.widget.RecyclerView.b0
        protected void o(View targetView, RecyclerView.c0 state, RecyclerView.b0.a action) {
            kotlin.jvm.internal.s.i(targetView, "targetView");
            kotlin.jvm.internal.s.i(state, "state");
            kotlin.jvm.internal.s.i(action, "action");
            l0 l0Var = l0.this;
            RecyclerView recyclerView = l0Var.recyclerView;
            kotlin.jvm.internal.s.f(recyclerView);
            RecyclerView.q layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.s.f(layoutManager);
            int[] iArrC = l0Var.c(layoutManager, targetView);
            int i11 = iArrC[0];
            int i12 = iArrC[1];
            int iW = w(Math.max(Math.abs(i11), Math.abs(i12)));
            if (iW > 0) {
                action.d(i11, i12, iW, l0.f54854p);
            }
        }

        @Override // androidx.recyclerview.widget.m
        protected float v(DisplayMetrics displayMetrics) {
            kotlin.jvm.internal.s.i(displayMetrics, "displayMetrics");
            return l0.f54855q / displayMetrics.densityDpi;
        }
    }

    public l0(int i11) {
        this.maxFlingBlocks = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A(int trialPosition) {
        return trialPosition - (trialPosition % this.blocksize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int B(int trialPosition) {
        return A((trialPosition + this.blocksize) - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float C(float f11) {
        float f12 = f11 - 1.0f;
        return (f12 * f12 * f12) + 1.0f;
    }

    private final int v(LinearLayoutManager layoutManager) {
        int iI2;
        z(layoutManager);
        int iM2 = layoutManager.m2();
        if (iM2 == -1) {
            return -1;
        }
        y(layoutManager);
        if (iM2 >= this.priorFirstPosition) {
            iI2 = layoutManager.i2();
            if (iI2 == -1 || iI2 % this.blocksize != 0) {
                iI2 = A(this.blocksize + iM2);
            }
        } else {
            int iA = A(iM2);
            if (layoutManager.R(iA) == null) {
                b bVar = this.layoutDirectionHelper;
                kotlin.jvm.internal.s.f(bVar);
                int[] iArrA = bVar.a(layoutManager, iA);
                RecyclerView recyclerView = this.recyclerView;
                kotlin.jvm.internal.s.f(recyclerView);
                recyclerView.y1(iArrA[0], iArrA[1], f54854p);
            }
            iI2 = iA;
        }
        this.priorFirstPosition = iM2;
        return iI2;
    }

    private final int x(RecyclerView.q layoutManager) {
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            return gridLayoutManager.v3();
        }
        return 1;
    }

    private final void y(RecyclerView.q layoutManager) {
        View viewX;
        if (this.itemDimension == 0 && (viewX = layoutManager.X(0)) != null) {
            if (layoutManager.z()) {
                this.itemDimension = viewX.getWidth();
                int iX = x(layoutManager);
                RecyclerView recyclerView = this.recyclerView;
                kotlin.jvm.internal.s.f(recyclerView);
                this.blocksize = iX * (recyclerView.getWidth() / this.itemDimension);
            } else if (layoutManager.A()) {
                this.itemDimension = viewX.getHeight();
                int iX2 = x(layoutManager);
                RecyclerView recyclerView2 = this.recyclerView;
                kotlin.jvm.internal.s.f(recyclerView2);
                this.blocksize = iX2 * (recyclerView2.getHeight() / this.itemDimension);
            }
            this.maxPositionsToMove = this.blocksize * this.maxFlingBlocks;
        }
    }

    private final void z(RecyclerView.q layoutManager) {
        if (this.layoutDirectionHelper == null) {
            if (layoutManager.z()) {
                this.layoutDirectionHelper = new b();
            } else if (layoutManager.A()) {
                this.layoutDirectionHelper = new b(false);
            }
        }
    }

    public final void D(c callback) {
        this.snapBlockCallback = callback;
    }

    @Override // androidx.recyclerview.widget.v
    public void b(RecyclerView recyclerView) throws IllegalStateException {
        androidx.recyclerview.widget.q qVarC;
        if (recyclerView != null) {
            this.recyclerView = recyclerView;
            RecyclerView.q layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.s.g(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager.z()) {
                qVarC = androidx.recyclerview.widget.q.a(linearLayoutManager);
            } else {
                if (!linearLayoutManager.A()) {
                    throw new IllegalStateException("RecyclerView must be scrollable");
                }
                qVarC = androidx.recyclerview.widget.q.c(linearLayoutManager);
            }
            this.orientationHelper = qVarC;
            RecyclerView recyclerView2 = this.recyclerView;
            kotlin.jvm.internal.s.f(recyclerView2);
            this.scroller = new Scroller(recyclerView2.getContext(), f54854p);
            y(linearLayoutManager);
        }
        super.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.v
    public int[] c(RecyclerView.q layoutManager, View targetView) {
        kotlin.jvm.internal.s.i(layoutManager, "layoutManager");
        kotlin.jvm.internal.s.i(targetView, "targetView");
        int[] iArr = new int[2];
        z(layoutManager);
        if (layoutManager.z()) {
            b bVar = this.layoutDirectionHelper;
            kotlin.jvm.internal.s.f(bVar);
            iArr[0] = bVar.c(targetView);
        }
        if (layoutManager.A()) {
            b bVar2 = this.layoutDirectionHelper;
            kotlin.jvm.internal.s.f(bVar2);
            iArr[1] = bVar2.c(targetView);
        }
        c cVar = this.snapBlockCallback;
        if (cVar != null) {
            if (iArr[0] == 0 && iArr[1] == 0) {
                kotlin.jvm.internal.s.f(cVar);
                cVar.b(layoutManager.r0(targetView));
                return iArr;
            }
            kotlin.jvm.internal.s.f(cVar);
            cVar.a(layoutManager.r0(targetView));
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.v
    public View f(RecyclerView.q layoutManager) {
        kotlin.jvm.internal.s.i(layoutManager, "layoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iV = v(linearLayoutManager);
        View viewR = iV == -1 ? null : linearLayoutManager.R(iV);
        if (viewR == null) {
            Log.d(f54856r, "<<<<findSnapView is returning null!");
        }
        Log.d(f54856r, "<<<<findSnapView snapos=" + iV);
        return viewR;
    }

    @Override // androidx.recyclerview.widget.v
    public int g(RecyclerView.q layoutManager, int velocityX, int velocityY) {
        kotlin.jvm.internal.s.i(layoutManager, "layoutManager");
        z(layoutManager);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        y(layoutManager);
        Scroller scroller = this.scroller;
        kotlin.jvm.internal.s.f(scroller);
        scroller.fling(0, 0, velocityX, velocityY, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (velocityX != 0) {
            b bVar = this.layoutDirectionHelper;
            kotlin.jvm.internal.s.f(bVar);
            Scroller scroller2 = this.scroller;
            kotlin.jvm.internal.s.f(scroller2);
            return bVar.b(linearLayoutManager, scroller2.getFinalX(), this.itemDimension);
        }
        if (velocityY == 0) {
            return -1;
        }
        b bVar2 = this.layoutDirectionHelper;
        kotlin.jvm.internal.s.f(bVar2);
        Scroller scroller3 = this.scroller;
        kotlin.jvm.internal.s.f(scroller3);
        return bVar2.b(linearLayoutManager, scroller3.getFinalY(), this.itemDimension);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.recyclerview.widget.v
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public androidx.recyclerview.widget.m d(RecyclerView.q layoutManager) {
        kotlin.jvm.internal.s.i(layoutManager, "layoutManager");
        if (!(layoutManager instanceof RecyclerView.b0.b)) {
            return null;
        }
        RecyclerView recyclerView = this.recyclerView;
        kotlin.jvm.internal.s.f(recyclerView);
        return new d(recyclerView.getContext());
    }

    /* JADX INFO: compiled from: SnapToBlock.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\r\b\u0082\u0004\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001a¨\u0006\u001c"}, d2 = {"Lnl/kruidvat/customer/utils/l0$b;", "", "<init>", "(Lnl/kruidvat/customer/utils/l0;)V", "", "isRTL", "(Lnl/kruidvat/customer/utils/l0;Z)V", "Landroid/view/View;", "targetView", "", "c", "(Landroid/view/View;)I", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "targetPos", "", "a", "(Landroidx/recyclerview/widget/LinearLayoutManager;I)[I", "llm", "scroll", "itemSize", "b", "(Landroidx/recyclerview/widget/LinearLayoutManager;II)I", "velocityNegative", "d", "(Z)Z", "Z", "mIsRTL", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final boolean mIsRTL;

        public b() {
            RecyclerView recyclerView = l0.this.recyclerView;
            kotlin.jvm.internal.s.g(recyclerView, "null cannot be cast to non-null type android.view.View");
            this.mIsRTL = ViewCompat.y(recyclerView) == 1;
        }

        public final int[] a(LinearLayoutManager layoutManager, int targetPos) {
            View viewR;
            kotlin.jvm.internal.s.i(layoutManager, "layoutManager");
            int[] iArr = new int[2];
            int iM2 = layoutManager.m2();
            if (layoutManager.z() && targetPos <= iM2) {
                if (this.mIsRTL) {
                    View viewR2 = layoutManager.R(layoutManager.o2());
                    androidx.recyclerview.widget.q qVar = l0.this.orientationHelper;
                    kotlin.jvm.internal.s.f(qVar);
                    iArr[0] = qVar.d(viewR2) + ((iM2 - targetPos) * l0.this.itemDimension);
                } else {
                    View viewR3 = layoutManager.R(iM2);
                    androidx.recyclerview.widget.q qVar2 = l0.this.orientationHelper;
                    kotlin.jvm.internal.s.f(qVar2);
                    iArr[0] = qVar2.g(viewR3) - ((iM2 - targetPos) * l0.this.itemDimension);
                }
            }
            if (layoutManager.A() && targetPos <= iM2 && (viewR = layoutManager.R(iM2)) != null) {
                iArr[1] = viewR.getTop() - ((iM2 - targetPos) * l0.this.itemDimension);
            }
            return iArr;
        }

        public final int b(LinearLayoutManager llm, int scroll, int itemSize) {
            kotlin.jvm.internal.s.i(llm, "llm");
            int iB = l0.this.B(Math.abs(scroll) / itemSize);
            if (iB < l0.this.blocksize) {
                iB = l0.this.blocksize;
            } else if (iB > l0.this.maxPositionsToMove) {
                iB = l0.this.maxPositionsToMove;
            }
            if (scroll < 0) {
                iB *= -1;
            }
            if (this.mIsRTL) {
                iB *= -1;
            }
            b bVar = l0.this.layoutDirectionHelper;
            kotlin.jvm.internal.s.f(bVar);
            return (bVar.d(scroll < 0) ? l0.this.A(llm.m2()) : l0.this.A(llm.o2())) + iB;
        }

        public final int c(View targetView) {
            kotlin.jvm.internal.s.i(targetView, "targetView");
            if (!this.mIsRTL) {
                androidx.recyclerview.widget.q qVar = l0.this.orientationHelper;
                kotlin.jvm.internal.s.f(qVar);
                return qVar.g(targetView);
            }
            androidx.recyclerview.widget.q qVar2 = l0.this.orientationHelper;
            kotlin.jvm.internal.s.f(qVar2);
            int iD = qVar2.d(targetView);
            RecyclerView recyclerView = l0.this.recyclerView;
            kotlin.jvm.internal.s.f(recyclerView);
            return iD - recyclerView.getWidth();
        }

        public final boolean d(boolean velocityNegative) {
            return this.mIsRTL ? velocityNegative : !velocityNegative;
        }

        public b(boolean z11) {
            this.mIsRTL = z11;
        }
    }
}
