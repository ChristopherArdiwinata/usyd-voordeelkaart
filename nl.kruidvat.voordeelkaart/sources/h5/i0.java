package h5;

import android.os.SystemClock;
import android.view.MotionEvent;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerInteropFilter.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR.\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR \u0010#\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u001f\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lh5/i0;", "Lh5/g0;", "<init>", "()V", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "", "d", "Lz30/l;", "b", "()Lz30/l;", "g", "(Lz30/l;)V", "onTouchEvent", "Lh5/p0;", "value", "e", "Lh5/p0;", "getRequestDisallowInterceptTouchEvent", "()Lh5/p0;", "m", "(Lh5/p0;)V", "requestDisallowInterceptTouchEvent", "f", "Z", "a", "()Z", "c", "(Z)V", "disallowIntercept", "Lh5/f0;", "Lh5/f0;", "t", "()Lh5/f0;", "getPointerInputFilter$annotations", "pointerInputFilter", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i0 implements g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public z30.l<? super MotionEvent, Boolean> onTouchEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private p0 requestDisallowInterceptTouchEvent;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean disallowIntercept;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final f0 pointerInputFilter = new b();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lh5/i0$a;", "", "<init>", "(Ljava/lang/String;I)V", "Unknown", "Dispatching", "NotDispatching", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Unknown = new a("Unknown", 0);
        public static final a Dispatching = new a("Dispatching", 1);
        public static final a NotDispatching = new a("NotDispatching", 2);

        static {
            a[] aVarArrA = a();
            $VALUES = aVarArrA;
            $ENTRIES = r30.b.a(aVarArrA);
        }

        private a(String str, int i11) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{Unknown, Dispatching, NotDispatching};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0004R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001d"}, d2 = {"h5/i0$b", "Lh5/f0;", "Ll30/j0;", "i", "()V", "Lh5/n;", "pointerEvent", "", "shouldConsume", "h", "(Lh5/n;Z)V", "j", "(Lh5/n;)V", "Lh5/p;", "pass", "Ll6/s;", "bounds", "e", "(Lh5/n;Lh5/p;J)V", "d", "Lh5/i0$a;", "b", "Lh5/i0$a;", "state", "c", "Lh5/n;", "lastEventDispatchedToInitialPass", "()Z", "shareWithSiblings", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends f0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private a state = a.Unknown;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private n lastEventDispatchedToInitialPass;

        /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "Ll30/j0;", "a", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 0, 0})
        static final class a extends kotlin.jvm.internal.u implements z30.l<MotionEvent, l30.j0> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ i0 f34392c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i0 i0Var) {
                super(1);
                this.f34392c = i0Var;
            }

            public final void a(MotionEvent motionEvent) {
                if (motionEvent.getActionMasked() != 0) {
                    this.f34392c.b().invoke(motionEvent);
                } else {
                    b.this.state = this.f34392c.b().invoke(motionEvent).booleanValue() ? a.Dispatching : a.NotDispatching;
                }
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(MotionEvent motionEvent) {
                a(motionEvent);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: renamed from: h5.i0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "Ll30/j0;", "a", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 0, 0})
        static final class C0481b extends kotlin.jvm.internal.u implements z30.l<MotionEvent, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i0 f34393b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0481b(i0 i0Var) {
                super(1);
                this.f34393b = i0Var;
            }

            public final void a(MotionEvent motionEvent) {
                this.f34393b.b().invoke(motionEvent);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(MotionEvent motionEvent) {
                a(motionEvent);
                return l30.j0.f45804a;
            }
        }

        /* JADX INFO: compiled from: PointerInteropFilter.android.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/MotionEvent;", "motionEvent", "Ll30/j0;", "a", "(Landroid/view/MotionEvent;)V"}, k = 3, mv = {2, 0, 0})
        static final class c extends kotlin.jvm.internal.u implements z30.l<MotionEvent, l30.j0> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i0 f34394b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(i0 i0Var) {
                super(1);
                this.f34394b = i0Var;
            }

            public final void a(MotionEvent motionEvent) {
                this.f34394b.b().invoke(motionEvent);
            }

            @Override // z30.l
            public /* bridge */ /* synthetic */ l30.j0 invoke(MotionEvent motionEvent) {
                a(motionEvent);
                return l30.j0.f45804a;
            }
        }

        b() {
        }

        private final void h(n pointerEvent, boolean shouldConsume) {
            List<PointerInputChange> listC = pointerEvent.c();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (listC.get(i11).p()) {
                    j(pointerEvent);
                    return;
                }
            }
            InterfaceC2371a0 layoutCoordinates = getLayoutCoordinates();
            if (layoutCoordinates == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            k0.c(pointerEvent, layoutCoordinates.u0(u4.e.INSTANCE.c()), new a(i0.this));
            if (this.state == a.Dispatching) {
                if (shouldConsume) {
                    int size2 = listC.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        listC.get(i12).a();
                    }
                }
                g internalPointerEvent = pointerEvent.getInternalPointerEvent();
                if (internalPointerEvent != null) {
                    internalPointerEvent.e(!i0.this.getDisallowIntercept());
                }
            }
        }

        private final void i() {
            this.state = a.Unknown;
            i0.this.c(false);
            this.lastEventDispatchedToInitialPass = null;
        }

        private final void j(n pointerEvent) {
            if (this.state == a.Dispatching) {
                InterfaceC2371a0 layoutCoordinates = getLayoutCoordinates();
                if (layoutCoordinates == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                k0.b(pointerEvent, layoutCoordinates.u0(u4.e.INSTANCE.c()), new c(i0.this));
            }
            this.state = a.NotDispatching;
        }

        @Override // h5.f0
        public boolean c() {
            return true;
        }

        @Override // h5.f0
        public void d() {
            if (this.state == a.Dispatching) {
                k0.a(SystemClock.uptimeMillis(), new C0481b(i0.this));
                i();
            }
        }

        @Override // h5.f0
        public void e(n pointerEvent, p pass, long bounds) {
            boolean z11;
            boolean z12;
            boolean z13;
            List<PointerInputChange> listC = pointerEvent.c();
            int size = listC.size();
            for (int i11 = 0; i11 < size; i11++) {
                PointerInputChange pointerInputChange = listC.get(i11);
                if (o.b(pointerInputChange) || o.d(pointerInputChange)) {
                    z11 = false;
                    break;
                }
            }
            z11 = true;
            if (!z11) {
                z12 = false;
                break;
            }
            int size2 = listC.size();
            for (int i12 = 0; i12 < size2; i12++) {
                if (listC.get(i12).p()) {
                    z12 = false;
                    break;
                }
            }
            z12 = true;
            if (i0.this.getDisallowIntercept()) {
                z13 = true;
            } else {
                int size3 = listC.size();
                int i13 = 0;
                while (true) {
                    if (i13 < size3) {
                        PointerInputChange pointerInputChange2 = listC.get(i13);
                        if (o.b(pointerInputChange2) || o.d(pointerInputChange2)) {
                            break;
                        } else {
                            i13++;
                        }
                    } else if (z12) {
                        break;
                    } else {
                        z13 = false;
                    }
                }
                z13 = true;
            }
            if (this.state != a.NotDispatching) {
                if (pass == p.Initial && z13) {
                    this.lastEventDispatchedToInitialPass = pointerEvent;
                    h(pointerEvent, !z11 || i0.this.getDisallowIntercept());
                }
                if (pass == p.Main && z11 && kotlin.jvm.internal.s.e(pointerEvent, this.lastEventDispatchedToInitialPass) && i0.this.getDisallowIntercept()) {
                    int size4 = listC.size();
                    for (int i14 = 0; i14 < size4; i14++) {
                        listC.get(i14).a();
                    }
                }
                if (pass == p.Final && !z13 && !kotlin.jvm.internal.s.e(pointerEvent, this.lastEventDispatchedToInitialPass)) {
                    h(pointerEvent, true);
                }
            }
            if (pass == p.Final) {
                int size5 = listC.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        i();
                        break;
                    } else if (!o.d(listC.get(i15))) {
                        break;
                    } else {
                        i15++;
                    }
                }
                if (kotlin.jvm.internal.s.e(pointerEvent, this.lastEventDispatchedToInitialPass) && z11) {
                    int size6 = listC.size();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= size6) {
                            break;
                        }
                        if (!listC.get(i16).p()) {
                            i16++;
                        } else if (!i0.this.getDisallowIntercept()) {
                            j(pointerEvent);
                            return;
                        }
                    }
                    int size7 = listC.size();
                    for (int i17 = 0; i17 < size7; i17++) {
                        listC.get(i17).a();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getDisallowIntercept() {
        return this.disallowIntercept;
    }

    public final z30.l<MotionEvent, Boolean> b() {
        z30.l lVar = this.onTouchEvent;
        if (lVar != null) {
            return lVar;
        }
        kotlin.jvm.internal.s.y("onTouchEvent");
        return null;
    }

    public final void c(boolean z11) {
        this.disallowIntercept = z11;
    }

    public final void g(z30.l<? super MotionEvent, Boolean> lVar) {
        this.onTouchEvent = lVar;
    }

    public final void m(p0 p0Var) {
        p0 p0Var2 = this.requestDisallowInterceptTouchEvent;
        if (p0Var2 != null) {
            p0Var2.b(null);
        }
        this.requestDisallowInterceptTouchEvent = p0Var;
        if (p0Var != null) {
            p0Var.b(this);
        }
    }

    @Override // h5.g0
    /* JADX INFO: renamed from: t, reason: from getter */
    public f0 getPointerInputFilter() {
        return this.pointerInputFilter;
    }
}
