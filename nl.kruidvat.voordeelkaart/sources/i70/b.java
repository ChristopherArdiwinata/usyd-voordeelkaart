package i70;

import com.adyen.threeds2.R;
import kotlin.AbstractC2348d;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BO\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0015\u0010\u0016R6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Li70/b;", "T", "Li70/d;", "Lkotlin/Function2;", "Lh70/u;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "block", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "<init>", "(Lz30/p;Lp30/h;ILh70/a;)V", "scope", "i", "(Lh70/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lj70/d;", "j", "(Lp30/h;ILh70/a;)Lj70/d;", "e", "Lz30/p;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class b<T> extends d<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final z30.p<h70.u<? super T>, Continuation<? super l30.j0>, Object> block;

    /* JADX INFO: compiled from: Builders.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {330}, m = "collectTo")
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f36836a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f36837b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b<T> f36838c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f36839d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<T> bVar, Continuation<? super a> continuation) {
            super(continuation);
            this.f36838c = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f36837b = obj;
            this.f36839d |= Integer.MIN_VALUE;
            return this.f36838c.i(null, this);
        }
    }

    public /* synthetic */ b(z30.p pVar, p30.h hVar, int i11, h70.a aVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(pVar, (i12 & 2) != 0 ? p30.i.f60821a : hVar, (i12 & 4) != 0 ? -2 : i11, (i12 & 8) != 0 ? h70.a.SUSPEND : aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // i70.d, kotlin.AbstractC2348d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected java.lang.Object i(h70.u<? super T> r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof i70.b.a
            if (r0 == 0) goto L13
            r0 = r6
            i70.b$a r0 = (i70.b.a) r0
            int r1 = r0.f36839d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f36839d = r1
            goto L18
        L13:
            i70.b$a r0 = new i70.b$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f36837b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f36839d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f36836a
            h70.u r5 = (h70.u) r5
            l30.v.b(r6)
            goto L43
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            l30.v.b(r6)
            r0.f36836a = r5
            r0.f36839d = r3
            java.lang.Object r6 = super.i(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            boolean r5 = r5.m()
            if (r5 == 0) goto L4c
            l30.j0 r5 = l30.j0.f45804a
            return r5
        L4c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: i70.b.i(h70.u, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // i70.d, kotlin.AbstractC2348d
    protected AbstractC2348d<T> j(p30.h context, int capacity, h70.a onBufferOverflow) {
        return new b(this.block, context, capacity, onBufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(z30.p<? super h70.u<? super T>, ? super Continuation<? super l30.j0>, ? extends Object> pVar, p30.h hVar, int i11, h70.a aVar) {
        super(pVar, hVar, i11, aVar);
        this.block = pVar;
    }
}
