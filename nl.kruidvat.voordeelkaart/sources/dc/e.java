package dc;

import com.adyen.threeds2.R;
import dc.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import lc.ImageRequest;
import lc.k;
import mc.Size;
import wb.j;

/* JADX INFO: compiled from: RealInterceptorChain.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001b\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u0006/"}, d2 = {"Ldc/e;", "Ldc/d$a;", "Llc/f;", "initialRequest", "", "Ldc/d;", "interceptors", "", "index", "request", "Lmc/g;", "size", "Lwb/j;", "eventListener", "", "isPlaceholderCached", "<init>", "(Llc/f;Ljava/util/List;ILlc/f;Lmc/g;Lwb/j;Z)V", "interceptor", "Ll30/j0;", "c", "(Llc/f;Ldc/d;)V", "d", "(ILlc/f;Lmc/g;)Ldc/e;", "Llc/i;", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Llc/f;", "getInitialRequest", "()Llc/f;", "b", "Ljava/util/List;", "getInterceptors", "()Ljava/util/List;", "I", "getIndex", "()I", "e", "Lmc/g;", "()Lmc/g;", "f", "Lwb/j;", "()Lwb/j;", "g", "Z", "()Z", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ImageRequest initialRequest;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final List<d> interceptors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int index;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ImageRequest request;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Size size;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final j eventListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final boolean isPlaceholderCached;

    /* JADX INFO: compiled from: RealInterceptorChain.kt */
    @f(c = "coil3.intercept.RealInterceptorChain", f = "RealInterceptorChain.kt", l = {31}, m = "proceed")
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f23891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f23892c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f23894e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23892c = obj;
            this.f23894e |= Integer.MIN_VALUE;
            return e.this.h(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(ImageRequest imageRequest, List<? extends d> list, int i11, ImageRequest imageRequest2, Size size, j jVar, boolean z11) {
        this.initialRequest = imageRequest;
        this.interceptors = list;
        this.index = i11;
        this.request = imageRequest2;
        this.size = size;
        this.eventListener = jVar;
        this.isPlaceholderCached = z11;
    }

    private final void c(ImageRequest request, d interceptor) {
        if (request.getContext() != this.initialRequest.getContext()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's context.").toString());
        }
        if (request.getData() == k.f47403a) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot set the request's data to null.").toString());
        }
        if (request.getTarget() != this.initialRequest.getTarget()) {
            throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's target.").toString());
        }
        if (request.getSizeResolver() == this.initialRequest.getSizeResolver()) {
            return;
        }
        throw new IllegalStateException(("Interceptor '" + interceptor + "' cannot modify the request's size resolver. Use `Interceptor.Chain.withSize` instead.").toString());
    }

    private final e d(int index, ImageRequest request, Size size) {
        return new e(this.initialRequest, this.interceptors, index, request, size, this.eventListener, this.isPlaceholderCached);
    }

    static /* synthetic */ e e(e eVar, int i11, ImageRequest imageRequest, Size size, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = eVar.index;
        }
        if ((i12 & 2) != 0) {
            imageRequest = eVar.getRequest();
        }
        if ((i12 & 4) != 0) {
            size = eVar.getSize();
        }
        return eVar.d(i11, imageRequest, size);
    }

    @Override // dc.d.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public Size getSize() {
        return this.size;
    }

    @Override // dc.d.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public ImageRequest getRequest() {
        return this.request;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final j getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsPlaceholderCached() {
        return this.isPlaceholderCached;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object h(kotlin.coroutines.Continuation<? super lc.i> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof dc.e.a
            if (r0 == 0) goto L13
            r0 = r12
            dc.e$a r0 = (dc.e.a) r0
            int r1 = r0.f23894e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f23894e = r1
            goto L18
        L13:
            dc.e$a r0 = new dc.e$a
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f23892c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f23894e
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r1 = r0.f23891b
            dc.e r1 = (dc.e) r1
            java.lang.Object r0 = r0.f23890a
            dc.d r0 = (dc.d) r0
            l30.v.b(r12)
            r4 = r11
            goto L68
        L32:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L3a:
            l30.v.b(r12)
            java.util.List<dc.d> r12 = r11.interceptors
            int r2 = r11.index
            java.lang.Object r12 = r12.get(r2)
            dc.d r12 = (dc.d) r12
            int r2 = r11.index
            int r5 = r2 + 1
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            r4 = r11
            dc.e r2 = e(r4, r5, r6, r7, r8, r9)
            r0.f23890a = r12
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.l.a(r2)
            r0.f23891b = r5
            r0.f23894e = r3
            java.lang.Object r0 = r12.a(r2, r0)
            if (r0 != r1) goto L65
            return r1
        L65:
            r10 = r0
            r0 = r12
            r12 = r10
        L68:
            lc.i r12 = (lc.i) r12
            lc.f r1 = r12.getRequest()
            r11.c(r1, r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.e.h(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
