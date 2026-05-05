package kotlin;

import com.adyen.threeds2.R;
import k4.v;
import k4.y;
import k4.z;
import kotlin.C2523c;
import kotlin.C2553i;
import kotlin.C2588q;
import kotlin.C3286ea;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.e;
import q30.b;
import z30.a;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: v3.ea, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SwipeToDismissBox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0012BC\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R.\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00068\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010%\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0011\u0010(\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b'\u0010$R\u0011\u0010*\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b)\u0010$¨\u0006+"}, d2 = {"Lv3/ea;", "", "Lv3/fa;", "initialValue", "Ll6/e;", "density", "Lkotlin/Function1;", "", "confirmValueChange", "", "positionalThreshold", "<init>", "(Lv3/fa;Ll6/e;Lz30/l;Lz30/l;)V", "targetValue", "Ll30/j0;", "k", "(Lv3/fa;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lp2/q;", "a", "Lp2/q;", "c", "()Lp2/q;", "anchoredDraggableState", "b", "Lz30/l;", "g", "()Lz30/l;", "setPositionalThreshold$material3", "(Lz30/l;)V", "j", "()Z", "useFlingBehavior", "f", "()F", "offset", "d", "()Lv3/fa;", "currentValue", "i", "h", "settledValue", "e", "dismissDirection", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3286ea {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f77827d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C2588q<EnumC3301fa> anchoredDraggableState;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public l<? super Float, Float> positionalThreshold;

    /* JADX INFO: renamed from: v3.ea$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwipeToDismissBox.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lv3/ea$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lv3/fa;", "", "confirmValueChange", "", "positionalThreshold", "Ll6/e;", "density", "Lk4/v;", "Lv3/ea;", "c", "(Lz30/l;Lz30/l;Ll6/e;)Lk4/v;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final EnumC3301fa d(z zVar, C3286ea c3286ea) {
            return c3286ea.d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C3286ea e(e eVar, l lVar, l lVar2, EnumC3301fa enumC3301fa) {
            return new C3286ea(enumC3301fa, eVar, lVar, lVar2);
        }

        @l30.e
        public final v<C3286ea, EnumC3301fa> c(final l<? super EnumC3301fa, Boolean> confirmValueChange, final l<? super Float, Float> positionalThreshold, final e density) {
            return y.e(new p() { // from class: v3.ca
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return C3286ea.Companion.d((z) obj, (C3286ea) obj2);
                }
            }, new l() { // from class: v3.da
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return C3286ea.Companion.e(density, confirmValueChange, positionalThreshold, (EnumC3301fa) obj);
                }
            });
        }

        private Companion() {
        }
    }

    @l30.e
    public C3286ea(EnumC3301fa enumC3301fa, final e eVar, l<? super EnumC3301fa, Boolean> lVar, l<? super Float, Float> lVar2) {
        C2523c c2523c = C2523c.f59503a;
        this.anchoredDraggableState = C2553i.g(enumC3301fa, lVar2, new a() { // from class: v3.ba
            @Override // z30.a
            public final Object invoke() {
                return Float.valueOf(C3286ea.b(eVar));
            }
        }, c2523c.f(), c2523c.d(), lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b(e eVar) {
        return eVar.O1(C3226aa.f77430a);
    }

    public final C2588q<EnumC3301fa> c() {
        return this.anchoredDraggableState;
    }

    public final EnumC3301fa d() {
        return this.anchoredDraggableState.q();
    }

    public final EnumC3301fa e() {
        return (f() == 0.0f || Float.isNaN(f())) ? EnumC3301fa.Settled : f() > 0.0f ? EnumC3301fa.StartToEnd : EnumC3301fa.EndToStart;
    }

    public final float f() {
        return this.anchoredDraggableState.u();
    }

    public final l<Float, Float> g() {
        l lVar = this.positionalThreshold;
        if (lVar != null) {
            return lVar;
        }
        s.y("positionalThreshold");
        return null;
    }

    public final EnumC3301fa h() {
        return this.anchoredDraggableState.w();
    }

    public final EnumC3301fa i() {
        return this.anchoredDraggableState.y();
    }

    public final boolean j() {
        return this.positionalThreshold != null;
    }

    public final Object k(EnumC3301fa enumC3301fa, Continuation<? super j0> continuation) {
        Object objC = C2553i.C(this.anchoredDraggableState, enumC3301fa, continuation);
        return objC == b.f() ? objC : j0.f45804a;
    }
}
