package kotlin;

import com.adyen.threeds2.R;
import k4.v;
import k4.y;
import k4.z;
import kotlin.C2755s1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import l6.e;
import q30.b;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: p3.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001\u0013B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u001cR\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010#\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lp3/s1;", "", "Lp3/t1;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "<init>", "(Lp3/t1;Lz30/l;)V", "Ll6/e;", "i", "()Ll6/e;", "Ll30/j0;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "j", "()F", "Lp3/h;", "a", "Lp3/h;", "f", "()Lp3/h;", "anchoredDraggableState", "b", "Ll6/e;", "getDensity$material", "k", "(Ll6/e;)V", "density", "h", "()Z", "isOpen", "g", "()Lp3/t1;", "currentValue", "c", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2755s1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2677h<EnumC2761t1> anchoredDraggableState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private e density;

    /* JADX INFO: renamed from: p3.s1$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lp3/s1$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lp3/t1;", "", "confirmStateChange", "Lk4/v;", "Lp3/s1;", "c", "(Lz30/l;)Lk4/v;", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EnumC2761t1 d(z zVar, C2755s1 c2755s1) {
            return c2755s1.g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C2755s1 e(l lVar, EnumC2761t1 enumC2761t1) {
            return new C2755s1(enumC2761t1, lVar);
        }

        public final v<C2755s1, EnumC2761t1> c(final l<? super EnumC2761t1, Boolean> confirmStateChange) {
            return y.e(new p() { // from class: p3.q1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C2755s1.Companion.d((z) obj, (C2755s1) obj2);
                }
            }, new l() { // from class: p3.r1
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C2755s1.Companion.e(confirmStateChange, (EnumC2761t1) obj);
                }
            });
        }

        private Companion() {
        }
    }

    public C2755s1(EnumC2761t1 enumC2761t1, l<? super EnumC2761t1, Boolean> lVar) {
        this.anchoredDraggableState = new C2677h<>(enumC2761t1, new l() { // from class: p3.o1
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Float.valueOf(C2755s1.c(this.f60623a, ((Float) obj).floatValue()));
            }
        }, new a() { // from class: p3.p1
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(C2755s1.d(this.f60659a));
            }
        }, C2714m1.f60575d, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(C2755s1 c2755s1, float f11) {
        return c2755s1.i().O1(C2714m1.f60573b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(C2755s1 c2755s1) {
        return c2755s1.i().O1(C2714m1.f60574c);
    }

    private final e i() {
        e eVar = this.density;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the Drawer composable?").toString());
    }

    public final Object e(Continuation<? super j0> continuation) {
        Object objG = C2635b.g(this.anchoredDraggableState, EnumC2761t1.Closed, 0.0f, continuation, 2, null);
        return objG == b.f() ? objG : j0.f45804a;
    }

    public final C2677h<EnumC2761t1> f() {
        return this.anchoredDraggableState;
    }

    public final EnumC2761t1 g() {
        return this.anchoredDraggableState.s();
    }

    public final boolean h() {
        return g() == EnumC2761t1.Open;
    }

    public final float j() {
        return this.anchoredDraggableState.B();
    }

    public final void k(e eVar) {
        this.density = eVar;
    }
}
