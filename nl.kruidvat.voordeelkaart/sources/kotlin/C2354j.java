package kotlin;

import com.adyen.threeds2.R;
import f70.o0;
import h70.x;
import i70.g;
import i70.h;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import l30.j0;
import l30.v;
import q30.b;
import z30.p;
import z30.q;

/* JADX INFO: renamed from: j70.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Combine.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u008a\u0001\u0010\r\u001a\u00020\n\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0014\u0010\u0005\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u00032\u0016\u0010\u0007\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0018\u00010\u00030\u000624\u0010\f\u001a0\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bH\u0081@¢\u0006\u0004\b\r\u0010\u000e*\u001c\b\u0002\u0010\u0010\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f2\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000f¨\u0006\u0011"}, d2 = {"R", "T", "Li70/h;", "", "Li70/g;", "flows", "Lkotlin/Function0;", "arrayFactory", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "Ll30/j0;", "", "transform", "a", "(Li70/h;[Li70/g;Lz30/a;Lz30/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/collections/l0;", "Update", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2354j {

    /* JADX INFO: renamed from: j70.j$a */
    /* JADX INFO: compiled from: Combine.kt */
    @f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {R.styleable.AppCompatTheme_colorBackgroundFloating, R.styleable.AppCompatTheme_listChoiceBackgroundIndicator, 76}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f41517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f41518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f41519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f41520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f41521e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private /* synthetic */ Object f41522f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ g<T>[] f41523g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ z30.a<T[]> f41524h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ q<h<? super R>, T[], Continuation<? super j0>, Object> f41525i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ h<R> f41526j;

        /* JADX INFO: renamed from: j70.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Combine.kt */
        @f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {28}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
        static final class C0583a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f41527a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ g<T>[] f41528b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f41529c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AtomicInteger f41530d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ h70.g<IndexedValue<Object>> f41531e;

            /* JADX INFO: renamed from: j70.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Combine.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0584a<T> implements h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h70.g<IndexedValue<Object>> f41532a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f41533b;

                /* JADX INFO: renamed from: j70.j$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Combine.kt */
                @f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", l = {29, 30}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                static final class C0585a extends d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f41534a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C0584a<T> f41535b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    int f41536c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0585a(C0584a<? super T> c0584a, Continuation<? super C0585a> continuation) {
                        super(continuation);
                        this.f41535b = c0584a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41534a = obj;
                        this.f41536c |= Integer.MIN_VALUE;
                        return this.f41535b.emit(null, this);
                    }
                }

                C0584a(h70.g<IndexedValue<Object>> gVar, int i11) {
                    this.f41532a = gVar;
                    this.f41533b = i11;
                }

                /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
                
                    if (f70.i3.a(r0) == r1) goto L21;
                 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(T r7, kotlin.coroutines.Continuation<? super l30.j0> r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof kotlin.C2354j.a.C0583a.C0584a.C0585a
                        if (r0 == 0) goto L13
                        r0 = r8
                        j70.j$a$a$a$a r0 = (kotlin.C2354j.a.C0583a.C0584a.C0585a) r0
                        int r1 = r0.f41536c
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f41536c = r1
                        goto L18
                    L13:
                        j70.j$a$a$a$a r0 = new j70.j$a$a$a$a
                        r0.<init>(r6, r8)
                    L18:
                        java.lang.Object r8 = r0.f41534a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f41536c
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L38
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        l30.v.b(r8)
                        goto L56
                    L2c:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L34:
                        l30.v.b(r8)
                        goto L4d
                    L38:
                        l30.v.b(r8)
                        h70.g<kotlin.collections.l0<java.lang.Object>> r8 = r6.f41532a
                        kotlin.collections.l0 r2 = new kotlin.collections.l0
                        int r5 = r6.f41533b
                        r2.<init>(r5, r7)
                        r0.f41536c = r4
                        java.lang.Object r7 = r8.j(r2, r0)
                        if (r7 != r1) goto L4d
                        goto L55
                    L4d:
                        r0.f41536c = r3
                        java.lang.Object r7 = f70.i3.a(r0)
                        if (r7 != r1) goto L56
                    L55:
                        return r1
                    L56:
                        l30.j0 r7 = l30.j0.f45804a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.C2354j.a.C0583a.C0584a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0583a(g<? extends T>[] gVarArr, int i11, AtomicInteger atomicInteger, h70.g<IndexedValue<Object>> gVar, Continuation<? super C0583a> continuation) {
                super(2, continuation);
                this.f41528b = gVarArr;
                this.f41529c = i11;
                this.f41530d = atomicInteger;
                this.f41531e = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C0583a(this.f41528b, this.f41529c, this.f41530d, this.f41531e, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C0583a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                AtomicInteger atomicInteger;
                Object objF = b.f();
                int i11 = this.f41527a;
                try {
                    if (i11 == 0) {
                        v.b(obj);
                        g[] gVarArr = this.f41528b;
                        int i12 = this.f41529c;
                        g gVar = gVarArr[i12];
                        C0584a c0584a = new C0584a(this.f41531e, i12);
                        this.f41527a = 1;
                        if (gVar.collect(c0584a, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        v.b(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        x.a.a(this.f41531e, null, 1, null);
                    }
                    return j0.f45804a;
                } finally {
                    if (this.f41530d.decrementAndGet() == 0) {
                        x.a.a(this.f41531e, null, 1, null);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(g<? extends T>[] gVarArr, z30.a<T[]> aVar, q<? super h<? super R>, ? super T[], ? super Continuation<? super j0>, ? extends Object> qVar, h<? super R> hVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f41523g = gVarArr;
            this.f41524h = aVar;
            this.f41525i = qVar;
            this.f41526j = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f41523g, this.f41524h, this.f41525i, this.f41526j, continuation);
            aVar.f41522f = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0106, code lost:
        
            if (r10.invoke(r11, r9, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0126, code lost:
        
            if (r11.invoke(r12, r10, r21) == r1) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0129, code lost:
        
            if (r6 != 0) goto L44;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00be  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00c1 A[LOOP:0: B:28:0x00c1->B:47:?, LOOP_START, PHI: r6 r10
          0x00c1: PHI (r6v4 int) = (r6v3 int), (r6v5 int) binds: [B:25:0x00bc, B:47:?] A[DONT_GENERATE, DONT_INLINE]
          0x00c1: PHI (r10v5 kotlin.collections.l0) = (r10v4 kotlin.collections.l0), (r10v12 kotlin.collections.l0) binds: [B:25:0x00bc, B:47:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00e8  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0106 -> B:44:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0126 -> B:44:0x0129). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 304
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C2354j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <R, T> Object a(h<? super R> hVar, g<? extends T>[] gVarArr, z30.a<T[]> aVar, q<? super h<? super R>, ? super T[], ? super Continuation<? super j0>, ? extends Object> qVar, Continuation<? super j0> continuation) {
        Object objA = C2357m.a(new a(gVarArr, aVar, qVar, hVar, null), continuation);
        return objA == b.f() ? objA : j0.f45804a;
    }
}
