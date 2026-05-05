package kotlin;

import com.adyen.threeds2.R;
import kotlin.AbstractC3818e0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kr.h;
import l30.j0;
import z30.l;
import z30.q;

/* JADX INFO: renamed from: ix.a2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Marker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0000\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R.\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010!\u001a\u0004\b)\u0010#\"\u0004\b*\u0010%R.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010!\u001a\u0004\b+\u0010#\"\u0004\b,\u0010%R0\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010-\u001a\u0004\b&\u0010.\"\u0004\b/\u00100R0\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010-\u001a\u0004\b\u001d\u0010.\"\u0004\b1\u00100¨\u00062"}, d2 = {"Lix/a2;", "Lix/l0;", "Lz3/e0;", "compositionContext", "Lkr/h;", "marker", "Lix/b2;", "markerState", "Lkotlin/Function1;", "", "onMarkerClick", "Ll30/j0;", "onInfoWindowClick", "onInfoWindowClose", "onInfoWindowLongClick", "infoWindow", "infoContent", "<init>", "(Lz3/e0;Lkr/h;Lix/b2;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/q;Lz30/q;)V", "a", "()V", "d", "f", "Lz3/e0;", "b", "()Lz3/e0;", "Lkr/h;", "g", "()Lkr/h;", "c", "Lix/b2;", "h", "()Lix/b2;", "Lz30/l;", "l", "()Lz30/l;", "r", "(Lz30/l;)V", "e", "i", "o", "j", "p", "k", "q", "Lz30/q;", "()Lz30/q;", "n", "(Lz30/q;)V", "m", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2261a2 implements InterfaceC2300l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3818e0 compositionContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h marker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C2265b2 markerState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private l<? super h, Boolean> onMarkerClick;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private l<? super h, j0> onInfoWindowClick;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private l<? super h, j0> onInfoWindowClose;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private l<? super h, j0> onInfoWindowLongClick;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private q<? super h, ? super InterfaceC3901q, ? super Integer, j0> infoWindow;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private q<? super h, ? super InterfaceC3901q, ? super Integer, j0> infoContent;

    public C2261a2(AbstractC3818e0 compositionContext, h marker, C2265b2 markerState, l<? super h, Boolean> onMarkerClick, l<? super h, j0> onInfoWindowClick, l<? super h, j0> onInfoWindowClose, l<? super h, j0> onInfoWindowLongClick, q<? super h, ? super InterfaceC3901q, ? super Integer, j0> qVar, q<? super h, ? super InterfaceC3901q, ? super Integer, j0> qVar2) {
        s.i(compositionContext, "compositionContext");
        s.i(marker, "marker");
        s.i(markerState, "markerState");
        s.i(onMarkerClick, "onMarkerClick");
        s.i(onInfoWindowClick, "onInfoWindowClick");
        s.i(onInfoWindowClose, "onInfoWindowClose");
        s.i(onInfoWindowLongClick, "onInfoWindowLongClick");
        this.compositionContext = compositionContext;
        this.marker = marker;
        this.markerState = markerState;
        this.onMarkerClick = onMarkerClick;
        this.onInfoWindowClick = onInfoWindowClick;
        this.onInfoWindowClose = onInfoWindowClose;
        this.onInfoWindowLongClick = onInfoWindowLongClick;
        this.infoWindow = qVar;
        this.infoContent = qVar2;
    }

    @Override // kotlin.InterfaceC2300l0
    public void a() {
        this.markerState.d(this.marker);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AbstractC3818e0 getCompositionContext() {
        return this.compositionContext;
    }

    public final q<h, InterfaceC3901q, Integer, j0> c() {
        return this.infoContent;
    }

    @Override // kotlin.InterfaceC2300l0
    public void d() {
        this.markerState.d(null);
        this.marker.e();
    }

    public final q<h, InterfaceC3901q, Integer, j0> e() {
        return this.infoWindow;
    }

    @Override // kotlin.InterfaceC2300l0
    public void f() {
        this.markerState.d(null);
        this.marker.e();
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final h getMarker() {
        return this.marker;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final C2265b2 getMarkerState() {
        return this.markerState;
    }

    public final l<h, j0> i() {
        return this.onInfoWindowClick;
    }

    public final l<h, j0> j() {
        return this.onInfoWindowClose;
    }

    public final l<h, j0> k() {
        return this.onInfoWindowLongClick;
    }

    public final l<h, Boolean> l() {
        return this.onMarkerClick;
    }

    public final void m(q<? super h, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
        this.infoContent = qVar;
    }

    public final void n(q<? super h, ? super InterfaceC3901q, ? super Integer, j0> qVar) {
        this.infoWindow = qVar;
    }

    public final void o(l<? super h, j0> lVar) {
        s.i(lVar, "<set-?>");
        this.onInfoWindowClick = lVar;
    }

    public final void p(l<? super h, j0> lVar) {
        s.i(lVar, "<set-?>");
        this.onInfoWindowClose = lVar;
    }

    public final void q(l<? super h, j0> lVar) {
        s.i(lVar, "<set-?>");
        this.onInfoWindowLongClick = lVar;
    }

    public final void r(l<? super h, Boolean> lVar) {
        s.i(lVar, "<set-?>");
        this.onMarkerClick = lVar;
    }
}
