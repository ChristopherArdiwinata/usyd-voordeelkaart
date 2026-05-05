package kotlin;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.LatLng;
import k4.v;
import k4.y;
import k4.z;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import kr.h;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: ix.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Marker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u000fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005R+\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\b\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\bR(\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00138@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lix/b2;", "", "Lcom/google/android/gms/maps/model/LatLng;", "position", "<init>", "(Lcom/google/android/gms/maps/model/LatLng;)V", "<set-?>", "a", "Lz3/i2;", "b", "()Lcom/google/android/gms/maps/model/LatLng;", "e", "Lix/j;", "getDragState", "()Lix/j;", "c", "(Lix/j;)V", "dragState", "Lz3/i2;", "Lkr/h;", "markerState", "value", "getMarker$maps_compose_release", "()Lkr/h;", "d", "(Lkr/h;)V", "marker", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2265b2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f40138e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 position;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 dragState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2<h> markerState;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final v<C2265b2, LatLng> f40139f = y.e(a.f40143b, b.f40144b);

    /* JADX INFO: renamed from: ix.b2$a */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lk4/z;", "Lix/b2;", "it", "Lcom/google/android/gms/maps/model/LatLng;", "a", "(Lk4/z;Lix/b2;)Lcom/google/android/gms/maps/model/LatLng;"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements p<z, C2265b2, LatLng> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f40143b = new a();

        a() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LatLng invoke(z Saver, C2265b2 it) {
            s.i(Saver, "$this$Saver");
            s.i(it, "it");
            return it.b();
        }
    }

    /* JADX INFO: renamed from: ix.b2$b */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/google/android/gms/maps/model/LatLng;", "it", "Lix/b2;", "a", "(Lcom/google/android/gms/maps/model/LatLng;)Lix/b2;"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<LatLng, C2265b2> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f40144b = new b();

        b() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2265b2 invoke(LatLng it) {
            s.i(it, "it");
            return new C2265b2(it);
        }
    }

    /* JADX INFO: renamed from: ix.b2$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Marker.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lix/b2$c;", "", "<init>", "()V", "Lk4/v;", "Lix/b2;", "Lcom/google/android/gms/maps/model/LatLng;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final v<C2265b2, LatLng> a() {
            return C2265b2.f40139f;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2265b2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final LatLng b() {
        return (LatLng) this.position.getValue();
    }

    public final void c(EnumC2293j enumC2293j) {
        s.i(enumC2293j, "<set-?>");
        this.dragState.setValue(enumC2293j);
    }

    public final void d(h hVar) {
        if (this.markerState.getValue() == null && hVar == null) {
            return;
        }
        if (this.markerState.getValue() != null && hVar != null) {
            throw new IllegalStateException("MarkerState may only be associated with one Marker at a time.");
        }
        this.markerState.setValue(hVar);
    }

    public final void e(LatLng latLng) {
        s.i(latLng, "<set-?>");
        this.position.setValue(latLng);
    }

    public C2265b2(LatLng position) {
        s.i(position, "position");
        this.position = C3886n5.e(position, null, 2, null);
        this.dragState = C3886n5.e(EnumC2293j.END, null, 2, null);
        this.markerState = C3886n5.e(null, null, 2, null);
    }

    public /* synthetic */ C2265b2(LatLng latLng, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new LatLng(0.0d, 0.0d) : latLng);
    }
}
