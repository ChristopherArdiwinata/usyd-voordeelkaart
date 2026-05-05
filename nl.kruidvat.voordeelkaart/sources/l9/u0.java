package l9;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: PagingDataTransforms.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aW\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"", "T", "R", "Ll9/n0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "transform", "a", "(Ll9/n0;Lz30/p;)Ll9/n0;", "paging-common"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/paging/PagingDataTransforms")
public final /* synthetic */ class u0 {

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements i70.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i70.g f46979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.p f46980b;

        /* JADX INFO: renamed from: l9.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0688a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.h f46981a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z30.p f46982b;

            /* JADX INFO: renamed from: l9.u0$a$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.paging.PagingDataTransforms__PagingDataTransformsKt$map$$inlined$transform$1$2", f = "PagingDataTransforms.kt", l = {R.styleable.AppCompatTheme_colorButtonNormal, 50}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0689a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f46983a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f46984b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f46985c;

                public C0689a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f46983a = obj;
                    this.f46984b |= Integer.MIN_VALUE;
                    return C0688a.this.emit(null, this);
                }
            }

            public C0688a(i70.h hVar, z30.p pVar) {
                this.f46981a = hVar;
                this.f46982b = pVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // i70.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                /*
                    r6 = this;
                    boolean r0 = r8 instanceof l9.u0.a.C0688a.C0689a
                    if (r0 == 0) goto L13
                    r0 = r8
                    l9.u0$a$a$a r0 = (l9.u0.a.C0688a.C0689a) r0
                    int r1 = r0.f46984b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f46984b = r1
                    goto L18
                L13:
                    l9.u0$a$a$a r0 = new l9.u0$a$a$a
                    r0.<init>(r8)
                L18:
                    java.lang.Object r8 = r0.f46983a
                    java.lang.Object r1 = q30.b.f()
                    int r2 = r0.f46984b
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3c
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    l30.v.b(r8)
                    goto L5f
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.f46985c
                    i70.h r7 = (i70.h) r7
                    l30.v.b(r8)
                    goto L53
                L3c:
                    l30.v.b(r8)
                    i70.h r8 = r6.f46981a
                    l9.f0 r7 = (l9.f0) r7
                    z30.p r2 = r6.f46982b
                    r0.f46985c = r8
                    r0.f46984b = r4
                    java.lang.Object r7 = r7.a(r2, r0)
                    if (r7 != r1) goto L50
                    goto L5e
                L50:
                    r5 = r8
                    r8 = r7
                    r7 = r5
                L53:
                    r2 = 0
                    r0.f46985c = r2
                    r0.f46984b = r3
                    java.lang.Object r7 = r7.emit(r8, r0)
                    if (r7 != r1) goto L5f
                L5e:
                    return r1
                L5f:
                    l30.j0 r7 = l30.j0.f45804a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: l9.u0.a.C0688a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(i70.g gVar, z30.p pVar) {
            this.f46979a = gVar;
            this.f46980b = pVar;
        }

        @Override // i70.g
        public Object collect(i70.h hVar, Continuation continuation) {
            Object objCollect = this.f46979a.collect(new C0688a(hVar, this.f46980b), continuation);
            return objCollect == q30.b.f() ? objCollect : l30.j0.f45804a;
        }
    }

    public static final /* synthetic */ n0 a(n0 n0Var, z30.p transform) {
        kotlin.jvm.internal.s.i(n0Var, "<this>");
        kotlin.jvm.internal.s.i(transform, "transform");
        return new n0(new a(n0Var.d(), transform), n0Var.getUiReceiver(), n0Var.getHintReceiver(), null, 8, null);
    }
}
