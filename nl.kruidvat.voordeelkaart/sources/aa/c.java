package aa;

import com.adyen.threeds2.R;
import f70.o0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import u9.c0;
import u9.d0;
import u9.t;
import u9.z;

/* JADX INFO: compiled from: DBUtil.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001aB\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0087@¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000e\u001a\u00020\r*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"R", "Lu9/t;", "db", "", "isReadOnly", "inTransaction", "Lkotlin/Function1;", "Lfa/b;", "block", "c", "(Lu9/t;ZZLz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Lu9/t;ZZLz30/l;)Ljava/lang/Object;", "Lp30/h;", "a", "(Lu9/t;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "databaseFile", "", "d", "(Ljava/io/File;)I", "room-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/room/util/DBUtil")
final /* synthetic */ class c {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", f = "DBUtil.android.kt", l = {243}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    static final class a<R> extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f1225b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1226c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f1227d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l<fa.b, R> f1228e;

        /* JADX INFO: renamed from: aa.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DBUtil.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {R.styleable.AppCompatTheme_colorError, R.styleable.AppCompatTheme_colorPrimary, R.styleable.AppCompatTheme_colorSwitchThumbNormal, R.styleable.AppCompatTheme_controlBackground}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Lu9/d0;", "transactor", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        public static final class C0009a extends kotlin.coroutines.jvm.internal.m implements z30.p<d0, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f1229a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f1230b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f1231c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f1232d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f1233e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ t f1234f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ z30.l f1235g;

            /* JADX INFO: renamed from: aa.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DBUtil.kt */
            @kotlin.coroutines.jvm.internal.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Lu9/c0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
            public static final class C0010a extends kotlin.coroutines.jvm.internal.m implements z30.p<c0<R>, Continuation<? super R>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f1236a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private /* synthetic */ Object f1237b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ z30.l f1238c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0010a(Continuation continuation, z30.l lVar) {
                    super(2, continuation);
                    this.f1238c = lVar;
                }

                @Override // z30.p
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object invoke(c0<R> c0Var, Continuation<? super R> continuation) {
                    return ((C0010a) create(c0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    C0010a c0010a = new C0010a(continuation, this.f1238c);
                    c0010a.f1237b = obj;
                    return c0010a;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    q30.b.f();
                    if (this.f1236a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                    c0 c0Var = (c0) this.f1237b;
                    s.g(c0Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.f1238c.invoke(((w9.m) c0Var).d());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0009a(boolean z11, boolean z12, t tVar, Continuation continuation, z30.l lVar) {
                super(2, continuation);
                this.f1232d = z11;
                this.f1233e = z12;
                this.f1234f = tVar;
                this.f1235g = lVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(d0 d0Var, Continuation<? super R> continuation) {
                return ((C0009a) create(d0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0009a c0009a = new C0009a(this.f1232d, this.f1233e, this.f1234f, continuation, this.f1235g);
                c0009a.f1231c = obj;
                return c0009a;
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x00a2 A[PHI: r1 r8
              0x00a2: PHI (r1v11 u9.d0) = (r1v8 u9.d0), (r1v18 u9.d0) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
              0x00a2: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00bb  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00c5 A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    Method dump skipped, instruction units count: 216
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: aa.c.a.C0009a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(t tVar, boolean z11, boolean z12, z30.l<? super fa.b, ? extends R> lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f1225b = tVar;
            this.f1226c = z11;
            this.f1227d = z12;
            this.f1228e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new a(this.f1225b, this.f1226c, this.f1227d, this.f1228e, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super R> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1224a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            t tVar = this.f1225b;
            boolean z11 = this.f1226c;
            C0009a c0009a = new C0009a(this.f1227d, z11, tVar, null, this.f1228e);
            this.f1224a = 1;
            Object objQ = tVar.Q(z11, c0009a, this);
            return objQ == objF ? objF : objQ;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", l = {109}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lf70/o0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class b<R> extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f1240b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f1241c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f1242d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z30.l f1243e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, t tVar, boolean z11, boolean z12, z30.l lVar) {
            super(2, continuation);
            this.f1240b = tVar;
            this.f1241c = z11;
            this.f1242d = z12;
            this.f1243e = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(continuation, this.f1240b, this.f1241c, this.f1242d, this.f1243e);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super R> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1239a;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                return obj;
            }
            v.b(obj);
            t tVar = this.f1240b;
            boolean z11 = this.f1241c;
            d dVar = new d(this.f1242d, z11, tVar, null, this.f1243e);
            this.f1239a = 1;
            Object objQ = tVar.Q(z11, dVar, this);
            return objQ == objF ? objF : objQ;
        }
    }

    /* JADX INFO: renamed from: aa.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DBUtil.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", l = {245, 247, 247}, m = "performSuspending")
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class C0011c<R> extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f1246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1247d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f1248e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1249f;

        C0011c(Continuation<? super C0011c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1248e = obj;
            this.f1249f |= Integer.MIN_VALUE;
            return aa.a.d(null, false, false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: DBUtil.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {R.styleable.AppCompatTheme_colorError, R.styleable.AppCompatTheme_colorPrimary, R.styleable.AppCompatTheme_colorSwitchThumbNormal, R.styleable.AppCompatTheme_controlBackground}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Lu9/d0;", "transactor", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public static final class d<R> extends kotlin.coroutines.jvm.internal.m implements z30.p<d0, Continuation<? super R>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f1252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f1253d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f1254e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ t f1255f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ z30.l f1256g;

        /* JADX INFO: compiled from: DBUtil.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Lu9/c0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        public static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<c0<R>, Continuation<? super R>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1257a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f1258b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z30.l f1259c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, z30.l lVar) {
                super(2, continuation);
                this.f1259c = lVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(c0<R> c0Var, Continuation<? super R> continuation) {
                return ((a) create(c0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation, this.f1259c);
                aVar.f1258b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                q30.b.f();
                if (this.f1257a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                c0 c0Var = (c0) this.f1258b;
                s.g(c0Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.f1259c.invoke(((w9.m) c0Var).d());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z11, boolean z12, t tVar, Continuation continuation, z30.l lVar) {
            super(2, continuation);
            this.f1253d = z11;
            this.f1254e = z12;
            this.f1255f = tVar;
            this.f1256g = lVar;
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d0 d0Var, Continuation<? super R> continuation) {
            return ((d) create(d0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f1253d, this.f1254e, this.f1255f, continuation, this.f1256g);
            dVar.f1252c = obj;
            return dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x00a2 A[PHI: r1 r8
          0x00a2: PHI (r1v11 u9.d0) = (r1v8 u9.d0), (r1v18 u9.d0) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x00a2: PHI (r8v15 java.lang.Object) = (r8v14 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00c5 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: aa.c.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Object a(t tVar, boolean z11, Continuation<? super p30.h> continuation) {
        p30.e transactionDispatcher;
        p30.h hVarPlus;
        if (!tVar.E()) {
            return tVar.t().getCoroutineContext();
        }
        z zVar = (z) continuation.getContext().get(z.INSTANCE);
        return (zVar == null || (transactionDispatcher = zVar.getTransactionDispatcher()) == null || (hVarPlus = tVar.w().plus(transactionDispatcher)) == null) ? z11 ? tVar.C() : tVar.w() : hVarPlus;
    }

    public static final <R> R b(t db2, boolean z11, boolean z12, z30.l<? super fa.b, ? extends R> block) {
        s.i(db2, "db");
        s.i(block, "block");
        db2.f();
        db2.g();
        return (R) w9.n.a(new a(db2, z11, z12, block, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <R> java.lang.Object c(u9.t r14, boolean r15, boolean r16, z30.l<? super fa.b, ? extends R> r17, kotlin.coroutines.Continuation<? super R> r18) {
        /*
            r0 = r18
            boolean r1 = r0 instanceof aa.c.C0011c
            if (r1 == 0) goto L16
            r1 = r0
            aa.c$c r1 = (aa.c.C0011c) r1
            int r2 = r1.f1249f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f1249f = r2
        L14:
            r6 = r1
            goto L1c
        L16:
            aa.c$c r1 = new aa.c$c
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r6.f1248e
            java.lang.Object r7 = q30.b.f()
            int r1 = r6.f1249f
            r2 = 3
            r3 = 2
            r8 = 1
            if (r1 == 0) goto L53
            if (r1 == r8) goto L4f
            if (r1 == r3) goto L3b
            if (r1 != r2) goto L33
            l30.v.b(r0)
            return r0
        L33:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L3b:
            boolean r14 = r6.f1247d
            boolean r15 = r6.f1246c
            java.lang.Object r1 = r6.f1245b
            z30.l r1 = (z30.l) r1
            java.lang.Object r3 = r6.f1244a
            u9.t r3 = (u9.t) r3
            l30.v.b(r0)
            r12 = r14
            r13 = r1
            r10 = r3
        L4d:
            r11 = r15
            goto L99
        L4f:
            l30.v.b(r0)
            return r0
        L53:
            l30.v.b(r0)
            boolean r0 = r14.E()
            if (r0 == 0) goto L7f
            boolean r0 = r14.L()
            if (r0 == 0) goto L7f
            boolean r0 = r14.F()
            if (r0 == 0) goto L7f
            aa.c$d r0 = new aa.c$d
            r4 = 0
            r3 = r14
            r2 = r15
            r1 = r16
            r5 = r17
            r0.<init>(r1, r2, r3, r4, r5)
            r2 = r0
            r6.f1249f = r8
            java.lang.Object r14 = r14.Q(r15, r2, r6)
            if (r14 != r7) goto L7e
            goto Lae
        L7e:
            return r14
        L7f:
            r4 = r16
            r6.f1244a = r14
            r5 = r17
            r6.f1245b = r5
            r6.f1246c = r15
            r6.f1247d = r4
            r6.f1249f = r3
            java.lang.Object r3 = aa.a.b(r14, r4, r6)
            if (r3 != r7) goto L94
            goto Lae
        L94:
            r10 = r14
            r0 = r3
            r12 = r4
            r13 = r5
            goto L4d
        L99:
            p30.h r0 = (p30.h) r0
            aa.c$b r8 = new aa.c$b
            r9 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r14 = 0
            r6.f1244a = r14
            r6.f1245b = r14
            r6.f1249f = r2
            java.lang.Object r14 = f70.i.g(r0, r8, r6)
            if (r14 != r7) goto Laf
        Lae:
            return r7
        Laf:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: aa.c.c(u9.t, boolean, boolean, z30.l, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final int d(File databaseFile) throws IOException {
        s.i(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i11 = byteBufferAllocate.getInt();
            v30.b.a(channel, null);
            return i11;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v30.b.a(channel, th2);
                throw th3;
            }
        }
    }
}
