package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.C3886n5;
import kotlin.InterfaceC2300l0;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kr.d;
import kr.e;
import kr.h;
import kr.k;
import l30.j0;
import z30.l;

/* JADX INFO: renamed from: ix.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InputHandler.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b'\b\u0000\u0018\u00002\u00020\u0001B\u008f\u0002\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016RG\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dRG\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dRG\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dRG\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u001b\"\u0004\b$\u0010\u001dRG\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dRG\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b)\u0010\u001dRG\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0019\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dRG\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010\u001dRG\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0019\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dRG\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u0019\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u0010\u001dRG\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00022\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0019\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001d¨\u00064"}, d2 = {"Lix/q;", "Lix/l0;", "Lkotlin/Function1;", "Lkr/d;", "Ll30/j0;", "onCircleClick", "Lkr/e;", "onGroundOverlayClick", "Lkr/k;", "onPolygonClick", "Lkr/l;", "onPolylineClick", "Lkr/h;", "", "onMarkerClick", "onInfoWindowClick", "onInfoWindowClose", "onInfoWindowLongClick", "onMarkerDrag", "onMarkerDragEnd", "onMarkerDragStart", "<init>", "(Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;)V", "<set-?>", "a", "Lz3/i2;", "b", "()Lz30/l;", "o", "(Lz30/l;)V", "c", "p", "m", "x", "d", "n", "y", "e", "i", "t", "f", "q", "g", "r", "h", "s", "j", "u", "k", "v", "l", "w", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2314q implements InterfaceC2300l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onCircleClick;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onGroundOverlayClick;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onPolygonClick;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onPolylineClick;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMarkerClick;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onInfoWindowClick;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onInfoWindowClose;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onInfoWindowLongClick;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMarkerDrag;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMarkerDragEnd;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMarkerDragStart;

    public C2314q() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Override // kotlin.InterfaceC2300l0
    public void a() {
        InterfaceC2300l0.a.a(this);
    }

    public final l<d, j0> b() {
        return (l) this.onCircleClick.getValue();
    }

    public final l<e, j0> c() {
        return (l) this.onGroundOverlayClick.getValue();
    }

    @Override // kotlin.InterfaceC2300l0
    public void d() {
        InterfaceC2300l0.a.c(this);
    }

    public final l<h, j0> e() {
        return (l) this.onInfoWindowClick.getValue();
    }

    @Override // kotlin.InterfaceC2300l0
    public void f() {
        InterfaceC2300l0.a.b(this);
    }

    public final l<h, j0> g() {
        return (l) this.onInfoWindowClose.getValue();
    }

    public final l<h, j0> h() {
        return (l) this.onInfoWindowLongClick.getValue();
    }

    public final l<h, Boolean> i() {
        return (l) this.onMarkerClick.getValue();
    }

    public final l<h, j0> j() {
        return (l) this.onMarkerDrag.getValue();
    }

    public final l<h, j0> k() {
        return (l) this.onMarkerDragEnd.getValue();
    }

    public final l<h, j0> l() {
        return (l) this.onMarkerDragStart.getValue();
    }

    public final l<k, j0> m() {
        return (l) this.onPolygonClick.getValue();
    }

    public final l<kr.l, j0> n() {
        return (l) this.onPolylineClick.getValue();
    }

    public final void o(l<? super d, j0> lVar) {
        this.onCircleClick.setValue(lVar);
    }

    public final void p(l<? super e, j0> lVar) {
        this.onGroundOverlayClick.setValue(lVar);
    }

    public final void q(l<? super h, j0> lVar) {
        this.onInfoWindowClick.setValue(lVar);
    }

    public final void r(l<? super h, j0> lVar) {
        this.onInfoWindowClose.setValue(lVar);
    }

    public final void s(l<? super h, j0> lVar) {
        this.onInfoWindowLongClick.setValue(lVar);
    }

    public final void t(l<? super h, Boolean> lVar) {
        this.onMarkerClick.setValue(lVar);
    }

    public final void u(l<? super h, j0> lVar) {
        this.onMarkerDrag.setValue(lVar);
    }

    public final void v(l<? super h, j0> lVar) {
        this.onMarkerDragEnd.setValue(lVar);
    }

    public final void w(l<? super h, j0> lVar) {
        this.onMarkerDragStart.setValue(lVar);
    }

    public final void x(l<? super k, j0> lVar) {
        this.onPolygonClick.setValue(lVar);
    }

    public final void y(l<? super kr.l, j0> lVar) {
        this.onPolylineClick.setValue(lVar);
    }

    public C2314q(l<? super d, j0> lVar, l<? super e, j0> lVar2, l<? super k, j0> lVar3, l<? super kr.l, j0> lVar4, l<? super h, Boolean> lVar5, l<? super h, j0> lVar6, l<? super h, j0> lVar7, l<? super h, j0> lVar8, l<? super h, j0> lVar9, l<? super h, j0> lVar10, l<? super h, j0> lVar11) {
        this.onCircleClick = C3886n5.e(lVar, null, 2, null);
        this.onGroundOverlayClick = C3886n5.e(lVar2, null, 2, null);
        this.onPolygonClick = C3886n5.e(lVar3, null, 2, null);
        this.onPolylineClick = C3886n5.e(lVar4, null, 2, null);
        this.onMarkerClick = C3886n5.e(lVar5, null, 2, null);
        this.onInfoWindowClick = C3886n5.e(lVar6, null, 2, null);
        this.onInfoWindowClose = C3886n5.e(lVar7, null, 2, null);
        this.onInfoWindowLongClick = C3886n5.e(lVar8, null, 2, null);
        this.onMarkerDrag = C3886n5.e(lVar9, null, 2, null);
        this.onMarkerDragEnd = C3886n5.e(lVar10, null, 2, null);
        this.onMarkerDragStart = C3886n5.e(lVar11, null, 2, null);
    }

    public /* synthetic */ C2314q(l lVar, l lVar2, l lVar3, l lVar4, l lVar5, l lVar6, l lVar7, l lVar8, l lVar9, l lVar10, l lVar11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : lVar, (i11 & 2) != 0 ? null : lVar2, (i11 & 4) != 0 ? null : lVar3, (i11 & 8) != 0 ? null : lVar4, (i11 & 16) != 0 ? null : lVar5, (i11 & 32) != 0 ? null : lVar6, (i11 & 64) != 0 ? null : lVar7, (i11 & 128) != 0 ? null : lVar8, (i11 & 256) != 0 ? null : lVar9, (i11 & 512) != 0 ? null : lVar10, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : lVar11);
    }
}
