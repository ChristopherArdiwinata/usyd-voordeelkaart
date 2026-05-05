package t5;

import com.adyen.threeds2.R;
import f40.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0018\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR0\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006!"}, d2 = {"Lt5/f;", "", "", "viewportSize", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "scrollBy", "<init>", "(ILz30/p;)V", "delta", "Ll30/j0;", "e", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()V", "min", "max", "f", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "offset", "c", "(I)I", "h", "a", "I", "b", "Lz30/p;", "value", "F", "()F", "scrollAmount", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int viewportSize;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p<Float, Continuation<? super Float>, Object> scrollBy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private float scrollAmount;

    /* JADX INFO: compiled from: ComposeScrollCaptureCallback.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.scrollcapture.RelativeScroller", f = "ComposeScrollCaptureCallback.android.kt", l = {324}, m = "scrollBy", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f71070a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f71072c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f71070a = obj;
            this.f71072c |= Integer.MIN_VALUE;
            return f.this.e(0.0f, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(int i11, p<? super Float, ? super Continuation<? super Float>, ? extends Object> pVar) {
        this.viewportSize = i11;
        this.scrollBy = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(float r5, kotlin.coroutines.Continuation<? super l30.j0> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof t5.f.a
            if (r0 == 0) goto L13
            r0 = r6
            t5.f$a r0 = (t5.f.a) r0
            int r1 = r0.f71072c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f71072c = r1
            goto L18
        L13:
            t5.f$a r0 = new t5.f$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f71070a
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f71072c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            l30.v.b(r6)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            l30.v.b(r6)
            z30.p<java.lang.Float, kotlin.coroutines.Continuation<? super java.lang.Float>, java.lang.Object> r6 = r4.scrollBy
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.b.c(r5)
            r0.f71072c = r3
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.lang.Number r6 = (java.lang.Number) r6
            float r5 = r6.floatValue()
            float r6 = r4.scrollAmount
            float r6 = r6 + r5
            r4.scrollAmount = r6
            l30.j0 r5 = l30.j0.f45804a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: t5.f.e(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getScrollAmount() {
        return this.scrollAmount;
    }

    public final int c(int offset) {
        return k.n(offset - b40.a.e(this.scrollAmount), 0, this.viewportSize);
    }

    public final void d() {
        this.scrollAmount = 0.0f;
    }

    public final Object f(int i11, int i12, Continuation<? super j0> continuation) {
        if (i11 > i12) {
            throw new IllegalArgumentException(("Expected min=" + i11 + " ≤ max=" + i12).toString());
        }
        int i13 = i12 - i11;
        int i14 = this.viewportSize;
        if (i13 > i14) {
            throw new IllegalArgumentException(("Expected range (" + i13 + ") to be ≤ viewportSize=" + this.viewportSize).toString());
        }
        float f11 = i11;
        float f12 = this.scrollAmount;
        if (f11 >= f12 && i12 <= i14 + f12) {
            return j0.f45804a;
        }
        if (f11 >= f12) {
            i11 = i12 - i14;
        }
        Object objH = h(i11, continuation);
        return objH == q30.b.f() ? objH : j0.f45804a;
    }

    public final Object g(int i11, int i12, Continuation<? super j0> continuation) {
        if (i11 > i12) {
            throw new IllegalArgumentException(("Expected min=" + i11 + " ≤ max=" + i12).toString());
        }
        int i13 = i12 - i11;
        int i14 = this.viewportSize;
        if (i13 > i14) {
            throw new IllegalArgumentException(("Expected range (" + i13 + ") to be ≤ viewportSize=" + this.viewportSize).toString());
        }
        float f11 = i11;
        float f12 = this.scrollAmount;
        if (f11 >= f12 && i12 <= f12 + i14) {
            return j0.f45804a;
        }
        Object objH = h((i11 + (i13 / 2)) - (i14 / 2), continuation);
        return objH == q30.b.f() ? objH : j0.f45804a;
    }

    public final Object h(float f11, Continuation<? super j0> continuation) {
        Object objE = e(f11 - this.scrollAmount, continuation);
        return objE == q30.b.f() ? objE : j0.f45804a;
    }
}
