package b6;

import b6.b1;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.C3886n5;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\rH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u0002*\u00020\u0004H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR+\u0010'\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00028V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010.\u001a\u00020(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b\u001b\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lb6/h;", "Lz3/t5;", "", "", "Lb6/l;", "fontList", "initialType", "Lb6/y0;", "typefaceRequest", "Lb6/i;", "asyncTypefaceCache", "Lkotlin/Function1;", "Lb6/b1$b;", "Ll30/j0;", "onCompletion", "Lb6/l0;", "platformFontLoader", "<init>", "(Ljava/util/List;Ljava/lang/Object;Lb6/y0;Lb6/i;Lz30/l;Lb6/l0;)V", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "(Lb6/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/util/List;", "b", "Lb6/y0;", "c", "Lb6/i;", "Lz30/l;", "e", "Lb6/l0;", "<set-?>", "f", "Lz3/i2;", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "value", "", "g", "Z", "()Z", "setCacheable$ui_text", "(Z)V", "cacheable", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h implements InterfaceC3928t5<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final List<l> fontList;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TypefaceRequest typefaceRequest;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i asyncTypefaceCache;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final z30.l<b1.b, l30.j0> onCompletion;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final l0 platformFontLoader;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3848i2 value;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean cacheable = true;

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", l = {281, 295}, m = "load", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9728c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9729d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f9730e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f9732g;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9730e = obj;
            this.f9732g |= Integer.MIN_VALUE;
            return h.this.d(this);
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1", f = "FontListFontFamilyTypefaceAdapter.kt", l = {282}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9733a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l f9735c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l lVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f9735c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return h.this.new b(this.f9735c, continuation);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Object> continuation) {
            return invoke2((Continuation<Object>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f9733a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            h hVar = h.this;
            l lVar = this.f9735c;
            this.f9733a = 1;
            Object objH = hVar.h(lVar, this);
            return objH == objF ? objF : objH;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<Object> continuation) {
            return ((b) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", l = {314}, m = "loadWithTimeoutOrNull$ui_text", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9737b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9739d;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f9737b = obj;
            this.f9739d |= Integer.MIN_VALUE;
            return h.this.h(null, this);
        }
    }

    /* JADX INFO: compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$2", f = "FontListFontFamilyTypefaceAdapter.kt", l = {315}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "", "<anonymous>", "(Lf70/o0;)Ljava/lang/Object;"}, k = 3, mv = {2, 0, 0})
    static final class d extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9740a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l f9742c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(l lVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9742c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return h.this.new d(this.f9742c, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(f70.o0 o0Var, Continuation<Object> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f9740a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                return obj;
            }
            l30.v.b(obj);
            l0 l0Var = h.this.platformFontLoader;
            l lVar = this.f9742c;
            this.f9740a = 1;
            Object objC = l0Var.c(lVar, this);
            return objC == objF ? objF : objC;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(f70.o0 o0Var, Continuation<? super Object> continuation) {
            return invoke2(o0Var, (Continuation<Object>) continuation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(List<? extends l> list, Object obj, TypefaceRequest typefaceRequest, i iVar, z30.l<? super b1.b, l30.j0> lVar, l0 l0Var) {
        this.fontList = list;
        this.typefaceRequest = typefaceRequest;
        this.asyncTypefaceCache = iVar;
        this.onCompletion = lVar;
        this.platformFontLoader = l0Var;
        this.value = C3886n5.e(obj, null, 2, null);
    }

    private void setValue(Object obj) {
        this.value.setValue(obj);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getCacheable() {
        return this.cacheable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00df, code lost:
    
        if (f70.i3.a(r15) == r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d A[Catch: all -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:14:0x0034, B:34:0x009d, B:37:0x00d1, B:21:0x0050, B:24:0x005a), top: B:50:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1 A[Catch: all -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0039, blocks: (B:14:0x0034, B:34:0x009d, B:37:0x00d1, B:21:0x0050, B:24:0x005a), top: B:50:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0079 -> B:43:0x00e9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00df -> B:40:0x00e2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation<? super l30.j0> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b6.h.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlin.InterfaceC3928t5
    public Object getValue() {
        return this.value.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(b6.l r7, kotlin.coroutines.Continuation<java.lang.Object> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof b6.h.c
            if (r0 == 0) goto L13
            r0 = r8
            b6.h$c r0 = (b6.h.c) r0
            int r1 = r0.f9739d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9739d = r1
            goto L18
        L13:
            b6.h$c r0 = new b6.h$c
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f9737b
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f9739d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r7 = r0.f9736a
            b6.l r7 = (b6.l) r7
            l30.v.b(r8)     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L30
            return r8
        L2e:
            r8 = move-exception
            goto L50
        L30:
            r7 = move-exception
            goto L7c
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            l30.v.b(r8)
            b6.h$d r8 = new b6.h$d     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L30
            r8.<init>(r7, r4)     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L30
            r0.f9736a = r7     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L30
            r0.f9739d = r3     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L30
            r2 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r7 = f70.c3.e(r2, r8, r0)     // Catch: java.lang.Exception -> L2e java.util.concurrent.CancellationException -> L30
            if (r7 != r1) goto L4f
            return r1
        L4f:
            return r7
        L50:
            p30.h r1 = r0.getContext()
            f70.l0$b r2 = f70.l0.INSTANCE
            p30.h$b r1 = r1.get(r2)
            f70.l0 r1 = (f70.l0) r1
            if (r1 == 0) goto L86
            p30.h r0 = r0.getContext()
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Unable to load font "
            r3.append(r5)
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            r2.<init>(r7, r8)
            r1.handleException(r0, r2)
            goto L86
        L7c:
            p30.h r8 = r0.getContext()
            boolean r8 = f70.d2.n(r8)
            if (r8 == 0) goto L87
        L86:
            return r4
        L87:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: b6.h.h(b6.l, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
