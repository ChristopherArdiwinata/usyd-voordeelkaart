package kotlin;

import android.content.Context;
import android.view.View;
import com.adyen.threeds2.R;
import ir.e;
import kotlin.AbstractC3818e0;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.InterfaceC2286h;
import kotlin.InterfaceC3810d;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: ix.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapComposeViewRender.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lir/e;", "Landroidx/compose/ui/platform/a;", "view", "Lkotlin/Function1;", "Landroid/view/View;", "Ll30/j0;", "onAddedToWindow", "Lz3/e0;", "parentContext", "c", "(Lir/e;Landroidx/compose/ui/platform/a;Lz30/l;Lz3/e0;)V", "Lix/h$a;", "e", "(Lir/e;Landroidx/compose/ui/platform/a;Lz3/e0;)Lix/h$a;", "Lix/c2;", "a", "(Lir/e;)Lix/c2;", "Lix/h;", "b", "(Lz3/q;I)Lix/h;", "maps-compose_release"}, k = 2, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2294j0 {

    /* JADX INFO: renamed from: ix.j0$a */
    /* JADX INFO: compiled from: MapComposeViewRender.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"ix/j0$a", "Lix/h;", "Landroidx/compose/ui/platform/a;", "view", "Lix/h$a;", "a", "(Landroidx/compose/ui/platform/a;)Lix/h$a;", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC2286h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f40187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC3818e0 f40188b;

        a(e eVar, AbstractC3818e0 abstractC3818e0) {
            this.f40187a = eVar;
            this.f40188b = abstractC3818e0;
        }

        @Override // kotlin.InterfaceC2286h
        public InterfaceC2286h.a a(androidx.compose.ui.platform.a view) {
            s.i(view, "view");
            return C2294j0.e(this.f40187a, view, this.f40188b);
        }
    }

    /* JADX INFO: renamed from: ix.j0$b */
    /* JADX INFO: compiled from: MapComposeViewRender.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"ix/j0$b", "Lix/h$a;", "Ll30/j0;", "d", "()V", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements InterfaceC2286h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C2269c2 f40189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.platform.a f40190b;

        b(C2269c2 c2269c2, androidx.compose.ui.platform.a aVar) {
            this.f40189a = c2269c2;
            this.f40190b = aVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            InterfaceC2286h.a.C0571a.a(this);
        }

        @Override // kotlin.InterfaceC2286h.a
        public void d() {
            this.f40189a.removeView(this.f40190b);
        }
    }

    private static final C2269c2 a(e eVar) {
        int i11 = C2281f2.f40157a;
        C2269c2 c2269c2 = (C2269c2) eVar.findViewById(i11);
        if (c2269c2 != null) {
            return c2269c2;
        }
        Context context = eVar.getContext();
        s.h(context, "getContext(...)");
        C2269c2 c2269c22 = new C2269c2(context);
        c2269c22.setId(i11);
        eVar.addView(c2269c22);
        return c2269c22;
    }

    public static final InterfaceC2286h b(InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.D(124209494);
        if (C3804c0.m()) {
            C3804c0.q(124209494, i11, -1, "com.google.maps.android.compose.rememberComposeUiViewRenderer (MapComposeViewRender.kt:70)");
        }
        InterfaceC3810d<?> interfaceC3810dL = interfaceC3901q.l();
        s.g(interfaceC3810dL, "null cannot be cast to non-null type com.google.maps.android.compose.MapApplier");
        e eVarK = ((C2341z) interfaceC3810dL).getMapView();
        AbstractC3818e0 abstractC3818e0E = C3873m.e(interfaceC3901q, 0);
        interfaceC3901q.D(2119739299);
        boolean zX = interfaceC3901q.X(abstractC3818e0E);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new a(eVarK, abstractC3818e0E);
            interfaceC3901q.w(objE);
        }
        a aVar = (a) objE;
        interfaceC3901q.W();
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.W();
        return aVar;
    }

    public static final void c(e eVar, androidx.compose.ui.platform.a view, l<? super View, j0> lVar, AbstractC3818e0 parentContext) {
        s.i(eVar, "<this>");
        s.i(view, "view");
        s.i(parentContext, "parentContext");
        InterfaceC2286h.a aVarE = e(eVar, view, parentContext);
        if (lVar != null) {
            try {
                lVar.invoke(view);
                j0 j0Var = j0.f45804a;
            } finally {
            }
        }
        v30.b.a(aVarE, null);
    }

    public static /* synthetic */ void d(e eVar, androidx.compose.ui.platform.a aVar, l lVar, AbstractC3818e0 abstractC3818e0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        c(eVar, aVar, lVar, abstractC3818e0);
    }

    public static final InterfaceC2286h.a e(e eVar, androidx.compose.ui.platform.a view, AbstractC3818e0 parentContext) {
        s.i(eVar, "<this>");
        s.i(view, "view");
        s.i(parentContext, "parentContext");
        C2269c2 c2269c2A = a(eVar);
        c2269c2A.addView(view);
        view.setParentCompositionContext(parentContext);
        return new b(c2269c2A, view);
    }
}
