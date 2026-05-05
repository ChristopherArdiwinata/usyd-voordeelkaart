package a80;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n5.z0;

/* JADX INFO: renamed from: a80.h, reason: from toString */
/* JADX INFO: compiled from: Zoomable.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b%\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012$\u0010\u0012\u001a \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010%\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010,\u001a\u0004\b1\u0010.R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R5\u0010\u0012\u001a \b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R%\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u00109R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bD\u0010,\u001a\u0004\bE\u0010.¨\u0006F"}, d2 = {"La80/h;", "Ln5/z0;", "La80/l;", "La80/f;", "zoomState", "", "zoomEnabled", "enableOneFingerZoom", "snapBackEnabled", "La80/d;", "scrollGesturePropagation", "Lkotlin/Function1;", "Lu4/e;", "Ll30/j0;", "onTap", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "onDoubleTap", "onLongPress", "La80/c;", "mouseWheelZoom", "enableNestedScroll", "<init>", "(La80/f;ZZZLa80/d;Lz30/l;Lz30/p;Lz30/l;La80/c;Z)V", "c", "()La80/l;", "node", "g", "(La80/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "d", "La80/f;", "getZoomState", "()La80/f;", "e", "Z", "getZoomEnabled", "()Z", "f", "getEnableOneFingerZoom", "getSnapBackEnabled", "h", "La80/d;", "getScrollGesturePropagation", "()La80/d;", "i", "Lz30/l;", "getOnTap", "()Lz30/l;", "j", "Lz30/p;", "getOnDoubleTap", "()Lz30/p;", "k", "getOnLongPress", "l", "La80/c;", "getMouseWheelZoom", "()La80/c;", "m", "getEnableNestedScroll", "zoomable"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final /* data */ class ZoomableElement extends z0<l> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final f zoomState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean zoomEnabled;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean enableOneFingerZoom;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean snapBackEnabled;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final d scrollGesturePropagation;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.l<u4.e, j0> onTap;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.p<u4.e, Continuation<? super j0>, Object> onDoubleTap;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.l<u4.e, j0> onLongPress;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final c mouseWheelZoom;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean enableNestedScroll;

    /* JADX WARN: Multi-variable type inference failed */
    public ZoomableElement(f zoomState, boolean z11, boolean z12, boolean z13, d scrollGesturePropagation, z30.l<? super u4.e, j0> lVar, z30.p<? super u4.e, ? super Continuation<? super j0>, ? extends Object> pVar, z30.l<? super u4.e, j0> lVar2, c mouseWheelZoom, boolean z14) {
        kotlin.jvm.internal.s.i(zoomState, "zoomState");
        kotlin.jvm.internal.s.i(scrollGesturePropagation, "scrollGesturePropagation");
        kotlin.jvm.internal.s.i(mouseWheelZoom, "mouseWheelZoom");
        this.zoomState = zoomState;
        this.zoomEnabled = z11;
        this.enableOneFingerZoom = z12;
        this.snapBackEnabled = z13;
        this.scrollGesturePropagation = scrollGesturePropagation;
        this.onTap = lVar;
        this.onDoubleTap = pVar;
        this.onLongPress = lVar2;
        this.mouseWheelZoom = mouseWheelZoom;
        this.enableNestedScroll = z14;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public l a() {
        return new l(this.zoomState, this.zoomEnabled, this.enableOneFingerZoom, this.snapBackEnabled, this.scrollGesturePropagation, this.onTap, this.onDoubleTap, this.onLongPress, this.mouseWheelZoom, this.enableNestedScroll);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ZoomableElement)) {
            return false;
        }
        ZoomableElement zoomableElement = (ZoomableElement) other;
        return kotlin.jvm.internal.s.e(this.zoomState, zoomableElement.zoomState) && this.zoomEnabled == zoomableElement.zoomEnabled && this.enableOneFingerZoom == zoomableElement.enableOneFingerZoom && this.snapBackEnabled == zoomableElement.snapBackEnabled && this.scrollGesturePropagation == zoomableElement.scrollGesturePropagation && kotlin.jvm.internal.s.e(this.onTap, zoomableElement.onTap) && kotlin.jvm.internal.s.e(this.onDoubleTap, zoomableElement.onDoubleTap) && kotlin.jvm.internal.s.e(this.onLongPress, zoomableElement.onLongPress) && this.mouseWheelZoom == zoomableElement.mouseWheelZoom && this.enableNestedScroll == zoomableElement.enableNestedScroll;
    }

    @Override // n5.z0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void b(l node) {
        kotlin.jvm.internal.s.i(node, "node");
        node.v3(this.zoomState, this.zoomEnabled, this.enableOneFingerZoom, this.snapBackEnabled, this.scrollGesturePropagation, this.onTap, this.onDoubleTap, this.onLongPress, this.mouseWheelZoom);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.zoomState.hashCode() * 31) + Boolean.hashCode(this.zoomEnabled)) * 31) + Boolean.hashCode(this.enableOneFingerZoom)) * 31) + Boolean.hashCode(this.snapBackEnabled)) * 31) + this.scrollGesturePropagation.hashCode()) * 31;
        z30.l<u4.e, j0> lVar = this.onTap;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        z30.p<u4.e, Continuation<? super j0>, Object> pVar = this.onDoubleTap;
        int iHashCode3 = (iHashCode2 + (pVar == null ? 0 : pVar.hashCode())) * 31;
        z30.l<u4.e, j0> lVar2 = this.onLongPress;
        return ((((iHashCode3 + (lVar2 != null ? lVar2.hashCode() : 0)) * 31) + this.mouseWheelZoom.hashCode()) * 31) + Boolean.hashCode(this.enableNestedScroll);
    }

    public String toString() {
        return "ZoomableElement(zoomState=" + this.zoomState + ", zoomEnabled=" + this.zoomEnabled + ", enableOneFingerZoom=" + this.enableOneFingerZoom + ", snapBackEnabled=" + this.snapBackEnabled + ", scrollGesturePropagation=" + this.scrollGesturePropagation + ", onTap=" + this.onTap + ", onDoubleTap=" + this.onDoubleTap + ", onLongPress=" + this.onLongPress + ", mouseWheelZoom=" + this.mouseWheelZoom + ", enableNestedScroll=" + this.enableNestedScroll + ")";
    }
}
