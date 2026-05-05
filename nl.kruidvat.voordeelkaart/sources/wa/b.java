package wa;

import com.adyen.threeds2.R;
import h70.s;
import h70.u;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import va.b;
import wa.b;
import z30.p;
import za.i0;

/* JADX INFO: compiled from: ContraintControllers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00168$X¤\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lwa/b;", "T", "Lwa/e;", "Lxa/h;", "tracker", "<init>", "(Lxa/h;)V", "value", "", "f", "(Ljava/lang/Object;)Z", "Lra/d;", "constraints", "Li70/g;", "Lva/b;", "a", "(Lra/d;)Li70/g;", "Lza/i0;", "workSpec", "b", "(Lza/i0;)Z", "Lxa/h;", "", "e", "()I", "getReason$annotations", "()V", "reason", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class b<T> implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final xa.h<T> tracker;

    /* JADX INFO: compiled from: ContraintControllers.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.work.impl.constraints.controllers.BaseConstraintController$track$1", f = "ContraintControllers.kt", l = {R.styleable.AppCompatTheme_dialogTheme}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lh70/u;", "Lva/b;", "Ll30/j0;", "<anonymous>", "(Lh70/u;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends m implements p<u<? super va.b>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f83572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b<T> f83573c;

        /* JADX INFO: renamed from: wa.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContraintControllers.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"wa/b$a$a", "Lva/a;", "newValue", "Ll30/j0;", "a", "(Ljava/lang/Object;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C1243a implements va.a<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b<T> f83574a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u<va.b> f83575b;

            /* JADX WARN: Multi-variable type inference failed */
            C1243a(b<T> bVar, u<? super va.b> uVar) {
                this.f83574a = bVar;
                this.f83575b = uVar;
            }

            @Override // va.a
            public void a(T newValue) {
                this.f83575b.d0().a(this.f83574a.f(newValue) ? new b.ConstraintsNotMet(this.f83574a.e()) : b.a.f80352a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<T> bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f83573c = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final j0 l(b bVar, C1243a c1243a) {
            bVar.tracker.g(c1243a);
            return j0.f45804a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f83573c, continuation);
            aVar.f83572b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(u<? super va.b> uVar, Continuation<? super j0> continuation) {
            return ((a) create(uVar, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f83571a;
            if (i11 == 0) {
                v.b(obj);
                u uVar = (u) this.f83572b;
                final C1243a c1243a = new C1243a(this.f83573c, uVar);
                ((b) this.f83573c).tracker.c(c1243a);
                final b<T> bVar = this.f83573c;
                z30.a aVar = new z30.a() { // from class: wa.a
                    @Override // z30.a
                    public final Object invoke() {
                        return b.a.l(bVar, c1243a);
                    }
                };
                this.f83571a = 1;
                if (s.b(uVar, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public b(xa.h<T> tracker) {
        kotlin.jvm.internal.s.i(tracker, "tracker");
        this.tracker = tracker;
    }

    @Override // wa.e
    public i70.g<va.b> a(ra.d constraints) {
        kotlin.jvm.internal.s.i(constraints, "constraints");
        return i70.i.e(new a(this, null));
    }

    @Override // wa.e
    public boolean b(i0 workSpec) {
        kotlin.jvm.internal.s.i(workSpec, "workSpec");
        return c(workSpec) && f(this.tracker.f());
    }

    protected abstract int e();

    protected abstract boolean f(T value);
}
