package kotlin;

import android.content.Context;
import b6.FontWeight;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import f70.b2;
import f70.k;
import f70.o0;
import f70.y0;
import kotlin.C3423nc;
import kotlin.C3503t2;
import kotlin.C3804c0;
import kotlin.C3873m;
import kotlin.C3905q3;
import kotlin.C3970z5;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC3848i2;
import kotlin.InterfaceC3888o0;
import kotlin.InterfaceC3901q;
import kotlin.InterfaceC3928t5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.g3;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l6.i;
import l6.x;
import n5.g;
import o4.e;
import t2.e3;
import t2.j;
import t2.q3;
import t2.u3;
import t4.d0;
import t4.k0;
import t4.o;
import u5.g0;
import u5.i0;
import x5.TextStyle;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: KVSearchBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aÁ\u0001\u0010\u0014\u001a\u00020\r2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00102\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u00102\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r0\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u001c²\u0006\u000e\u0010\u0016\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lo4/m;", "modifier", "", "initialText", "", "isEditable", "openKeyboardAtLaunch", "isScanEnabled", "", "delayMs", "placeholder", "hideClearIcon", "Lkotlin/Function0;", "Ll30/j0;", "onOpen", "onScan", "Lkotlin/Function1;", "onTyping", "onSearch", "onSaveRecent", "p", "(Lo4/m;Ljava/lang/String;ZZZJLjava/lang/String;ZLz30/a;Lz30/a;Lz30/l;Lz30/l;Lz30/l;Lz3/q;III)V", "text", "isTalkbackEnabled", "isFocused", "isKeyboardOpen", "Lf70/b2;", "job", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class fe {

    /* JADX INFO: compiled from: KVSearchBar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVSearchBarKt$KVSearchBar$10$1", f = "KVSearchBar.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f71864b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<String, j0> f71865c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f71866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<b2> f71867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f71868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ l<String, j0> f71869g;

        /* JADX INFO: renamed from: tb0.fe$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KVSearchBar.kt */
        @f(c = "nl.kruidvat.customer.app.ui.common.KVSearchBarKt$KVSearchBar$10$1$1", f = "KVSearchBar.kt", l = {141}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
        static final class C1088a extends m implements p<o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f71870a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ long f71871b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ l<String, j0> f71872c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f71873d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1088a(long j11, l<? super String, j0> lVar, String str, Continuation<? super C1088a> continuation) {
                super(2, continuation);
                this.f71871b = j11;
                this.f71872c = lVar;
                this.f71873d = str;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new C1088a(this.f71871b, this.f71872c, this.f71873d, continuation);
            }

            @Override // z30.p
            public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
                return ((C1088a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f71870a;
                if (i11 == 0) {
                    v.b(obj);
                    long j11 = this.f71871b;
                    this.f71870a = 1;
                    if (y0.b(j11, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    v.b(obj);
                }
                this.f71872c.invoke(this.f71873d);
                return j0.f45804a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(l<? super String, j0> lVar, InterfaceC3848i2<String> interfaceC3848i2, InterfaceC3848i2<b2> interfaceC3848i22, long j11, l<? super String, j0> lVar2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f71865c = lVar;
            this.f71866d = interfaceC3848i2;
            this.f71867e = interfaceC3848i22;
            this.f71868f = j11;
            this.f71869g = lVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f71865c, this.f71866d, this.f71867e, this.f71868f, this.f71869g, continuation);
            aVar.f71864b = obj;
            return aVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var = (o0) this.f71864b;
            q30.b.f();
            if (this.f71863a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            String strK = fe.K(this.f71866d);
            this.f71865c.invoke(strK);
            b2 b2VarV = fe.v(this.f71867e);
            if (b2VarV != null) {
                b2.a.a(b2VarV, null, 1, null);
            }
            fe.x(this.f71867e, k.d(o0Var, null, null, new C1088a(this.f71868f, this.f71869g, strK, null), 3, null));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVSearchBar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVSearchBarKt$KVSearchBar$6$1", f = "KVSearchBar.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f71875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f71876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ InterfaceC3848i2<String> f71877d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC3848i2<String> interfaceC3848i2, Context context, InterfaceC3848i2<String> interfaceC3848i22, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f71875b = interfaceC3848i2;
            this.f71876c = context;
            this.f71877d = interfaceC3848i22;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new b(this.f71875b, this.f71876c, this.f71877d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f71874a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (!r.q0(fe.K(this.f71877d))) {
                this.f71875b.setValue(this.f71876c.getString(nl.kruidvat.voordeelkaart.R.string.search_product_placeholder) + " " + fe.K(this.f71877d) + " " + this.f71876c.getString(nl.kruidvat.voordeelkaart.R.string.accessibility_content_description_search_bar));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVSearchBar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVSearchBarKt$KVSearchBar$7$1", f = "KVSearchBar.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Boolean> f71879b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC3928t5<Boolean> interfaceC3928t5, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f71879b = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new c(this.f71879b, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f71878a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (fe.t(this.f71879b)) {
                e90.a.f25306a.a(new z80.a());
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVSearchBar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVSearchBarKt$KVSearchBar$8$1", f = "KVSearchBar.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class d extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o f71881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC3928t5<Boolean> f71882c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(o oVar, InterfaceC3928t5<Boolean> interfaceC3928t5, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f71881b = oVar;
            this.f71882c = interfaceC3928t5;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new d(this.f71881b, this.f71882c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f71880a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (!fe.u(this.f71882c)) {
                o.A(this.f71881b, false, 1, null);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: KVSearchBar.kt */
    @f(c = "nl.kruidvat.customer.app.ui.common.KVSearchBarKt$KVSearchBar$9$1", f = "KVSearchBar.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f71884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d0 f71885c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(boolean z11, d0 d0Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f71884b = z11;
            this.f71885c = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f71884b, this.f71885c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f71883a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            if (this.f71884b) {
                d0.g(this.f71885c, 0, 1, null);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 A(InterfaceC3848i2 interfaceC3848i2, String str, String str2, i0 semantics) {
        s.i(semantics, "$this$semantics");
        if (!s.e(interfaceC3848i2.getValue(), "")) {
            str = (String) interfaceC3848i2.getValue();
        } else if (str == null) {
            str = str2;
        }
        g0.b0(semantics, str);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 B(l lVar, o oVar, InterfaceC3848i2 interfaceC3848i2, InterfaceC3848i2 interfaceC3848i22, g3 KeyboardActions) {
        s.i(KeyboardActions, "$this$KeyboardActions");
        b2 b2VarV = v(interfaceC3848i2);
        if (b2VarV != null) {
            b2.a.a(b2VarV, null, 1, null);
        }
        lVar.invoke(K(interfaceC3848i22));
        o.A(oVar, false, 1, null);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 C(InterfaceC3848i2 interfaceC3848i2, String it) {
        s.i(it, "it");
        L(interfaceC3848i2, it);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 D(String str, InterfaceC3901q interfaceC3901q, int i11) {
        String strB;
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(209520849, i11, -1, "nl.kruidvat.customer.app.ui.common.KVSearchBar.<anonymous> (KVSearchBar.kt:158)");
            }
            if (str == null) {
                interfaceC3901q.Y(-513925117);
                strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.search_products_home, interfaceC3901q, 6);
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(-513925582);
                interfaceC3901q.R();
                strB = str;
            }
            long jG = x.g(16);
            long jG2 = x.g(20);
            String str2 = strB;
            C3423nc.o(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(ce0.a.v0(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, ce0.c.b(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, jG2, null, null, null, 0, 0, null, 16646104, null), interfaceC3901q, 0, 0, 131070);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 E(String it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 F(boolean z11, final InterfaceC3848i2 interfaceC3848i2, boolean z12, final z30.a aVar, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-645018609, i11, -1, "nl.kruidvat.customer.app.ui.common.KVSearchBar.<anonymous> (KVSearchBar.kt:180)");
            }
            e.c cVarI = o4.e.INSTANCE.i();
            float f11 = 8;
            j.f fVarR = j.f70622a.r(i.j(f11));
            o4.m mVarP = e3.p(o4.m.INSTANCE, i.j(f11), 0.0f, 2, null);
            InterfaceC2455v0 interfaceC2455v0B = q3.b(fVarR, cVarI, interfaceC3901q, 54);
            int iHashCode = Long.hashCode(C3873m.b(interfaceC3901q, 0));
            InterfaceC3888o0 interfaceC3888o0T = interfaceC3901q.t();
            o4.m mVarE = o4.k.e(interfaceC3901q, mVarP);
            g.Companion companion = g.INSTANCE;
            z30.a<g> aVarB = companion.b();
            if (interfaceC3901q.l() == null) {
                C3873m.d();
            }
            interfaceC3901q.J();
            if (interfaceC3901q.getInserting()) {
                interfaceC3901q.M(aVarB);
            } else {
                interfaceC3901q.u();
            }
            InterfaceC3901q interfaceC3901qC = C3970z5.c(interfaceC3901q);
            C3970z5.i(interfaceC3901qC, interfaceC2455v0B, companion.d());
            C3970z5.i(interfaceC3901qC, interfaceC3888o0T, companion.f());
            C3970z5.d(interfaceC3901qC, Integer.valueOf(iHashCode), companion.c());
            C3970z5.g(interfaceC3901qC, companion.a());
            C3970z5.i(interfaceC3901qC, mVarE, companion.e());
            u3 u3Var = u3.f70811a;
            if (K(interfaceC3848i2).length() <= 0 || z11) {
                if (z12) {
                    interfaceC3901q.Y(1589274300);
                    boolean zX = interfaceC3901q.X(aVar);
                    Object objE = interfaceC3901q.E();
                    if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
                        objE = new z30.a() { // from class: tb0.vd
                            @Override // z30.a
                            public final Object invoke() {
                                return fe.H(aVar);
                            }
                        };
                        interfaceC3901q.w(objE);
                    }
                    C3503t2.c((z30.a) objE, null, false, null, null, null, C3016f1.f71836a.o(), interfaceC3901q, 1572864, 62);
                } else {
                    interfaceC3901q.Y(1581826519);
                }
                interfaceC3901q.R();
            } else {
                interfaceC3901q.Y(1588763823);
                boolean zX2 = interfaceC3901q.X(interfaceC3848i2);
                Object objE2 = interfaceC3901q.E();
                if (zX2 || objE2 == InterfaceC3901q.INSTANCE.a()) {
                    objE2 = new z30.a() { // from class: tb0.ud
                        @Override // z30.a
                        public final Object invoke() {
                            return fe.G(interfaceC3848i2);
                        }
                    };
                    interfaceC3901q.w(objE2);
                }
                C3503t2.c((z30.a) objE2, null, false, null, null, null, C3016f1.f71836a.n(), interfaceC3901q, 1572864, 62);
                interfaceC3901q.R();
            }
            interfaceC3901q.y();
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 G(InterfaceC3848i2 interfaceC3848i2) {
        L(interfaceC3848i2, "");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 H(z30.a aVar) {
        aVar.invoke();
        e90.a.f25306a.a(new z80.d());
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 I(o4.m mVar, String str, boolean z11, boolean z12, boolean z13, long j11, String str2, boolean z14, z30.a aVar, z30.a aVar2, l lVar, l lVar2, l lVar3, int i11, int i12, int i13, InterfaceC3901q interfaceC3901q, int i14) {
        p(mVar, str, z11, z12, z13, j11, str2, z14, aVar, aVar2, lVar, lVar2, lVar3, interfaceC3901q, C3905q3.a(i11 | 1), C3905q3.a(i12), i13);
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 J(String it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String K(InterfaceC3848i2<String> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    private static final void L(InterfaceC3848i2<String> interfaceC3848i2, String str) {
        interfaceC3848i2.setValue(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0806  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:337:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(o4.m r134, java.lang.String r135, final boolean r136, boolean r137, boolean r138, long r139, java.lang.String r141, boolean r142, z30.a<l30.j0> r143, z30.a<l30.j0> r144, z30.l<? super java.lang.String, l30.j0> r145, z30.l<? super java.lang.String, l30.j0> r146, z30.l<? super java.lang.String, l30.j0> r147, kotlin.InterfaceC3901q r148, final int r149, final int r150, final int r151) {
        /*
            Method dump skipped, instruction units count: 2135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.fe.p(o4.m, java.lang.String, boolean, boolean, boolean, long, java.lang.String, boolean, z30.a, z30.a, z30.l, z30.l, z30.l, z3.q, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 q() {
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 r() {
        return j0.f45804a;
    }

    private static final boolean s(InterfaceC3848i2<Boolean> interfaceC3848i2) {
        return interfaceC3848i2.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean t(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean u(InterfaceC3928t5<Boolean> interfaceC3928t5) {
        return interfaceC3928t5.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 v(InterfaceC3848i2<b2> interfaceC3848i2) {
        return interfaceC3848i2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 w(String it) {
        s.i(it, "it");
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(InterfaceC3848i2<b2> interfaceC3848i2, b2 b2Var) {
        interfaceC3848i2.setValue(b2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 y(z30.a aVar) {
        aVar.invoke();
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 z(l lVar, InterfaceC3848i2 interfaceC3848i2, k0 it) {
        s.i(it, "it");
        if (!it.a()) {
            lVar.invoke(K(interfaceC3848i2));
        }
        return j0.f45804a;
    }
}
