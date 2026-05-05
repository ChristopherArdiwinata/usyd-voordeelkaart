package androidx.view;

import com.adyen.threeds2.R;
import f70.b2;
import f70.e1;
import f70.p0;
import f70.w2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;
import p30.h;
import z30.p;

/* JADX INFO: renamed from: androidx.lifecycle.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CoroutineLiveData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00122\u0010\r\u001a.\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007j\b\u0012\u0004\u0012\u00028\u0000`\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0014\u0010\u0013R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/lifecycle/h;", "T", "Landroidx/lifecycle/i0;", "Lp30/h;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/g0;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "Landroidx/lifecycle/Block;", "block", "<init>", "(Lp30/h;JLz30/p;)V", "s", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "()V", "k", "Landroidx/lifecycle/d;", "m", "Landroidx/lifecycle/d;", "blockRunner", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C1399h<T> extends i0<T> {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private C1391d<T> blockRunner;

    /* JADX INFO: renamed from: androidx.lifecycle.h$a */
    /* JADX INFO: compiled from: CoroutineLiveData.kt */
    @f(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {228}, m = "clearSource$lifecycle_livedata", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f7664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C1399h<T> f7665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f7666c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C1399h<T> c1399h, Continuation<? super a> continuation) {
            super(continuation);
            this.f7665b = c1399h;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f7664a = obj;
            this.f7666c |= Integer.MIN_VALUE;
            return this.f7665b.s(this);
        }
    }

    public C1399h(h context, long j11, p<? super InterfaceC1398g0<T>, ? super Continuation<? super j0>, ? extends Object> block) {
        s.i(context, "context");
        s.i(block, "block");
        this.blockRunner = new C1391d<>(this, block, j11, p0.a(e1.c().Z1().plus(context).plus(w2.a((b2) context.get(b2.INSTANCE)))), new z30.a() { // from class: androidx.lifecycle.g
            @Override // z30.a
            public final Object invoke() {
                return C1399h.r(this.f7662a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r(C1399h c1399h) {
        c1399h.blockRunner = null;
        return j0.f45804a;
    }

    @Override // androidx.view.i0, androidx.view.AbstractC1396f0
    protected void j() {
        super.j();
        C1391d<T> c1391d = this.blockRunner;
        if (c1391d != null) {
            c1391d.h();
        }
    }

    @Override // androidx.view.i0, androidx.view.AbstractC1396f0
    protected void k() {
        super.k();
        C1391d<T> c1391d = this.blockRunner;
        if (c1391d != null) {
            c1391d.g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(kotlin.coroutines.Continuation<? super l30.j0> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.view.C1399h.a
            if (r0 == 0) goto L13
            r0 = r5
            androidx.lifecycle.h$a r0 = (androidx.view.C1399h.a) r0
            int r1 = r0.f7666c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7666c = r1
            goto L18
        L13:
            androidx.lifecycle.h$a r0 = new androidx.lifecycle.h$a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f7664a
            q30.b.f()
            int r0 = r0.f7666c
            if (r0 == 0) goto L24
            r1 = 1
            if (r0 != r1) goto L28
        L24:
            l30.v.b(r5)
            goto L30
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L30:
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.view.C1399h.s(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
