package kotlin;

import com.adyen.threeds2.R;
import f70.b2;
import f70.e2;
import f70.k;
import f70.l0;
import f70.o0;
import f70.p0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import n4.j;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: z3.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R0\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0018\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lz3/u1;", "Lz3/g4;", "Lf70/l0;", "Lp30/h;", "parentCoroutineContext", "Lkotlin/Function2;", "Lf70/o0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "task", "<init>", "(Lp30/h;Lz30/p;)V", "c", "()V", "h", "d", "context", "", "exception", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "a", "Lp30/h;", "b", "Lz30/p;", "Lf70/o0;", "scope", "Lf70/b2;", "Lf70/b2;", "job", "Lp30/h$c;", "getKey", "()Lp30/h$c;", "key", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3931u1 implements InterfaceC3836g4, l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final h parentCoroutineContext;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<o0, Continuation<? super j0>, Object> task;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final o0 scope;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private b2 job;

    /* JADX WARN: Multi-variable type inference failed */
    public C3931u1(h hVar, p<? super o0, ? super Continuation<? super j0>, ? extends Object> pVar) {
        this.parentCoroutineContext = hVar;
        this.task = pVar;
        this.scope = p0.a(hVar.plus(this));
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
        b2 b2Var = this.job;
        if (b2Var != null) {
            e2.e(b2Var, "Old job was still running!", null, 2, null);
        }
        this.job = k.d(this.scope, null, null, this.task, 3, null);
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
        b2 b2Var = this.job;
        if (b2Var != null) {
            b2Var.k(new C3945w1());
        }
        this.job = null;
    }

    @Override // p30.h
    public /* bridge */ <R> R fold(R r11, p<? super R, ? super h.b, ? extends R> pVar) {
        return (R) l0.a.a(this, r11, pVar);
    }

    @Override // p30.h.b, p30.h
    public /* bridge */ <E extends h.b> E get(h.c<E> cVar) {
        return (E) l0.a.b(this, cVar);
    }

    @Override // p30.h.b
    public h.c<?> getKey() {
        return l0.INSTANCE;
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
        b2 b2Var = this.job;
        if (b2Var != null) {
            b2Var.k(new C3945w1());
        }
        this.job = null;
    }

    @Override // f70.l0
    public void handleException(h context, Throwable exception) throws Throwable {
        j jVar = (j) context.get(j.INSTANCE);
        if (jVar != null) {
            jVar.a(exception, this);
        }
        l0 l0Var = (l0) this.parentCoroutineContext.get(l0.INSTANCE);
        if (l0Var == null) {
            throw exception;
        }
        l0Var.handleException(context, exception);
    }

    @Override // p30.h
    public /* bridge */ h minusKey(h.c<?> cVar) {
        return l0.a.c(this, cVar);
    }

    @Override // p30.h
    public /* bridge */ h plus(h hVar) {
        return l0.a.d(this, hVar);
    }
}
