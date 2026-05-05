package kotlin;

import com.adyen.threeds2.R;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import f70.n;
import ir.b;
import ir.c;
import java.util.concurrent.CancellationException;
import k4.v;
import k4.y;
import k4.z;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import l30.u;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: ix.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraPositionState.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u0000 E2\u00020\u0001:\u0002+0B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ5\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0087@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR+\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R+\u0010*\u001a\u00020$2\u0006\u0010\u001c\u001a\u00020$8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R+\u0010/\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00028@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0005R\u0014\u00102\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R/\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010\u001e\u001a\u0004\b4\u00105\"\u0004\b6\u0010\u0016R/\u0010;\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u00109\"\u0004\b:\u0010\nR/\u0010A\u001a\u0004\u0018\u00010\u00012\b\u0010\u001c\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010\u001e\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\u0003\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bC\u0010-\"\u0004\bD\u0010\u0005¨\u0006F"}, d2 = {"Lix/b;", "", "Lcom/google/android/gms/maps/model/CameraPosition;", "position", "<init>", "(Lcom/google/android/gms/maps/model/CameraPosition;)V", "Lix/b$d;", "callback", "Ll30/j0;", "j", "(Lix/b$d;)V", "Lir/c;", "map", "Lir/a;", "update", "", "durationMs", "Lf70/n;", "continuation", "r", "(Lir/c;Lir/a;ILf70/n;)V", "u", "(Lir/c;)V", "i", "(Lir/a;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "(Lir/a;)V", "", "<set-?>", "a", "Lz3/i2;", "p", "()Z", "w", "(Z)V", "isMoving", "Lix/a;", "b", "getCameraMoveStartedReason", "()Lix/a;", "s", "(Lix/a;)V", "cameraMoveStartedReason", "c", "o", "()Lcom/google/android/gms/maps/model/CameraPosition;", "z", "rawPosition", "d", "Ll30/j0;", "lock", "e", "k", "()Lir/c;", "t", "f", "m", "()Lix/b$d;", "x", "onMapChanged", "g", "l", "()Ljava/lang/Object;", "v", "(Ljava/lang/Object;)V", "movementOwner", "value", "n", "y", "h", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2262b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f40102i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 isMoving;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 cameraMoveStartedReason;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 rawPosition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final j0 lock;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 map;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 onMapChanged;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 movementOwner;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final v<C2262b, CameraPosition> f40103j = y.e(a.f40111b, C0570b.f40112b);

    /* JADX INFO: renamed from: ix.b$a */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lk4/z;", "Lix/b;", "it", "Lcom/google/android/gms/maps/model/CameraPosition;", "a", "(Lk4/z;Lix/b;)Lcom/google/android/gms/maps/model/CameraPosition;"}, k = 3, mv = {1, 9, 0})
    static final class a extends u implements p<z, C2262b, CameraPosition> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f40111b = new a();

        a() {
            super(2);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CameraPosition invoke(z Saver, C2262b it) {
            s.i(Saver, "$this$Saver");
            s.i(it, "it");
            return it.n();
        }
    }

    /* JADX INFO: renamed from: ix.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/google/android/gms/maps/model/CameraPosition;", "it", "Lix/b;", "a", "(Lcom/google/android/gms/maps/model/CameraPosition;)Lix/b;"}, k = 3, mv = {1, 9, 0})
    static final class C0570b extends u implements l<CameraPosition, C2262b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0570b f40112b = new C0570b();

        C0570b() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2262b invoke(CameraPosition it) {
            s.i(it, "it");
            return new C2262b(it);
        }
    }

    /* JADX INFO: renamed from: ix.b$c, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lix/b$c;", "", "<init>", "()V", "Lk4/v;", "Lix/b;", "Lcom/google/android/gms/maps/model/CameraPosition;", "Saver", "Lk4/v;", "a", "()Lk4/v;", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final v<C2262b, CameraPosition> a() {
            return C2262b.f40103j;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: ix.b$e */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.google.maps.android.compose.CameraPositionState", f = "CameraPositionState.kt", l = {324}, m = "animate")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f40113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f40114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f40115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f40116d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f40117e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f40119g;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f40117e = obj;
            this.f40119g |= Integer.MIN_VALUE;
            return C2262b.this.i(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: ix.b$f */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Ll30/j0;", "a", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends u implements l<Throwable, j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f40121c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(g gVar) {
            super(1);
            this.f40121c = gVar;
        }

        public final void a(Throwable th2) {
            C2262b.this.lock;
            j0 j0Var = j0.f45804a;
            C2262b c2262b = C2262b.this;
            g gVar = this.f40121c;
            synchronized (j0Var) {
                if (c2262b.m() == gVar) {
                    c2262b.x(null);
                }
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: ix.b$g */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"ix/b$g", "Lix/b$d;", "Lir/c;", "newMap", "Ll30/j0;", "b", "(Lir/c;)V", "a", "()V", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<j0> f40122a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C2262b f40123b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ir.a f40124c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f40125d;

        /* JADX WARN: Multi-variable type inference failed */
        g(n<? super j0> nVar, C2262b c2262b, ir.a aVar, int i11) {
            this.f40122a = nVar;
            this.f40123b = c2262b;
            this.f40124c = aVar;
            this.f40125d = i11;
        }

        @Override // kotlin.C2262b.d
        public void a() {
            n<j0> nVar = this.f40122a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(l30.v.a(new CancellationException("Animation cancelled"))));
        }

        @Override // kotlin.C2262b.d
        public void b(c newMap) {
            if (newMap != null) {
                this.f40123b.r(newMap, this.f40124c, this.f40125d, this.f40122a);
                return;
            }
            n<j0> nVar = this.f40122a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(l30.v.a(new CancellationException("internal error; no GoogleMap available"))));
            throw new IllegalStateException("internal error; no GoogleMap available to animate position");
        }
    }

    /* JADX INFO: renamed from: ix.b$h */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir/c;", "it", "Ll30/j0;", "b", "(Lir/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class h implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ir.a f40126a;

        h(ir.a aVar) {
            this.f40126a = aVar;
        }

        @Override // kotlin.C2262b.d
        public void a() {
            d.a.a(this);
        }

        @Override // kotlin.C2262b.d
        public final void b(c cVar) {
            if (cVar != null) {
                cVar.h(this.f40126a);
            }
        }
    }

    /* JADX INFO: renamed from: ix.b$i */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir/c;", "it", "Ll30/j0;", "b", "(Lir/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class i implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f40127a;

        i(c cVar) {
            this.f40127a = cVar;
        }

        @Override // kotlin.C2262b.d
        public void a() {
            d.a.a(this);
        }

        @Override // kotlin.C2262b.d
        public final void b(c cVar) {
            if (cVar != null) {
                throw new IllegalStateException("New GoogleMap unexpectedly set while an animation was still running");
            }
            this.f40127a.P();
        }
    }

    /* JADX INFO: renamed from: ix.b$j */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"ix/b$j", "Lir/c$a;", "Ll30/j0;", "onCancel", "()V", "a", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class j implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<j0> f40128a;

        /* JADX WARN: Multi-variable type inference failed */
        j(n<? super j0> nVar) {
            this.f40128a = nVar;
        }

        @Override // ir.c.a
        public void a() {
            n<j0> nVar = this.f40128a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(j0.f45804a));
        }

        @Override // ir.c.a
        public void onCancel() {
            n<j0> nVar = this.f40128a;
            u.Companion companion = l30.u.INSTANCE;
            nVar.resumeWith(l30.u.b(l30.v.a(new CancellationException("Animation cancelled"))));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2262b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(d callback) {
        d dVarM = m();
        if (dVarM != null) {
            dVarM.a();
        }
        x(callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final c k() {
        return (c) this.map.getValue();
    }

    private final Object l() {
        return this.movementOwner.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d m() {
        return (d) this.onMapChanged.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(c map, ir.a update, int durationMs, n<? super j0> continuation) {
        j jVar = new j(continuation);
        if (durationMs == Integer.MAX_VALUE) {
            map.c(update, jVar);
        } else {
            map.b(update, durationMs, jVar);
        }
        j(new i(map));
    }

    private final void t(c cVar) {
        this.map.setValue(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(Object obj) {
        this.movementOwner.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(d dVar) {
        this.onMapChanged.setValue(dVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(ir.a r7, int r8, kotlin.coroutines.Continuation<? super l30.j0> r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C2262b.i(ir.a, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final CameraPosition n() {
        return o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CameraPosition o() {
        return (CameraPosition) this.rawPosition.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean p() {
        return ((Boolean) this.isMoving.getValue()).booleanValue();
    }

    public final void q(ir.a update) {
        s.i(update, "update");
        synchronized (this.lock) {
            try {
                c cVarK = k();
                v(null);
                if (cVarK == null) {
                    j(new h(update));
                } else {
                    cVarK.h(update);
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void s(EnumC2258a enumC2258a) {
        s.i(enumC2258a, "<set-?>");
        this.cameraMoveStartedReason.setValue(enumC2258a);
    }

    public final void u(c map) {
        synchronized (this.lock) {
            try {
                if (k() == null && map == null) {
                    return;
                }
                if (k() != null && map != null) {
                    throw new IllegalStateException("CameraPositionState may only be associated with one GoogleMap at a time");
                }
                t(map);
                if (map == null) {
                    w(false);
                } else {
                    map.h(b.a(n()));
                }
                d dVarM = m();
                if (dVarM != null) {
                    x(null);
                    dVarM.b(map);
                    j0 j0Var = j0.f45804a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void w(boolean z11) {
        this.isMoving.setValue(Boolean.valueOf(z11));
    }

    public final void y(CameraPosition value) {
        s.i(value, "value");
        synchronized (this.lock) {
            try {
                c cVarK = k();
                if (cVarK == null) {
                    z(value);
                } else {
                    cVarK.h(b.a(value));
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void z(CameraPosition cameraPosition) {
        s.i(cameraPosition, "<set-?>");
        this.rawPosition.setValue(cameraPosition);
    }

    public C2262b(CameraPosition position) {
        s.i(position, "position");
        this.isMoving = C3886n5.e(Boolean.FALSE, null, 2, null);
        this.cameraMoveStartedReason = C3886n5.e(EnumC2258a.NO_MOVEMENT_YET, null, 2, null);
        this.rawPosition = C3886n5.e(position, null, 2, null);
        this.lock = j0.f45804a;
        this.map = C3886n5.e(null, null, 2, null);
        this.onMapChanged = C3886n5.e(null, null, 2, null);
        this.movementOwner = C3886n5.e(null, null, 2, null);
    }

    public /* synthetic */ C2262b(CameraPosition cameraPosition, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new CameraPosition(new LatLng(0.0d, 0.0d), 0.0f, 0.0f, 0.0f) : cameraPosition);
    }

    /* JADX INFO: renamed from: ix.b$d */
    /* JADX INFO: compiled from: CameraPositionState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bâ\u0080\u0001\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lix/b$d;", "", "Lir/c;", "newMap", "Ll30/j0;", "b", "(Lir/c;)V", "a", "()V", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private interface d {
        void a();

        void b(c newMap);

        /* JADX INFO: renamed from: ix.b$d$a */
        /* JADX INFO: compiled from: CameraPositionState.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a {
            public static void a(d dVar) {
            }
        }
    }
}
