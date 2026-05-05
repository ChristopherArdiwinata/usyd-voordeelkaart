package i70;

import com.adyen.threeds2.R;
import kotlin.C2354j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Zip.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001ai\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032(\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001ak\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032(\u0010\b\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005¢\u0006\u0004\b\f\u0010\n\u001a\u009f\u0001\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00040\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\r\"\u0004\b\u0003\u0010\u000e\"\u0004\b\u0004\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00030\u000324\u0010\b\u001a0\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00040\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0011¢\u0006\u0004\b\u0012\u0010\u0013\u001a¹\u0001\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00050\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\r\"\u0004\b\u0003\u0010\u000e\"\u0004\b\u0004\u0010\u0014\"\u0004\b\u0005\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00030\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00040\u00032:\u0010\b\u001a6\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0016¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001b0\u001a\"\u0004\b\u0000\u0010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"T1", "T2", "R", "Li70/g;", "flow", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "transform", "e", "(Li70/g;Li70/g;Lz30/q;)Li70/g;", "flow2", "d", "T3", "T4", "flow3", "flow4", "Lkotlin/Function5;", "c", "(Li70/g;Li70/g;Li70/g;Li70/g;Lz30/s;)Li70/g;", "T5", "flow5", "Lkotlin/Function6;", "b", "(Li70/g;Li70/g;Li70/g;Li70/g;Li70/g;Lz30/t;)Li70/g;", "T", "Lkotlin/Function0;", "", "f", "()Lz30/a;", "kotlinx-coroutines-core"}, k = 5, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "kotlinx/coroutines/flow/FlowKt")
final /* synthetic */ class z {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<R> implements g<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g[] f37142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.s f37143b;

        /* JADX INFO: renamed from: i70.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Zip.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$2$2", f = "Zip.kt", l = {259, 258}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Li70/h;", "", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
        public static final class C0526a extends kotlin.coroutines.jvm.internal.m implements z30.q<h<? super R>, Object[], Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37144a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f37145b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f37146c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z30.s f37147d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0526a(Continuation continuation, z30.s sVar) {
                super(3, continuation);
                this.f37147d = sVar;
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h<? super R> hVar, Object[] objArr, Continuation<? super l30.j0> continuation) {
                C0526a c0526a = new C0526a(continuation, this.f37147d);
                c0526a.f37145b = hVar;
                c0526a.f37146c = objArr;
                return c0526a.invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
            
                if (r1.emit(r11, r10) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r10.f37144a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L24
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    l30.v.b(r11)
                    r9 = r10
                    goto L5c
                L13:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r0)
                    throw r11
                L1b:
                    java.lang.Object r1 = r10.f37145b
                    i70.h r1 = (i70.h) r1
                    l30.v.b(r11)
                    r9 = r10
                    goto L50
                L24:
                    l30.v.b(r11)
                    java.lang.Object r11 = r10.f37145b
                    r1 = r11
                    i70.h r1 = (i70.h) r1
                    java.lang.Object r11 = r10.f37146c
                    java.lang.Object[] r11 = (java.lang.Object[]) r11
                    z30.s r4 = r10.f37147d
                    r5 = 0
                    r5 = r11[r5]
                    r6 = r11[r3]
                    r7 = r11[r2]
                    r8 = 3
                    r8 = r11[r8]
                    r10.f37145b = r1
                    r10.f37144a = r3
                    r11 = 6
                    kotlin.jvm.internal.q.c(r11)
                    r9 = r10
                    java.lang.Object r11 = r4.y(r5, r6, r7, r8, r9)
                    r3 = 7
                    kotlin.jvm.internal.q.c(r3)
                    if (r11 != r0) goto L50
                    goto L5b
                L50:
                    r3 = 0
                    r9.f37145b = r3
                    r9.f37144a = r2
                    java.lang.Object r11 = r1.emit(r11, r10)
                    if (r11 != r0) goto L5c
                L5b:
                    return r0
                L5c:
                    l30.j0 r11 = l30.j0.f45804a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: i70.z.a.C0526a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public a(g[] gVarArr, z30.s sVar) {
            this.f37142a = gVarArr;
            this.f37143b = sVar;
        }

        @Override // i70.g
        public Object collect(h hVar, Continuation continuation) {
            Object objA = C2354j.a(hVar, this.f37142a, z.f(), new C0526a(null, this.f37143b), continuation);
            return objA == q30.b.f() ? objA : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<R> implements g<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g[] f37148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.t f37149b;

        /* JADX INFO: compiled from: Zip.kt */
        @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", f = "Zip.kt", l = {259, 258}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0006\b\u0001\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "T", "Li70/h;", "", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
        public static final class a extends kotlin.coroutines.jvm.internal.m implements z30.q<h<? super R>, Object[], Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f37150a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f37151b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f37152c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z30.t f37153d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, z30.t tVar) {
                super(3, continuation);
                this.f37153d = tVar;
            }

            @Override // z30.q
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h<? super R> hVar, Object[] objArr, Continuation<? super l30.j0> continuation) {
                a aVar = new a(continuation, this.f37153d);
                aVar.f37151b = hVar;
                aVar.f37152c = objArr;
                return aVar.invokeSuspend(l30.j0.f45804a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
            
                if (r1.emit(r12, r11) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r12) {
                /*
                    r11 = this;
                    java.lang.Object r0 = q30.b.f()
                    int r1 = r11.f37150a
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L24
                    if (r1 == r3) goto L1b
                    if (r1 != r2) goto L13
                    l30.v.b(r12)
                    r10 = r11
                    goto L5f
                L13:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r0)
                    throw r12
                L1b:
                    java.lang.Object r1 = r11.f37151b
                    i70.h r1 = (i70.h) r1
                    l30.v.b(r12)
                    r10 = r11
                    goto L53
                L24:
                    l30.v.b(r12)
                    java.lang.Object r12 = r11.f37151b
                    r1 = r12
                    i70.h r1 = (i70.h) r1
                    java.lang.Object r12 = r11.f37152c
                    java.lang.Object[] r12 = (java.lang.Object[]) r12
                    z30.t r4 = r11.f37153d
                    r5 = 0
                    r5 = r12[r5]
                    r6 = r12[r3]
                    r7 = r12[r2]
                    r8 = 3
                    r8 = r12[r8]
                    r9 = 4
                    r9 = r12[r9]
                    r11.f37151b = r1
                    r11.f37150a = r3
                    r12 = 6
                    kotlin.jvm.internal.q.c(r12)
                    r10 = r11
                    java.lang.Object r12 = r4.j(r5, r6, r7, r8, r9, r10)
                    r3 = 7
                    kotlin.jvm.internal.q.c(r3)
                    if (r12 != r0) goto L53
                    goto L5e
                L53:
                    r3 = 0
                    r10.f37151b = r3
                    r10.f37150a = r2
                    java.lang.Object r12 = r1.emit(r12, r11)
                    if (r12 != r0) goto L5f
                L5e:
                    return r0
                L5f:
                    l30.j0 r12 = l30.j0.f45804a
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: i70.z.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public b(g[] gVarArr, z30.t tVar) {
            this.f37148a = gVarArr;
            this.f37149b = tVar;
        }

        @Override // i70.g
        public Object collect(h hVar, Continuation continuation) {
            Object objA = C2354j.a(hVar, this.f37148a, z.f(), new a(null, this.f37149b), continuation);
            return objA == q30.b.f() ? objA : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i70/z$c", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c<R> implements g<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f37154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f37155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z30.q f37156c;

        public c(g gVar, g gVar2, z30.q qVar) {
            this.f37154a = gVar;
            this.f37155b = gVar2;
            this.f37156c = qVar;
        }

        @Override // i70.g
        public Object collect(h<? super R> hVar, Continuation<? super l30.j0> continuation) {
            Object objA = C2354j.a(hVar, new g[]{this.f37154a, this.f37155b}, z.f(), new d(this.f37156c, null), continuation);
            return objA == q30.b.f() ? objA : l30.j0.f45804a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Zip.kt */
    @kotlin.coroutines.jvm.internal.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", l = {29, 29}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"R", "Li70/h;", "", "", "it", "Ll30/j0;", "<anonymous>", "(Li70/h;Lkotlin/Array;)V"}, k = 3, mv = {2, 1, 0})
    static final class d<R> extends kotlin.coroutines.jvm.internal.m implements z30.q<h<? super R>, Object[], Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f37157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f37158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f37159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z30.q<T1, T2, Continuation<? super R>, Object> f37160d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(z30.q<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> qVar, Continuation<? super d> continuation) {
            super(3, continuation);
            this.f37160d = qVar;
        }

        @Override // z30.q
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h<? super R> hVar, Object[] objArr, Continuation<? super l30.j0> continuation) {
            d dVar = new d(this.f37160d, continuation);
            dVar.f37158b = hVar;
            dVar.f37159c = objArr;
            return dVar.invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to i70.z$d<R> for r6v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r6.f37157a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                l30.v.b(r7)
                goto L4c
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.f37158b
                i70.h r1 = (i70.h) r1
                l30.v.b(r7)
                goto L40
            L22:
                l30.v.b(r7)
                java.lang.Object r7 = r6.f37158b
                r1 = r7
                i70.h r1 = (i70.h) r1
                java.lang.Object r7 = r6.f37159c
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                z30.q<T1, T2, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r4 = r6.f37160d
                r5 = 0
                r5 = r7[r5]
                r7 = r7[r3]
                r6.f37158b = r1
                r6.f37157a = r3
                java.lang.Object r7 = r4.invoke(r5, r7, r6)
                if (r7 != r0) goto L40
                goto L4b
            L40:
                r3 = 0
                r6.f37158b = r3
                r6.f37157a = r2
                java.lang.Object r7 = r1.emit(r7, r6)
                if (r7 != r0) goto L4c
            L4b:
                return r0
            L4c:
                l30.j0 r7 = l30.j0.f45804a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: i70.z.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Zip.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e implements z30.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f37161a = new e();

        e() {
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public static final <T1, T2, T3, T4, T5, R> g<R> b(g<? extends T1> gVar, g<? extends T2> gVar2, g<? extends T3> gVar3, g<? extends T4> gVar4, g<? extends T5> gVar5, z30.t<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> tVar) {
        return new b(new g[]{gVar, gVar2, gVar3, gVar4, gVar5}, tVar);
    }

    public static final <T1, T2, T3, T4, R> g<R> c(g<? extends T1> gVar, g<? extends T2> gVar2, g<? extends T3> gVar3, g<? extends T4> gVar4, z30.s<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> sVar) {
        return new a(new g[]{gVar, gVar2, gVar3, gVar4}, sVar);
    }

    public static final <T1, T2, R> g<R> d(g<? extends T1> gVar, g<? extends T2> gVar2, z30.q<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> qVar) {
        return i.G(gVar, gVar2, qVar);
    }

    public static final <T1, T2, R> g<R> e(g<? extends T1> gVar, g<? extends T2> gVar2, z30.q<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> qVar) {
        return new c(gVar, gVar2, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> z30.a<T[]> f() {
        return e.f37161a;
    }
}
