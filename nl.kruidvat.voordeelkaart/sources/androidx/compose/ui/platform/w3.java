package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.h2;
import com.adyen.threeds2.R;
import java.util.Collections;
import java.util.WeakHashMap;
import kotlin.AbstractC3788a;
import kotlin.AbstractC3818e0;
import kotlin.C3846i0;
import kotlin.InterfaceC3811d0;
import kotlin.InterfaceC3838h;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: Wrapper.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\f\u001a\u00020\u000b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0015"}, d2 = {"Ln5/j0;", "container", "Lz3/a;", "a", "(Ln5/j0;)Lz3/a;", "Landroidx/compose/ui/platform/a;", "Lz3/e0;", "parent", "Lkotlin/Function0;", "Ll30/j0;", "content", "Lz3/d0;", "c", "(Landroidx/compose/ui/platform/a;Lz3/e0;Lz30/p;)Lz3/d0;", "Landroidx/compose/ui/platform/r;", "owner", "b", "(Landroidx/compose/ui/platform/r;Lz3/e0;Lz30/p;)Lz3/d0;", "Landroid/view/ViewGroup$LayoutParams;", "Landroid/view/ViewGroup$LayoutParams;", "DefaultLayoutParams", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ViewGroup.LayoutParams f4971a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX INFO: compiled from: Wrapper.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final /* synthetic */ class a implements h2.a, kotlin.jvm.internal.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC3818e0 f4972a;

        a(AbstractC3818e0 abstractC3818e0) {
            this.f4972a = abstractC3818e0;
        }

        @Override // androidx.compose.ui.platform.h2.a
        public final InterfaceC3838h a(z30.a<l30.j0> aVar) {
            return this.f4972a.w(aVar);
        }

        @Override // kotlin.jvm.internal.m
        public final l30.i<?> c() {
            return new kotlin.jvm.internal.p(1, this.f4972a, AbstractC3818e0.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof h2.a) && (obj instanceof kotlin.jvm.internal.m)) {
                return kotlin.jvm.internal.s.e(c(), ((kotlin.jvm.internal.m) obj).c());
            }
            return false;
        }

        public final int hashCode() {
            return c().hashCode();
        }
    }

    public static final AbstractC3788a<n5.j0> a(n5.j0 j0Var) {
        return new n5.k2(j0Var);
    }

    private static final InterfaceC3811d0 b(r rVar, AbstractC3818e0 abstractC3818e0, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
        if (y1.b()) {
            int i11 = o4.o.L;
            if (rVar.getTag(i11) == null) {
                rVar.setTag(i11, Collections.newSetFromMap(new WeakHashMap()));
            }
        }
        View view = rVar.getView();
        int i12 = o4.o.M;
        Object tag = view.getTag(i12);
        u3 u3Var = tag instanceof u3 ? (u3) tag : null;
        if (u3Var == null) {
            u3Var = new u3(rVar, C3846i0.a(new n5.k2(rVar.getRoot()), abstractC3818e0));
            rVar.getView().setTag(i12, u3Var);
        }
        u3Var.z(pVar);
        if (!kotlin.jvm.internal.s.e(rVar.getCoroutineContext(), abstractC3818e0.getEffectCoroutineContext())) {
            rVar.setCoroutineContext(abstractC3818e0.getEffectCoroutineContext());
        }
        rVar.setFrameEndScheduler$ui(new a(abstractC3818e0));
        return u3Var;
    }

    public static final InterfaceC3811d0 c(androidx.compose.ui.platform.a aVar, AbstractC3818e0 abstractC3818e0, z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar) {
        r1.f4805a.b();
        r rVar = null;
        if (aVar.getChildCount() > 0) {
            View childAt = aVar.getChildAt(0);
            if (childAt instanceof r) {
                rVar = (r) childAt;
            }
        } else {
            aVar.removeAllViews();
        }
        if (rVar == null) {
            rVar = new r(aVar.getContext(), abstractC3818e0.getEffectCoroutineContext());
            aVar.addView(rVar.getView(), f4971a);
        }
        return b(rVar, abstractC3818e0, pVar);
    }
}
