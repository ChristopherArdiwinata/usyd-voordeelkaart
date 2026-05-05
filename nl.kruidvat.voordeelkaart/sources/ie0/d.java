package ie0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import f70.e1;
import f70.w2;
import i70.r0;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: CartInterceptor.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JX\u0010\f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t\"\u0004\b\u0000\u0010\u00062.\u0010\u000b\u001a*\b\u0001\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR>\u0010\u0014\u001a,\u0012(\u0012&\u0012\"\u0012 \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00070\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R>\u0010\u0018\u001a,\u0012(\u0012&\u0012\"\u0012 \b\u0001\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00070\u00110\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001f¨\u0006!"}, d2 = {"Lie0/d;", "", "Lna0/f;", "cartRepository", "<init>", "(Lna0/f;)V", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lgk0/y;", "operation", "e", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lna0/f;", "Li70/b0;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "b", "Li70/b0;", "_pendingOperations", "Li70/p0;", "c", "Li70/p0;", "pendingOperations", "Lf70/o0;", "d", "Lf70/o0;", "coroutineScope", "Li70/a0;", "Ll30/j0;", "Li70/a0;", "actionFlow", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final na0.f cartRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<CopyOnWriteArrayList<z30.l<Continuation<? super ResponseApi<?, ?>>, Object>>> _pendingOperations;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final i70.p0<CopyOnWriteArrayList<z30.l<Continuation<? super ResponseApi<?, ?>>, Object>>> pendingOperations;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final f70.o0 coroutineScope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.a0<l30.j0> actionFlow;

    /* JADX INFO: compiled from: CartInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CartInterceptor$1", f = "CartInterceptor.kt", l = {34}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38025a;

        /* JADX INFO: renamed from: ie0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CartInterceptor.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class C0535a<T> implements i70.h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f38027a;

            /* JADX INFO: renamed from: ie0.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CartInterceptor.kt */
            @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CartInterceptor$1$1", f = "CartInterceptor.kt", l = {35, 38}, m = "emit", v = 1)
            @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            static final class C0536a extends kotlin.coroutines.jvm.internal.d {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                Object f38028a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f38029b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f38030c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f38031d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f38032e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                Object f38033f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                int f38034g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                int f38035h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                int f38036i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f38037j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                /* synthetic */ Object f38038k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ C0535a<T> f38039l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                int f38040m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0536a(C0535a<? super T> c0535a, Continuation<? super C0536a> continuation) {
                    super(continuation);
                    this.f38039l = c0535a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    this.f38038k = obj;
                    this.f38040m |= Integer.MIN_VALUE;
                    return this.f38039l.emit(null, this);
                }
            }

            C0535a(d dVar) {
                this.f38027a = dVar;
            }

            /* JADX WARN: Can't wrap try/catch for region: R(7:30|(1:32)|33|64|34|(9:37|38|(0)(0)|54|(1:55)|57|61|28|(2:62|63)(0))|36) */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
            
                if (r0.emit(r4, r2) == r3) goto L36;
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x0150, code lost:
            
                r0 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:59:0x0151, code lost:
            
                r4 = r8;
             */
            /* JADX WARN: Code restructure failed: missing block: B:60:0x0152, code lost:
            
                lk0.a.INSTANCE.c(r0);
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00d2 A[Catch: all -> 0x004a, TryCatch #1 {all -> 0x004a, blocks: (B:13:0x0045, B:38:0x00c9, B:40:0x00d2, B:42:0x00da, B:43:0x00de, B:54:0x0135, B:55:0x0139, B:44:0x00f5, B:46:0x00fd, B:48:0x0107, B:50:0x010d, B:52:0x0113, B:53:0x0117), top: B:66:0x0045 }] */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00f5 A[Catch: all -> 0x004a, TryCatch #1 {all -> 0x004a, blocks: (B:13:0x0045, B:38:0x00c9, B:40:0x00d2, B:42:0x00da, B:43:0x00de, B:54:0x0135, B:55:0x0139, B:44:0x00f5, B:46:0x00fd, B:48:0x0107, B:50:0x010d, B:52:0x0113, B:53:0x0117), top: B:66:0x0045 }] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x015b  */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00c7 -> B:38:0x00c9). Please report as a decompilation issue!!! */
            @Override // i70.h
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.util.concurrent.CopyOnWriteArrayList<z30.l<kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<?, ?>>, java.lang.Object>> r17, kotlin.coroutines.Continuation<? super l30.j0> r18) {
                /*
                    Method dump skipped, instruction units count: 350
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: ie0.d.a.C0535a.emit(java.util.concurrent.CopyOnWriteArrayList, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f38025a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.p0 p0Var = d.this.pendingOperations;
                C0535a c0535a = new C0535a(d.this);
                this.f38025a = 1;
                if (p0Var.collect(c0535a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: CartInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CartInterceptor$2", f = "CartInterceptor.kt", l = {R.styleable.AppCompatTheme_editTextColor}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38041a;

        /* JADX INFO: compiled from: CartInterceptor.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CartInterceptor$2$1", f = "CartInterceptor.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ll30/j0;", "it", "<anonymous>", "(V)V"}, k = 3, mv = {2, 2, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<l30.j0, Continuation<? super l30.j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f38043a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d f38044b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f38044b = dVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(l30.j0 j0Var, Continuation<? super l30.j0> continuation) {
                return ((a) create(j0Var, continuation)).invokeSuspend(l30.j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f38044b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f38043a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                na0.f.X(this.f38044b.cartRepository, false, 1, null);
                return l30.j0.f45804a;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f38041a;
            if (i11 == 0) {
                l30.v.b(obj);
                i70.g gVarP = i70.i.p(d.this.actionFlow, 1000L);
                a aVar = new a(d.this, null);
                this.f38041a = 1;
                if (i70.i.j(gVarP, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CartInterceptor.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.usecase.CartInterceptor$enqueueOperations$2$1", f = "CartInterceptor.kt", l = {R.styleable.AppCompatTheme_listPreferredItemPaddingLeft}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001H\n"}, d2 = {"<anonymous>", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;"}, k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.l<Continuation<? super ResponseApi<?, ?>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.l<Continuation<? super ResponseApi<T, gk0.y<T>>>, Object> f38046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f70.x<ResponseApi<T, gk0.y<T>>> f38047c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(z30.l<? super Continuation<? super ResponseApi<T, gk0.y<T>>>, ? extends Object> lVar, f70.x<ResponseApi<T, gk0.y<T>>> xVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f38046b = lVar;
            this.f38047c = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Continuation<?> continuation) {
            return new c(this.f38046b, this.f38047c, continuation);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to ie0.d$c for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r3.f38045a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                l30.v.b(r4)
                goto L25
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                l30.v.b(r4)
                z30.l<kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<T, gk0.y<T>>>, java.lang.Object> r4 = r3.f38046b
                r3.f38045a = r2
                java.lang.Object r4 = r4.invoke(r3)
                if (r4 != r0) goto L25
                return r0
            L25:
                com.ovolab.asw.consumer2.network.network.ResponseApi r4 = (com.ovolab.asw.consumer2.network.network.ResponseApi) r4
                f70.x<com.ovolab.asw.consumer2.network.network.ResponseApi<T, gk0.y<T>>> r0 = r3.f38047c
                r0.v0(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: ie0.d.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // z30.l
        public final Object invoke(Continuation<? super ResponseApi<?, ?>> continuation) {
            return ((c) create(continuation)).invokeSuspend(l30.j0.f45804a);
        }
    }

    public d(na0.f cartRepository) {
        kotlin.jvm.internal.s.i(cartRepository, "cartRepository");
        this.cartRepository = cartRepository;
        i70.b0<CopyOnWriteArrayList<z30.l<Continuation<? super ResponseApi<?, ?>>, Object>>> b0VarA = r0.a(new CopyOnWriteArrayList());
        this._pendingOperations = b0VarA;
        this.pendingOperations = i70.i.b(b0VarA);
        f70.o0 o0VarA = f70.p0.a(e1.b().plus(w2.b(null, 1, null)));
        this.coroutineScope = o0VarA;
        this.actionFlow = i70.h0.b(0, 0, null, 7, null);
        f70.k.d(o0VarA, null, null, new a(null), 3, null);
        f70.k.d(o0VarA, null, null, new b(null), 3, null);
    }

    public final <T> Object e(z30.l<? super Continuation<? super ResponseApi<T, gk0.y<T>>>, ? extends Object> lVar, Continuation<? super ResponseApi<T, gk0.y<T>>> continuation) {
        CopyOnWriteArrayList<z30.l<Continuation<? super ResponseApi<?, ?>>, Object>> value;
        CopyOnWriteArrayList<z30.l<Continuation<? super ResponseApi<?, ?>>, Object>> copyOnWriteArrayList;
        f70.x xVarB = f70.z.b(null, 1, null);
        i70.b0<CopyOnWriteArrayList<z30.l<Continuation<? super ResponseApi<?, ?>>, Object>>> b0Var = this._pendingOperations;
        do {
            value = b0Var.getValue();
            copyOnWriteArrayList = new CopyOnWriteArrayList<>(value);
            copyOnWriteArrayList.add(new c(lVar, xVarB, null));
        } while (!b0Var.d(value, copyOnWriteArrayList));
        return xVarB.a0(continuation);
    }
}
