package kotlin;

import com.adyen.threeds2.R;
import f70.n;
import f70.p;
import h4.e;
import kotlin.C3824f;
import kotlin.InterfaceC3959y1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.h;
import l30.j0;
import l30.u;
import l30.v;
import p30.h;
import z30.l;

/* JADX INFO: renamed from: z3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BroadcastFrameClock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\fH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lz3/f;", "Lz3/y1;", "Lkotlin/Function0;", "Ll30/j0;", "onNewAwaiters", "<init>", "(Lz30/a;)V", "", "timeNanos", "h", "(J)V", "R", "Lkotlin/Function1;", "onFrame", "c1", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lz30/a;", "Lh4/e;", "Lz3/f$a;", "b", "Lh4/e;", "queue", "", "d", "()Z", "hasAwaiters", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3824f implements InterfaceC3959y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.a<j0> onNewAwaiters;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final e<a<?>> queue = new e<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z3.f$a */
    /* JADX INFO: compiled from: BroadcastFrameClock.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0016"}, d2 = {"Lz3/f$a;", "R", "Lh4/e$a;", "Lkotlin/Function1;", "", "onFrame", "Lf70/n;", "continuation", "<init>", "(Lz30/l;Lf70/n;)V", "Ll30/j0;", "a", "()V", "", "exception", "b", "(Ljava/lang/Throwable;)V", "timeNanos", "c", "(J)V", "Lf70/n;", "Lz30/l;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a<R> extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private n<? super R> continuation;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private l<? super Long, ? extends R> onFrame;

        public a(l<? super Long, ? extends R> lVar, n<? super R> nVar) {
            this.continuation = nVar;
            this.onFrame = lVar;
        }

        @Override // h4.e.a
        public void a() {
            this.onFrame = null;
            this.continuation = null;
        }

        @Override // h4.e.a
        public void b(Throwable exception) {
            n<? super R> nVar = this.continuation;
            if (nVar != null) {
                u.Companion companion = u.INSTANCE;
                nVar.resumeWith(u.b(v.a(exception)));
            }
        }

        public final void c(long timeNanos) {
            n<? super R> nVar;
            Object objB;
            l<? super Long, ? extends R> lVar = this.onFrame;
            if (lVar == null || (nVar = this.continuation) == null) {
                return;
            }
            try {
                u.Companion companion = u.INSTANCE;
                objB = u.b(lVar.invoke(Long.valueOf(timeNanos)));
            } catch (Throwable th2) {
                u.Companion companion2 = u.INSTANCE;
                objB = u.b(v.a(th2));
            }
            nVar.resumeWith(objB);
        }
    }

    /* JADX INFO: renamed from: z3.f$b */
    /* JADX INFO: compiled from: BroadcastFrameClock.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b implements l<Throwable, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC3838h f91502a;

        b(InterfaceC3838h interfaceC3838h) {
            this.f91502a = interfaceC3838h;
        }

        public final void a(Throwable th2) {
            this.f91502a.cancel();
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Throwable th2) {
            a(th2);
            return j0.f45804a;
        }
    }

    public C3824f(z30.a<j0> aVar) {
        this.onNewAwaiters = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 i(long j11, a aVar) {
        aVar.c(j11);
        return j0.f45804a;
    }

    @Override // kotlin.InterfaceC3959y1
    public <R> Object c1(l<? super Long, ? extends R> lVar, Continuation<? super R> continuation) {
        p pVar = new p(q30.b.c(continuation), 1);
        pVar.B();
        pVar.v(new b(this.queue.b(new a(lVar, pVar), this.onNewAwaiters)));
        Object objU = pVar.u();
        if (objU == q30.b.f()) {
            h.c(continuation);
        }
        return objU;
    }

    public final boolean d() {
        return this.queue.f();
    }

    @Override // p30.h
    public /* bridge */ <R> R fold(R r11, z30.p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) InterfaceC3959y1.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public /* bridge */ <E extends h.b> E get(h.c<E> cVar) {
        return (E) InterfaceC3959y1.a.b(this, cVar);
    }

    public final void h(final long timeNanos) {
        this.queue.e(new l() { // from class: z3.e
            @Override // z30.l
            public final Object invoke(Object obj) {
                return C3824f.i(timeNanos, (C3824f.a) obj);
            }
        });
    }

    @Override // p30.h
    public /* bridge */ p30.h minusKey(h.c<?> cVar) {
        return InterfaceC3959y1.a.c(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ p30.h plus(p30.h hVar) {
        return InterfaceC3959y1.a.d(this, hVar);
    }
}
