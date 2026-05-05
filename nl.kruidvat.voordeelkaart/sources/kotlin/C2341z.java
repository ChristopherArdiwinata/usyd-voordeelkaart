package kotlin;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ir.c;
import ir.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC3788a;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import kr.d;
import kr.h;
import kr.k;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: ix.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapApplier.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010!\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J'\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lix/z;", "Lz3/a;", "Lix/l0;", "Lir/c;", "map", "Lir/e;", "mapView", "Lix/b0;", "mapClickListeners", "<init>", "(Lir/c;Lir/e;Lix/b0;)V", "Ll30/j0;", "n", "()V", "", "index", "instance", i.f21760u, "(ILix/l0;)V", "M", "from", "to", "count", "c", "(III)V", "b", "(II)V", i.f21753n, "e", "Lir/c;", "I", "()Lir/c;", "f", "Lir/e;", "K", "()Lir/e;", "g", "Lix/b0;", "J", "()Lix/b0;", "", "h", "Ljava/util/List;", "decorations", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2341z extends AbstractC3788a<InterfaceC2300l0> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final c map;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final e mapView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final C2263b0 mapClickListeners;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<InterfaceC2300l0> decorations;

    /* JADX INFO: renamed from: ix.z$a */
    /* JADX INFO: compiled from: MapApplier.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkr/h;", "marker", "Lix/a2;", "a", "(Lkr/h;)Lix/a2;"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements l<h, C2261a2> {
        a() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2261a2 invoke(h marker) {
            Object next;
            s.i(marker, "marker");
            Iterator it = C2341z.this.decorations.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                InterfaceC2300l0 interfaceC2300l0 = (InterfaceC2300l0) next;
                if ((interfaceC2300l0 instanceof C2261a2) && s.e(((C2261a2) interfaceC2300l0).getMarker(), marker)) {
                    break;
                }
            }
            return (C2261a2) next;
        }
    }

    /* JADX INFO: renamed from: ix.z$b */
    /* JADX INFO: compiled from: MapApplier.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"ix/z$b", "Lir/c$q;", "Lkr/h;", "marker", "Ll30/j0;", "a", "(Lkr/h;)V", "g", "b", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements c.q {

        /* JADX INFO: renamed from: ix.z$b$a */
        /* JADX INFO: compiled from: MapApplier.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkr/h;", "it", "Ll30/j0;", "a", "(Lkr/h;)V"}, k = 3, mv = {1, 9, 0})
        static final class a extends u implements l<h, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2261a2 f40398b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2261a2 c2261a2) {
                super(1);
                this.f40398b = c2261a2;
            }

            public final void a(h it) {
                s.i(it, "it");
                C2265b2 markerState = this.f40398b.getMarkerState();
                LatLng latLngA = it.a();
                s.h(latLngA, "getPosition(...)");
                markerState.e(latLngA);
                this.f40398b.getMarkerState().c(EnumC2293j.DRAG);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(h hVar) {
                a(hVar);
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: ix.z$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MapApplier.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkr/h;", "it", "Ll30/j0;", "a", "(Lkr/h;)V"}, k = 3, mv = {1, 9, 0})
        static final class C0573b extends u implements l<h, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2261a2 f40399b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0573b(C2261a2 c2261a2) {
                super(1);
                this.f40399b = c2261a2;
            }

            public final void a(h it) {
                s.i(it, "it");
                C2265b2 markerState = this.f40399b.getMarkerState();
                LatLng latLngA = it.a();
                s.h(latLngA, "getPosition(...)");
                markerState.e(latLngA);
                this.f40399b.getMarkerState().c(EnumC2293j.END);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(h hVar) {
                a(hVar);
                return j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: ix.z$b$c */
        /* JADX INFO: compiled from: MapApplier.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkr/h;", "it", "Ll30/j0;", "a", "(Lkr/h;)V"}, k = 3, mv = {1, 9, 0})
        static final class c extends u implements l<h, j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ C2261a2 f40400b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(C2261a2 c2261a2) {
                super(1);
                this.f40400b = c2261a2;
            }

            public final void a(h it) {
                s.i(it, "it");
                C2265b2 markerState = this.f40400b.getMarkerState();
                LatLng latLngA = it.a();
                s.h(latLngA, "getPosition(...)");
                markerState.e(latLngA);
                this.f40400b.getMarkerState().c(EnumC2293j.START);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ j0 invoke(h hVar) {
                a(hVar);
                return j0.f45804a;
            }
        }

        b() {
        }

        @Override // ir.c.q
        public void a(h marker) {
            s.i(marker, "marker");
            for (InterfaceC2300l0 interfaceC2300l0 : C2341z.this.decorations) {
                if (interfaceC2300l0 instanceof C2261a2) {
                    C2261a2 c2261a2 = (C2261a2) interfaceC2300l0;
                    if (s.e(c2261a2.getMarker(), marker)) {
                        if (s.e(new a(c2261a2).invoke(marker), Boolean.TRUE)) {
                            return;
                        }
                    }
                }
                if (interfaceC2300l0 instanceof C2314q) {
                    l<h, j0> lVarJ = ((C2314q) interfaceC2300l0).j();
                    if (lVarJ != null ? s.e(lVarJ.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }

        @Override // ir.c.q
        public void b(h marker) {
            s.i(marker, "marker");
            for (InterfaceC2300l0 interfaceC2300l0 : C2341z.this.decorations) {
                if (interfaceC2300l0 instanceof C2261a2) {
                    C2261a2 c2261a2 = (C2261a2) interfaceC2300l0;
                    if (s.e(c2261a2.getMarker(), marker)) {
                        if (s.e(new c(c2261a2).invoke(marker), Boolean.TRUE)) {
                            return;
                        }
                    }
                }
                if (interfaceC2300l0 instanceof C2314q) {
                    l<h, j0> lVarL = ((C2314q) interfaceC2300l0).l();
                    if (lVarL != null ? s.e(lVarL.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }

        @Override // ir.c.q
        public void g(h marker) {
            s.i(marker, "marker");
            for (InterfaceC2300l0 interfaceC2300l0 : C2341z.this.decorations) {
                if (interfaceC2300l0 instanceof C2261a2) {
                    C2261a2 c2261a2 = (C2261a2) interfaceC2300l0;
                    if (s.e(c2261a2.getMarker(), marker)) {
                        if (s.e(new C0573b(c2261a2).invoke(marker), Boolean.TRUE)) {
                            return;
                        }
                    }
                }
                if (interfaceC2300l0 instanceof C2314q) {
                    l<h, j0> lVarK = ((C2314q) interfaceC2300l0).k();
                    if (lVarK != null ? s.e(lVarK.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2341z(c map, e mapView, C2263b0 mapClickListeners) {
        super(C2303m0.f40285a);
        s.i(map, "map");
        s.i(mapView, "mapView");
        s.i(mapClickListeners, "mapClickListeners");
        this.map = map;
        this.mapView = mapView;
        this.mapClickListeners = mapClickListeners;
        this.decorations = new ArrayList();
        H();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(C2341z this$0, kr.l polyline) {
        s.i(this$0, "this$0");
        s.i(polyline, "polyline");
        for (InterfaceC2300l0 interfaceC2300l0 : this$0.decorations) {
            if (interfaceC2300l0 instanceof C2277e2) {
                C2277e2 c2277e2 = (C2277e2) interfaceC2300l0;
                if (s.e(c2277e2.c(), polyline)) {
                    l<kr.l, j0> lVarB = c2277e2.b();
                    if (lVarB != null ? s.e(lVarB.invoke(polyline), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC2300l0 instanceof C2314q) {
                l<kr.l, j0> lVarN = ((C2314q) interfaceC2300l0).n();
                if (lVarN != null ? s.e(lVarN.invoke(polyline), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(C2341z this$0, h marker) {
        s.i(this$0, "this$0");
        s.i(marker, "marker");
        Iterator<T> it = this$0.decorations.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            InterfaceC2300l0 interfaceC2300l0 = (InterfaceC2300l0) it.next();
            if (interfaceC2300l0 instanceof C2261a2) {
                C2261a2 c2261a2 = (C2261a2) interfaceC2300l0;
                if (s.e(c2261a2.getMarker(), marker)) {
                    l<h, Boolean> lVarL = c2261a2.l();
                    if (lVarL != null ? s.e(lVarL.invoke(marker), Boolean.TRUE) : false) {
                        return true;
                    }
                }
            }
            if (interfaceC2300l0 instanceof C2314q) {
                l<h, Boolean> lVarI = ((C2314q) interfaceC2300l0).i();
                if (lVarI != null ? s.e(lVarI.invoke(marker), Boolean.TRUE) : false) {
                    return true;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(C2341z this$0, h marker) {
        s.i(this$0, "this$0");
        s.i(marker, "marker");
        for (InterfaceC2300l0 interfaceC2300l0 : this$0.decorations) {
            if (interfaceC2300l0 instanceof C2261a2) {
                C2261a2 c2261a2 = (C2261a2) interfaceC2300l0;
                if (s.e(c2261a2.getMarker(), marker)) {
                    l<h, j0> lVarI = c2261a2.i();
                    if (lVarI != null ? s.e(lVarI.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC2300l0 instanceof C2314q) {
                l<h, j0> lVarE = ((C2314q) interfaceC2300l0).e();
                if (lVarE != null ? s.e(lVarE.invoke(marker), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(C2341z this$0, h marker) {
        s.i(this$0, "this$0");
        s.i(marker, "marker");
        for (InterfaceC2300l0 interfaceC2300l0 : this$0.decorations) {
            if (interfaceC2300l0 instanceof C2261a2) {
                C2261a2 c2261a2 = (C2261a2) interfaceC2300l0;
                if (s.e(c2261a2.getMarker(), marker)) {
                    l<h, j0> lVarJ = c2261a2.j();
                    if (lVarJ != null ? s.e(lVarJ.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC2300l0 instanceof C2314q) {
                l<h, j0> lVarG = ((C2314q) interfaceC2300l0).g();
                if (lVarG != null ? s.e(lVarG.invoke(marker), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(C2341z this$0, h marker) {
        s.i(this$0, "this$0");
        s.i(marker, "marker");
        for (InterfaceC2300l0 interfaceC2300l0 : this$0.decorations) {
            if (interfaceC2300l0 instanceof C2261a2) {
                C2261a2 c2261a2 = (C2261a2) interfaceC2300l0;
                if (s.e(c2261a2.getMarker(), marker)) {
                    l<h, j0> lVarK = c2261a2.k();
                    if (lVarK != null ? s.e(lVarK.invoke(marker), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC2300l0 instanceof C2314q) {
                l<h, j0> lVarH = ((C2314q) interfaceC2300l0).h();
                if (lVarH != null ? s.e(lVarH.invoke(marker), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(C2341z this$0, d circle) {
        s.i(this$0, "this$0");
        s.i(circle, "circle");
        for (InterfaceC2300l0 interfaceC2300l0 : this$0.decorations) {
            if (interfaceC2300l0 instanceof C2278f) {
                C2278f c2278f = (C2278f) interfaceC2300l0;
                if (s.e(c2278f.b(), circle)) {
                    l<d, j0> lVarC = c2278f.c();
                    if (lVarC != null ? s.e(lVarC.invoke(circle), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC2300l0 instanceof C2314q) {
                l<d, j0> lVarB = ((C2314q) interfaceC2300l0).b();
                if (lVarB != null ? s.e(lVarB.invoke(circle), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(C2341z this$0, kr.e groundOverlay) {
        s.i(this$0, "this$0");
        s.i(groundOverlay, "groundOverlay");
        for (InterfaceC2300l0 interfaceC2300l0 : this$0.decorations) {
            if (interfaceC2300l0 instanceof C2305n) {
                C2305n c2305n = (C2305n) interfaceC2300l0;
                if (s.e(c2305n.b(), groundOverlay)) {
                    l<kr.e, j0> lVarC = c2305n.c();
                    if (lVarC != null ? s.e(lVarC.invoke(groundOverlay), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC2300l0 instanceof C2314q) {
                l<kr.e, j0> lVarC2 = ((C2314q) interfaceC2300l0).c();
                if (lVarC2 != null ? s.e(lVarC2.invoke(groundOverlay), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(C2341z this$0, k polygon) {
        s.i(this$0, "this$0");
        s.i(polygon, "polygon");
        for (InterfaceC2300l0 interfaceC2300l0 : this$0.decorations) {
            if (interfaceC2300l0 instanceof C2273d2) {
                C2273d2 c2273d2 = (C2273d2) interfaceC2300l0;
                if (s.e(c2273d2.c(), polygon)) {
                    l<k, j0> lVarB = c2273d2.b();
                    if (lVarB != null ? s.e(lVarB.invoke(polygon), Boolean.TRUE) : false) {
                        return;
                    }
                }
            }
            if (interfaceC2300l0 instanceof C2314q) {
                l<k, j0> lVarM = ((C2314q) interfaceC2300l0).m();
                if (lVarM != null ? s.e(lVarM.invoke(polygon), Boolean.TRUE) : false) {
                    return;
                }
            } else {
                continue;
            }
        }
    }

    public final void H() {
        this.map.x(new c.g() { // from class: ix.r
            @Override // ir.c.g
            public final void a(d dVar) {
                C2341z.F(this.f40351a, dVar);
            }
        });
        this.map.y(new c.h() { // from class: ix.s
            @Override // ir.c.h
            public final void a(kr.e eVar) {
                C2341z.G(this.f40354a, eVar);
            }
        });
        this.map.L(new c.u() { // from class: ix.t
            @Override // ir.c.u
            public final void a(k kVar) {
                C2341z.z(this.f40357a, kVar);
            }
        });
        this.map.M(new c.v() { // from class: ix.u
            @Override // ir.c.v
            public final void a(kr.l lVar) {
                C2341z.A(this.f40364a, lVar);
            }
        });
        this.map.G(new c.p() { // from class: ix.v
            @Override // ir.c.p
            public final boolean h(h hVar) {
                return C2341z.B(this.f40366a, hVar);
            }
        });
        this.map.A(new c.j() { // from class: ix.w
            @Override // ir.c.j
            public final void e(h hVar) {
                C2341z.C(this.f40379a, hVar);
            }
        });
        this.map.B(new c.k() { // from class: ix.x
            @Override // ir.c.k
            public final void a(h hVar) {
                C2341z.D(this.f40382a, hVar);
            }
        });
        this.map.C(new c.l() { // from class: ix.y
            @Override // ir.c.l
            public final void d(h hVar) {
                C2341z.E(this.f40385a, hVar);
            }
        });
        this.map.H(new b());
        this.map.l(new C2282g(this.mapView, new a()));
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final c getMap() {
        return this.map;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final C2263b0 getMapClickListeners() {
        return this.mapClickListeners;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final e getMapView() {
        return this.mapView;
    }

    @Override // kotlin.InterfaceC3810d
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void f(int index, InterfaceC2300l0 instance) {
        s.i(instance, "instance");
        this.decorations.add(index, instance);
        instance.a();
    }

    @Override // kotlin.InterfaceC3810d
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void d(int index, InterfaceC2300l0 instance) {
        s.i(instance, "instance");
    }

    @Override // kotlin.InterfaceC3810d
    public void b(int index, int count) {
        for (int i11 = 0; i11 < count; i11++) {
            this.decorations.get(index + i11).d();
        }
        o(this.decorations, index, count);
    }

    @Override // kotlin.InterfaceC3810d
    public void c(int from, int to2, int count) {
        m(this.decorations, from, to2, count);
    }

    @Override // kotlin.AbstractC3788a
    protected void n() {
        this.map.d();
        Iterator<T> it = this.decorations.iterator();
        while (it.hasNext()) {
            ((InterfaceC2300l0) it.next()).f();
        }
        this.decorations.clear();
    }
}
