package x3;

import com.adyen.threeds2.R;
import i2.o3;
import k4.y;
import k4.z;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000 \f2\u00020\u0001:\u0001\u0010B\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lx3/v;", "Lx3/s;", "Li2/b;", "", "Li2/o;", "anim", "<init>", "(Li2/b;)V", "()V", "Ll30/j0;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "targetValue", "d", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Li2/b;", "()F", "distanceFraction", "", "c", "()Z", "isAnimating", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class v implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final k4.v<v, Float> f85776c = y.e(new z30.p() { // from class: x3.t
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return v.h((z) obj, (v) obj2);
        }
    }, new z30.l() { // from class: x3.u
        @Override // z30.l
        public final Object invoke(Object obj) {
            return v.i(((Float) obj).floatValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final i2.b<Float, i2.o> anim;

    /* JADX INFO: renamed from: x3.v$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lx3/v$a;", "", "<init>", "()V", "Lk4/v;", "Lx3/v;", "", "Saver", "Lk4/v;", "a", "()Lk4/v;", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final k4.v<v, Float> a() {
            return v.f85776c;
        }

        private Companion() {
        }
    }

    private v(i2.b<Float, i2.o> bVar) {
        this.anim = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float h(z zVar, v vVar) {
        return vVar.anim.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v i(float f11) {
        return new v(new i2.b(Float.valueOf(f11), o3.L(kotlin.jvm.internal.l.f45120a), null, null, 12, null));
    }

    @Override // x3.s
    public float a() {
        return this.anim.q().floatValue();
    }

    @Override // x3.s
    public Object b(Continuation<? super j0> continuation) {
        Object objH = i2.b.h(this.anim, kotlin.coroutines.jvm.internal.b.c(0.0f), null, null, null, continuation, 14, null);
        return objH == q30.b.f() ? objH : j0.f45804a;
    }

    @Override // x3.s
    public boolean c() {
        return this.anim.t();
    }

    @Override // x3.s
    public Object d(float f11, Continuation<? super j0> continuation) {
        Object objX = this.anim.x(kotlin.coroutines.jvm.internal.b.c(f11), continuation);
        return objX == q30.b.f() ? objX : j0.f45804a;
    }

    @Override // x3.s
    public Object e(Continuation<? super j0> continuation) {
        Object objH = i2.b.h(this.anim, kotlin.coroutines.jvm.internal.b.c(1.0f), null, null, null, continuation, 14, null);
        return objH == q30.b.f() ? objH : j0.f45804a;
    }

    public v() {
        this(new i2.b(Float.valueOf(0.0f), o3.L(kotlin.jvm.internal.l.f45120a), null, null, 12, null));
    }
}
