package kotlin;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.CameraPosition;
import ir.c;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.e;
import l6.u;

/* JADX INFO: renamed from: ix.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapUpdater.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \b\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R.\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Lix/t0;", "Lix/l0;", "Lir/c;", "map", "Lix/b;", "cameraPositionState", "", "contentDescription", "Ll6/e;", "density", "Ll6/u;", "layoutDirection", "<init>", "(Lir/c;Lix/b;Ljava/lang/String;Ll6/e;Ll6/u;)V", "Ll30/j0;", "a", "()V", "d", "f", "Lir/c;", "getMap", "()Lir/c;", "b", "Ll6/e;", "h", "()Ll6/e;", "p", "(Ll6/e;)V", "c", "Ll6/u;", "i", "()Ll6/u;", "q", "(Ll6/u;)V", "value", "Ljava/lang/String;", "getContentDescription", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "e", "Lix/b;", "getCameraPositionState", "()Lix/b;", "n", "(Lix/b;)V", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2324t0 implements InterfaceC2300l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c map;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private e density;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private u layoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String contentDescription;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private C2262b cameraPositionState;

    public C2324t0(c map, C2262b cameraPositionState, String str, e density, u layoutDirection) {
        s.i(map, "map");
        s.i(cameraPositionState, "cameraPositionState");
        s.i(density, "density");
        s.i(layoutDirection, "layoutDirection");
        this.map = map;
        this.density = density;
        this.layoutDirection = layoutDirection;
        cameraPositionState.u(map);
        if (str != null) {
            map.j(str);
        }
        this.contentDescription = str;
        this.cameraPositionState = cameraPositionState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(C2324t0 this$0) {
        s.i(this$0, "this$0");
        this$0.cameraPositionState.w(false);
        C2262b c2262b = this$0.cameraPositionState;
        CameraPosition cameraPositionE = this$0.map.e();
        s.h(cameraPositionE, "getCameraPosition(...)");
        c2262b.z(cameraPositionE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(C2324t0 this$0) {
        s.i(this$0, "this$0");
        this$0.cameraPositionState.w(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(C2324t0 this$0, int i11) {
        s.i(this$0, "this$0");
        this$0.cameraPositionState.s(EnumC2258a.INSTANCE.a(i11));
        this$0.cameraPositionState.w(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(C2324t0 this$0) {
        s.i(this$0, "this$0");
        C2262b c2262b = this$0.cameraPositionState;
        CameraPosition cameraPositionE = this$0.map.e();
        s.h(cameraPositionE, "getCameraPosition(...)");
        c2262b.z(cameraPositionE);
    }

    @Override // kotlin.InterfaceC2300l0
    public void a() {
        this.map.t(new c.InterfaceC0567c() { // from class: ix.p0
            @Override // ir.c.InterfaceC0567c
            public final void a() {
                C2324t0.j(this.f40336a);
            }
        });
        this.map.u(new c.d() { // from class: ix.q0
            @Override // ir.c.d
            public final void a() {
                C2324t0.k(this.f40349a);
            }
        });
        this.map.w(new c.f() { // from class: ix.r0
            @Override // ir.c.f
            public final void a(int i11) {
                C2324t0.l(this.f40352a, i11);
            }
        });
        this.map.v(new c.e() { // from class: ix.s0
            @Override // ir.c.e
            public final void a() {
                C2324t0.m(this.f40355a);
            }
        });
    }

    @Override // kotlin.InterfaceC2300l0
    public void d() {
        this.cameraPositionState.u(null);
    }

    @Override // kotlin.InterfaceC2300l0
    public void f() {
        this.cameraPositionState.u(null);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final e getDensity() {
        return this.density;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final u getLayoutDirection() {
        return this.layoutDirection;
    }

    public final void n(C2262b value) {
        s.i(value, "value");
        if (s.e(value, this.cameraPositionState)) {
            return;
        }
        this.cameraPositionState.u(null);
        this.cameraPositionState = value;
        value.u(this.map);
    }

    public final void o(String str) {
        this.contentDescription = str;
        this.map.j(str);
    }

    public final void p(e eVar) {
        s.i(eVar, "<set-?>");
        this.density = eVar;
    }

    public final void q(u uVar) {
        s.i(uVar, "<set-?>");
        this.layoutDirection = uVar;
    }
}
