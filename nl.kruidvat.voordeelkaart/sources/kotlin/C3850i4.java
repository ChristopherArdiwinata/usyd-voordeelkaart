package kotlin;

import com.adyen.threeds2.R;
import f70.a0;
import f70.b2;
import f70.d2;
import f70.l0;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import n4.j;
import p30.a;
import p30.h;
import p30.i;

/* JADX INFO: renamed from: z3.i4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \t2\u00020\u00012\u00020\u0002:\u0001\u000eB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0014\u001a\u00060\u0011j\u0002`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lz3/i4;", "Lf70/o0;", "Lz3/g4;", "Lp30/h;", "parentContext", "overlayContext", "<init>", "(Lp30/h;Lp30/h;)V", "Ll30/j0;", "e", "()V", "c", "h", "d", "a", "Lp30/h;", "b", "", "Landroidx/compose/runtime/platform/SynchronizedObject;", "Ljava/lang/Object;", "lock", "_coroutineContext", "getCoroutineContext", "()Lp30/h;", "coroutineContext", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3850i4 implements o0, InterfaceC3836g4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f91538f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f91539g = new C3845i();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h parentContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h overlayContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Object lock = this;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private volatile h _coroutineContext;

    /* JADX INFO: renamed from: z3.i4$b */
    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"z3/i4$b", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f91544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C3850i4 f91545b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l0.Companion companion, j jVar, C3850i4 c3850i4) {
            super(companion);
            this.f91544a = jVar;
            this.f91545b = c3850i4;
        }

        @Override // f70.l0
        public void handleException(h context, Throwable exception) throws Throwable {
            this.f91544a.a(exception, this.f91545b);
            h hVar = this.f91545b.overlayContext;
            l0.Companion companion = l0.INSTANCE;
            l0 l0Var = (l0) hVar.get(companion);
            if (l0Var != null) {
                l0Var.handleException(context, exception);
                return;
            }
            l0 l0Var2 = (l0) this.f91545b.parentContext.get(companion);
            if (l0Var2 == null) {
                throw exception;
            }
            l0Var2.handleException(context, exception);
        }
    }

    public C3850i4(h hVar, h hVar2) {
        this.parentContext = hVar;
        this.overlayContext = hVar2;
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
        e();
    }

    public final void e() {
        synchronized (this.lock) {
            try {
                h hVar = this._coroutineContext;
                if (hVar == null) {
                    this._coroutineContext = f91539g;
                } else {
                    d2.d(hVar, new C3847i1());
                }
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f70.o0
    public h getCoroutineContext() {
        h hVarPlus;
        h hVar = this._coroutineContext;
        if (hVar == null || hVar == f91539g) {
            j jVar = (j) this.parentContext.get(j.INSTANCE);
            h bVar = jVar != null ? new b(l0.INSTANCE, jVar, this) : i.f60821a;
            synchronized (this.lock) {
                try {
                    hVarPlus = this._coroutineContext;
                    if (hVarPlus == null) {
                        h hVar2 = this.parentContext;
                        hVarPlus = hVar2.plus(d2.a((b2) hVar2.get(b2.INSTANCE))).plus(this.overlayContext).plus(bVar);
                    } else if (hVarPlus == f91539g) {
                        h hVar3 = this.parentContext;
                        a0 a0VarA = d2.a((b2) hVar3.get(b2.INSTANCE));
                        a0VarA.k(new C3847i1());
                        hVarPlus = hVar3.plus(a0VarA).plus(this.overlayContext).plus(bVar);
                    }
                    this._coroutineContext = hVarPlus;
                    j0 j0Var = j0.f45804a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            hVar = hVarPlus;
        }
        s.f(hVar);
        return hVar;
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
        e();
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
    }
}
