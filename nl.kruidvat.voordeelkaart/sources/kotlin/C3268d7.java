package kotlin;

import com.adyen.threeds2.R;
import f40.k;
import f70.o0;
import i2.h0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import l6.e;
import n2.g3;
import q30.b;
import z30.p;

/* JADX INFO: renamed from: v3.d7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TabRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ1\u0010\u0012\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006\u001e"}, d2 = {"Lv3/d7;", "", "Ln2/g3;", "scrollState", "Lf70/o0;", "coroutineScope", "Li2/h0;", "", "animationSpec", "<init>", "(Ln2/g3;Lf70/o0;Li2/h0;)V", "Lv3/wa;", "Ll6/e;", "density", "", "edgeOffset", "", "tabPositions", "c", "(Lv3/wa;Ll6/e;ILjava/util/List;)I", "selectedTab", "Ll30/j0;", "d", "(Ll6/e;ILjava/util/List;I)V", "a", "Ln2/g3;", "b", "Lf70/o0;", "Li2/h0;", "Ljava/lang/Integer;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C3268d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final g3 scrollState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final o0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final h0<Float> animationSpec;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private Integer selectedTab;

    /* JADX INFO: renamed from: v3.d7$a */
    /* JADX INFO: compiled from: TabRow.kt */
    @f(c = "androidx.compose.material3.ScrollableTabData$onLaidOut$1$1", f = "TabRow.kt", l = {1156}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 0, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f77709a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f77711c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i11, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f77711c = i11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return C3268d7.this.new a(this.f77711c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = b.f();
            int i11 = this.f77709a;
            if (i11 == 0) {
                v.b(obj);
                g3 g3Var = C3268d7.this.scrollState;
                int i12 = this.f77711c;
                h0 h0Var = C3268d7.this.animationSpec;
                this.f77709a = 1;
                if (g3Var.o(i12, h0Var, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public C3268d7(g3 g3Var, o0 o0Var, h0<Float> h0Var) {
        this.scrollState = g3Var;
        this.coroutineScope = o0Var;
        this.animationSpec = h0Var;
    }

    private final int c(TabPosition tabPosition, e eVar, int i11, List<TabPosition> list) {
        int iO0 = eVar.O0(((TabPosition) u.E0(list)).c()) + i11;
        int iT = iO0 - this.scrollState.t();
        return k.n(eVar.O0(tabPosition.getLeft()) - ((iT / 2) - (eVar.O0(tabPosition.getWidth()) / 2)), 0, k.f(iO0 - iT, 0));
    }

    public final void d(e density, int edgeOffset, List<TabPosition> tabPositions, int selectedTab) {
        int iC;
        Integer num = this.selectedTab;
        if (num != null && num.intValue() == selectedTab) {
            return;
        }
        this.selectedTab = Integer.valueOf(selectedTab);
        TabPosition tabPosition = (TabPosition) u.v0(tabPositions, selectedTab);
        if (tabPosition == null || this.scrollState.u() == (iC = c(tabPosition, density, edgeOffset, tabPositions))) {
            return;
        }
        f70.k.d(this.coroutineScope, null, null, new a(iC, null), 3, null);
    }
}
