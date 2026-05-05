package com.ovolab.asw.consumer2;

import android.content.Context;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.UserState;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.controller.CartController;
import com.ovolab.asw.consumer2.utils.StorageManager;
import f70.a0;
import f70.b2;
import f70.e1;
import f70.k;
import f70.l0;
import f70.o0;
import f70.w2;
import i70.b0;
import i70.g;
import i70.h;
import i70.i;
import i70.p0;
import i70.r0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import q30.b;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: UserRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0016\u0010\u0017\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020'0*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/ovolab/asw/consumer2/UserRepository;", "", "<init>", "()V", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ll30/j0;", "emitResult", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V", "Landroid/content/Context;", "context", "", "encryptionKey", "Lf70/b2;", "persistUser", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/lang/String;)Lf70/b2;", "init", "(Landroid/content/Context;Ljava/lang/String;)V", "readUser", "(Landroid/content/Context;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/User;", "writeUser", "(Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/model/user/User;Ljava/lang/String;)V", "Lkotlin/Function1;", "updater", "updateUser", "(Landroid/content/Context;Ljava/lang/String;Lz30/l;)V", "Li70/g;", "getUserFlow", "()Li70/g;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Lf70/a0;", "job", "Lf70/a0;", "Lf70/o0;", "coroutineScope", "Lf70/o0;", "Li70/b0;", "Lcom/ovolab/asw/consumer2/UserState;", "_userState", "Li70/b0;", "Li70/p0;", "userState", "Li70/p0;", "getUserState", "()Li70/p0;", "getUser", "()Lcom/ovolab/asw/consumer2/network/model/user/User;", "consumer2_appRelease"}, k = 1, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class UserRepository {
    private static final b0<UserState> _userState;
    private static final o0 coroutineScope;
    private static final a0 job;
    private static final p0<UserState> userState;
    public static final UserRepository INSTANCE = new UserRepository();
    private static final Gson gson = new Gson();

    /* JADX INFO: renamed from: com.ovolab.asw.consumer2.UserRepository$persistUser$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserRepository.kt */
    @f(c = "com.ovolab.asw.consumer2.UserRepository$persistUser$1", f = "UserRepository.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 1, 0})
    static final class AnonymousClass1 extends m implements p<o0, Continuation<? super j0>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $encryptionKey;
        final /* synthetic */ User $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(User user, Context context, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$user = user;
            this.$context = context;
            this.$encryptionKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$user, this.$context, this.$encryptionKey, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((AnonymousClass1) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.$user != null) {
                StorageManager storageManager = StorageManager.INSTANCE;
                Context context = this.$context;
                String json = UserRepository.gson.toJson(this.$user);
                s.h(json, "toJson(...)");
                storageManager.saveData(context, StorageManager.USER_KEY, json, this.$encryptionKey);
                storageManager.removeData(this.$context, CartController.CART_GUID_KEY);
            } else {
                StorageManager.INSTANCE.removeUser(this.$context);
            }
            return j0.f45804a;
        }
    }

    static {
        a0 a0VarB = w2.b(null, 1, null);
        job = a0VarB;
        coroutineScope = f70.p0.a(e1.a().plus(a0VarB).plus(new UserRepository$special$$inlined$CoroutineExceptionHandler$1(l0.INSTANCE)));
        b0<UserState> b0VarA = r0.a(UserState.Loading.INSTANCE);
        _userState = b0VarA;
        userState = i.b(b0VarA);
    }

    private UserRepository() {
    }

    private final void emitResult(User user) {
        _userState.setValue(new UserState.Result(user));
    }

    private final b2 persistUser(Context context, User user, String encryptionKey) {
        return k.d(coroutineScope, e1.b(), null, new AnonymousClass1(user, context, encryptionKey, null), 2, null);
    }

    public final User getUser() {
        UserState value = _userState.getValue();
        UserState.Result result = value instanceof UserState.Result ? (UserState.Result) value : null;
        if (result != null) {
            return result.getUser();
        }
        return null;
    }

    public final g<User> getUserFlow() {
        final p0<UserState> p0Var = userState;
        final g<Object> gVar = new g<Object>() { // from class: com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1

            /* JADX INFO: renamed from: com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
            public static final class AnonymousClass2<T> implements h {
                final /* synthetic */ h $this_unsafeFlow;

                /* JADX INFO: renamed from: com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
                @f(c = "com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1$2", f = "UserRepository.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
                public static final class AnonymousClass1 extends d {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(h hVar) {
                    this.$this_unsafeFlow = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1$2$1 r0 = (com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1$2$1 r0 = new com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.label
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
                        i70.h r6 = r4.$this_unsafeFlow
                        boolean r2 = r5 instanceof com.ovolab.asw.consumer2.UserState.Result
                        if (r2 == 0) goto L43
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L43
                        return r1
                    L43:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$filterIsInstance$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // i70.g
            public Object collect(h<? super Object> hVar, Continuation continuation) {
                Object objCollect = p0Var.collect(new AnonymousClass2(hVar), continuation);
                return objCollect == b.f() ? objCollect : j0.f45804a;
            }
        };
        return new g<User>() { // from class: com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1

            /* JADX INFO: renamed from: com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
            public static final class AnonymousClass2<T> implements h {
                final /* synthetic */ h $this_unsafeFlow;

                /* JADX INFO: renamed from: com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1$2$1, reason: invalid class name */
                @f(c = "com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1$2", f = "UserRepository.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
                public static final class AnonymousClass1 extends d {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(h hVar) {
                    this.$this_unsafeFlow = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // i70.h
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1$2$1 r0 = (com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1$2$1 r0 = new com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        l30.v.b(r6)
                        goto L45
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        l30.v.b(r6)
                        i70.h r6 = r4.$this_unsafeFlow
                        com.ovolab.asw.consumer2.UserState$Result r5 = (com.ovolab.asw.consumer2.UserState.Result) r5
                        com.ovolab.asw.consumer2.network.model.user.User r5 = r5.getUser()
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L45
                        return r1
                    L45:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ovolab.asw.consumer2.UserRepository$getUserFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // i70.g
            public Object collect(h<? super User> hVar, Continuation continuation) {
                Object objCollect = gVar.collect(new AnonymousClass2(hVar), continuation);
                return objCollect == b.f() ? objCollect : j0.f45804a;
            }
        };
    }

    public final p0<UserState> getUserState() {
        return userState;
    }

    public final void init(Context context, String encryptionKey) {
        s.i(context, "context");
        s.i(encryptionKey, "encryptionKey");
        emitResult(readUser(context, encryptionKey));
    }

    public final User readUser(Context context, String encryptionKey) {
        s.i(context, "context");
        s.i(encryptionKey, "encryptionKey");
        return (User) gson.fromJson(StorageManager.INSTANCE.getData(context, StorageManager.USER_KEY, encryptionKey), User.class);
    }

    public final void updateUser(Context context, String encryptionKey, l<? super User, User> updater) {
        UserState value;
        User userInvoke;
        s.i(context, "context");
        s.i(encryptionKey, "encryptionKey");
        s.i(updater, "updater");
        b0<UserState> b0Var = _userState;
        do {
            value = b0Var.getValue();
            UserState userState2 = value;
            if (userState2 instanceof UserState.Result) {
                userInvoke = updater.invoke(((UserState.Result) userState2).getUser());
            } else {
                if (!(userState2 instanceof UserState.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                userInvoke = updater.invoke(null);
            }
        } while (!b0Var.d(value, new UserState.Result(userInvoke)));
        persistUser(context, userInvoke, encryptionKey);
    }

    public final void writeUser(Context context, User user, String encryptionKey) {
        s.i(context, "context");
        s.i(encryptionKey, "encryptionKey");
        emitResult(user);
        persistUser(context, user, encryptionKey);
    }
}
