package h4;

import com.adyen.threeds2.R;
import f2.q0;
import h4.e.a;
import kotlin.C3911r2;
import kotlin.InterfaceC3838h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l0;
import l30.j0;

/* JADX INFO: compiled from: AwaiterQueue.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00028\u00002\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u00060\u0003j\u0002`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0011\u0010&\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lh4/e;", "Lh4/e$a;", "A", "", "<init>", "()V", "awaiter", "Lkotlin/Function0;", "Ll30/j0;", "onFirstAwaiter", "Lz3/h;", "b", "(Lh4/e$a;Lz30/a;)Lz3/h;", "Lkotlin/Function1;", "resume", "e", "(Lz30/l;)V", "", "cause", "d", "(Ljava/lang/Throwable;)V", "Landroidx/compose/runtime/platform/SynchronizedObject;", "a", "Ljava/lang/Object;", "lock", "Ljava/lang/Throwable;", "failureCause", "Lh4/a;", "c", "Lh4/c;", "pendingAwaitersCountUnlocked", "Lf2/q0;", "Lf2/q0;", "awaiters", "spareList", "", "f", "()Z", "hasAwaiters", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e<A extends a> {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Throwable failureCause;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private q0<A> awaiters;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private q0<A> spareList;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c pendingAwaitersCountUnlocked = h4.a.b();

    /* JADX INFO: compiled from: AwaiterQueue.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lh4/e$a;", "", "<init>", "()V", "Ll30/j0;", "a", "", "exception", "b", "(Ljava/lang/Throwable;)V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class a {
        public abstract void a();

        public abstract void b(Throwable exception);
    }

    public e() {
        int i11 = 0;
        int i12 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.awaiters = new q0<>(i11, i12, defaultConstructorMarker);
        this.spareList = new q0<>(i11, i12, defaultConstructorMarker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(a aVar, e eVar, l0 l0Var) {
        int i11;
        aVar.a();
        c cVar = eVar.pendingAwaitersCountUnlocked;
        int i12 = l0Var.f45121a;
        do {
            i11 = cVar.get();
        } while (!cVar.compareAndSet(i11, ((i11 >>> 27) & 15) == i12 ? i11 - 1 : i11));
        return j0.f45804a;
    }

    public final InterfaceC3838h b(final A awaiter, z30.a<j0> onFirstAwaiter) {
        int i11;
        int i12;
        final l0 l0Var = new l0();
        l0Var.f45121a = -1;
        synchronized (this.lock) {
            Throwable th2 = this.failureCause;
            if (th2 != null) {
                awaiter.b(th2);
                return InterfaceC3838h.INSTANCE.c();
            }
            c cVar = this.pendingAwaitersCountUnlocked;
            do {
                i11 = cVar.get();
                i12 = i11 + 1;
            } while (!cVar.compareAndSet(i11, i12));
            boolean z11 = true;
            if ((134217727 & i12) != 1) {
                z11 = false;
            }
            l0Var.f45121a = (i12 >>> 27) & 15;
            this.awaiters.n(awaiter);
            if (z11 && onFirstAwaiter != null) {
                try {
                    onFirstAwaiter.invoke();
                } catch (Throwable th3) {
                    d(th3);
                }
            }
            return new C3911r2(new z30.a() { // from class: h4.d
                @Override // z30.a
                public final Object invoke() {
                    return e.c(awaiter, this, l0Var);
                }
            });
        }
    }

    public final void d(Throwable cause) {
        int i11;
        synchronized (this.lock) {
            try {
                if (this.failureCause != null) {
                    return;
                }
                this.failureCause = cause;
                q0<A> q0Var = this.awaiters;
                Object[] objArr = q0Var.content;
                int i12 = q0Var._size;
                for (int i13 = 0; i13 < i12; i13++) {
                    ((a) objArr[i13]).b(cause);
                }
                this.awaiters.u();
                c cVar = this.pendingAwaitersCountUnlocked;
                do {
                    i11 = cVar.get();
                } while (!cVar.compareAndSet(i11, h4.a.d(cVar, ((i11 >>> 27) & 15) + 1, 0)));
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void e(z30.l<? super A, j0> resume) {
        int i11;
        int i12;
        synchronized (this.lock) {
            try {
                q0<A> q0Var = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = q0Var;
                c cVar = this.pendingAwaitersCountUnlocked;
                do {
                    i11 = cVar.get();
                } while (!cVar.compareAndSet(i11, h4.a.d(cVar, ((i11 >>> 27) & 15) + 1, 0)));
                int i13 = q0Var.get_size();
                for (i12 = 0; i12 < i13; i12++) {
                    resume.invoke(q0Var.d(i12));
                }
                q0Var.u();
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean f() {
        return (this.pendingAwaitersCountUnlocked.get() & 134217727) > 0;
    }
}
