package kotlin;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import com.adyen.threeds2.R;
import h4.m;
import ir.c;
import ir.e;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import kr.h;
import l30.j0;
import z30.l;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: ix.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComposeInfoWindowAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lix/g;", "Lir/c$b;", "Lir/e;", "mapView", "Lkotlin/Function1;", "Lkr/h;", "Lix/a2;", "markerNodeFinder", "<init>", "(Lir/e;Lz30/l;)V", "marker", "Landroid/view/View;", "f", "(Lkr/h;)Landroid/view/View;", "c", "a", "Lir/e;", "b", "Lz30/l;", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2282g implements c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e mapView;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l<h, C2261a2> markerNodeFinder;

    /* JADX INFO: renamed from: ix.g$a */
    /* JADX INFO: compiled from: ComposeInfoWindowAdapter.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q<h, InterfaceC3901q, Integer, j0> f40160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f40161c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(q<? super h, ? super InterfaceC3901q, ? super Integer, j0> qVar, h hVar) {
            super(2);
            this.f40160b = qVar;
            this.f40161c = hVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 11) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(1508359207, i11, -1, "com.google.maps.android.compose.ComposeInfoWindowAdapter.getInfoContents.<anonymous>.<anonymous> (ComposeInfoWindowAdapter.kt:49)");
            }
            this.f40160b.invoke(this.f40161c, interfaceC3901q, 8);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.g$b */
    /* JADX INFO: compiled from: ComposeInfoWindowAdapter.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "(Lz3/q;I)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements p<InterfaceC3901q, Integer, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q<h, InterfaceC3901q, Integer, j0> f40162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f40163c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(q<? super h, ? super InterfaceC3901q, ? super Integer, j0> qVar, h hVar) {
            super(2);
            this.f40162b = qVar;
            this.f40163c = hVar;
        }

        public final void a(InterfaceC3901q interfaceC3901q, int i11) {
            if ((i11 & 11) == 2 && interfaceC3901q.k()) {
                interfaceC3901q.N();
                return;
            }
            if (C3804c0.m()) {
                C3804c0.q(-742372995, i11, -1, "com.google.maps.android.compose.ComposeInfoWindowAdapter.getInfoWindow.<anonymous>.<anonymous> (ComposeInfoWindowAdapter.kt:62)");
            }
            this.f40162b.invoke(this.f40163c, interfaceC3901q, 8);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ j0 invoke(InterfaceC3901q interfaceC3901q, Integer num) {
            a(interfaceC3901q, num.intValue());
            return j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2282g(e mapView, l<? super h, C2261a2> markerNodeFinder) {
        s.i(mapView, "mapView");
        s.i(markerNodeFinder, "markerNodeFinder");
        this.mapView = mapView;
        this.markerNodeFinder = markerNodeFinder;
    }

    @Override // ir.c.b
    public View c(h marker) {
        q<h, InterfaceC3901q, Integer, j0> qVarE;
        s.i(marker, "marker");
        C2261a2 c2261a2Invoke = this.markerNodeFinder.invoke(marker);
        if (c2261a2Invoke == null || (qVarE = c2261a2Invoke.e()) == null) {
            return null;
        }
        Context context = this.mapView.getContext();
        s.h(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(m.c(-742372995, true, new b(qVarE, marker)));
        C2294j0.d(this.mapView, composeView, null, c2261a2Invoke.getCompositionContext(), 2, null);
        return composeView;
    }

    @Override // ir.c.b
    public View f(h marker) {
        q<h, InterfaceC3901q, Integer, j0> qVarC;
        s.i(marker, "marker");
        C2261a2 c2261a2Invoke = this.markerNodeFinder.invoke(marker);
        if (c2261a2Invoke == null || (qVarC = c2261a2Invoke.c()) == null) {
            return null;
        }
        Context context = this.mapView.getContext();
        s.h(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(m.c(1508359207, true, new a(qVarC, marker)));
        C2294j0.d(this.mapView, composeView, null, c2261a2Invoke.getCompositionContext(), 2, null);
        return composeView;
    }
}
