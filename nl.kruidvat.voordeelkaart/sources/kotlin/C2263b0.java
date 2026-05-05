package kotlin;

import android.location.Location;
import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import kr.j;
import l30.j0;
import z30.a;
import z30.l;

/* JADX INFO: renamed from: ix.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapClickListeners.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nRG\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012RG\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R;\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0014\u0010\u0019\"\u0004\b\u001a\u0010\u001bR;\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00182\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00188F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0007\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bRG\u0010$\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0007\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012RG\u0010(\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0007\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u0012¨\u0006)"}, d2 = {"Lix/b0;", "", "<init>", "()V", "Lix/o;", "<set-?>", "a", "Lz3/i2;", "()Lix/o;", "h", "(Lix/o;)V", "indoorStateChangeListener", "Lkotlin/Function1;", "Lcom/google/android/gms/maps/model/LatLng;", "Ll30/j0;", "b", "()Lz30/l;", "i", "(Lz30/l;)V", "onMapClick", "c", "d", "k", "onMapLongClick", "Lkotlin/Function0;", "()Lz30/a;", "j", "(Lz30/a;)V", "onMapLoaded", "", "e", "l", "onMyLocationButtonClick", "Landroid/location/Location;", "f", "m", "onMyLocationClick", "Lkr/j;", "g", "n", "onPOIClick", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2263b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 indoorStateChangeListener = C3886n5.e(C2290i.f40169a, null, 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMapClick = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMapLongClick = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMapLoaded = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMyLocationButtonClick = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMyLocationClick = C3886n5.e(null, null, 2, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onPOIClick = C3886n5.e(null, null, 2, null);

    public final InterfaceC2308o a() {
        return (InterfaceC2308o) this.indoorStateChangeListener.getValue();
    }

    public final l<LatLng, j0> b() {
        return (l) this.onMapClick.getValue();
    }

    public final a<j0> c() {
        return (a) this.onMapLoaded.getValue();
    }

    public final l<LatLng, j0> d() {
        return (l) this.onMapLongClick.getValue();
    }

    public final a<Boolean> e() {
        return (a) this.onMyLocationButtonClick.getValue();
    }

    public final l<Location, j0> f() {
        return (l) this.onMyLocationClick.getValue();
    }

    public final l<j, j0> g() {
        return (l) this.onPOIClick.getValue();
    }

    public final void h(InterfaceC2308o interfaceC2308o) {
        s.i(interfaceC2308o, "<set-?>");
        this.indoorStateChangeListener.setValue(interfaceC2308o);
    }

    public final void i(l<? super LatLng, j0> lVar) {
        this.onMapClick.setValue(lVar);
    }

    public final void j(a<j0> aVar) {
        this.onMapLoaded.setValue(aVar);
    }

    public final void k(l<? super LatLng, j0> lVar) {
        this.onMapLongClick.setValue(lVar);
    }

    public final void l(a<Boolean> aVar) {
        this.onMyLocationButtonClick.setValue(aVar);
    }

    public final void m(l<? super Location, j0> lVar) {
        this.onMyLocationClick.setValue(lVar);
    }

    public final void n(l<? super j, j0> lVar) {
        this.onPOIClick.setValue(lVar);
    }
}
