package kotlin;

import com.adyen.threeds2.R;
import f70.n;
import f70.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.h;
import l30.j0;
import l30.u;
import q30.b;
import z30.l;

/* JADX INFO: renamed from: z3.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Latch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\f\u001a\u00060\u0001j\u0002`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\"\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lz3/t1;", "", "<init>", "()V", "Ll30/j0;", "d", "f", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/platform/SynchronizedObject;", "a", "Ljava/lang/Object;", "lock", "", "Lkotlin/coroutines/Continuation;", "b", "Ljava/util/List;", "awaiters", "spareList", "", "Z", "_isOpen", "e", "()Z", "isOpen", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3924t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object lock = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<Continuation<j0>> awaiters = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<Continuation<j0>> spareList = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean _isOpen = true;

    /* JADX INFO: renamed from: z3.t1$a */
    /* JADX INFO: compiled from: Latch.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a implements l<Throwable, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n<j0> f91737b;

        /* JADX WARN: Multi-variable type inference failed */
        a(n<? super j0> nVar) {
            this.f91737b = nVar;
        }

        public final void a(Throwable th2) {
            Object obj = C3924t1.this.lock;
            C3924t1 c3924t1 = C3924t1.this;
            n<j0> nVar = this.f91737b;
            synchronized (obj) {
                c3924t1.awaiters.remove(nVar);
                j0 j0Var = j0.f45804a;
            }
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    public final Object c(Continuation<? super j0> continuation) {
        if (e()) {
            return j0.f45804a;
        }
        p pVar = new p(b.c(continuation), 1);
        pVar.B();
        synchronized (this.lock) {
            this.awaiters.add(pVar);
        }
        pVar.v(new a(pVar));
        Object objU = pVar.u();
        if (objU == b.f()) {
            h.c(continuation);
        }
        return objU == b.f() ? objU : j0.f45804a;
    }

    public final void d() {
        synchronized (this.lock) {
            this._isOpen = false;
            j0 j0Var = j0.f45804a;
        }
    }

    public final boolean e() {
        boolean z11;
        synchronized (this.lock) {
            z11 = this._isOpen;
        }
        return z11;
    }

    public final void f() {
        synchronized (this.lock) {
            try {
                if (e()) {
                    return;
                }
                List<Continuation<j0>> list = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = list;
                this._isOpen = true;
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    Continuation<j0> continuation = list.get(i11);
                    u.Companion companion = u.INSTANCE;
                    continuation.resumeWith(u.b(j0.f45804a));
                }
                list.clear();
                j0 j0Var = j0.f45804a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
