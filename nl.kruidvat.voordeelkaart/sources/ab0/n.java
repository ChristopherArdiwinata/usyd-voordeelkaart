package ab0;

import ab0.BabyClubState;
import android.app.Application;
import androidx.view.C1408o;
import androidx.view.e1;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.google.gson.Gson;
import com.ovolab.asw.consumer2.network.model.user.Child;
import com.ovolab.asw.consumer2.network.model.user.ChildrenList;
import com.ovolab.asw.consumer2.network.model.user.Gender;
import com.ovolab.asw.consumer2.network.model.user.PersonalInformation;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.ResponseApi;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import f70.o0;
import i70.b0;
import i70.p0;
import j$.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kc0.a1;
import kc0.d1;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import l30.z;
import nl.kruidvat.customer.app.core.KVApp;
import z30.p;

/* JADX INFO: compiled from: BabyClubViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001TB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u0015J\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0015J\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b#\u0010\u001bJ\r\u0010$\u001a\u00020\u000e¢\u0006\u0004\b$\u0010\u0015J\r\u0010%\u001a\u00020\u000e¢\u0006\u0004\b%\u0010\u0015J\r\u0010&\u001a\u00020\u000e¢\u0006\u0004\b&\u0010\u0015R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\f0/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002050+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010-R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u0002050/8\u0006¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b9\u00103R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010F\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0017\u0010I\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010ER\u0017\u0010O\u001a\u00020J8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010R\u001a\u00020A8\u0006¢\u0006\f\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010E¨\u0006U"}, d2 = {"Lab0/n;", "Lpa0/c;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "", "", "", "", "Q", "()Ljava/util/List;", "Lab0/i;", "state", "Ll30/j0;", m20.a.f49005b, "(Lab0/i;)V", "date", "J", "(Ljava/lang/String;)V", "b0", "()V", "T", "a0", "Lcom/ovolab/asw/consumer2/network/model/user/Child;", "child", "Y", "(Lcom/ovolab/asw/consumer2/network/model/user/Child;)V", "Z", "X", "U", "Lab0/k$a;", "pregnancy", "V", "(Lab0/k$a;)V", "d0", "e0", "c0", "W", "Lkc0/j;", "g", "Lkc0/j;", "formDateHandler", "Li70/b0;", "h", "Li70/b0;", "_babyClubJoinState", "Li70/p0;", "i", "Li70/p0;", "K", "()Li70/p0;", "babyClubJoinState", "Lab0/k;", "j", "_babyClubState", "k", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "babyClubState", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "l", "Ll30/m;", "R", "()Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "userController", "Lkc0/a1;", "m", "Lkc0/a1;", "N", "()Lkc0/a1;", "editChildFormStepUseCase", "n", "O", "editExpectedChildFormStepUseCase", "Lkc0/d1;", "o", "Lkc0/d1;", "M", "()Lkc0/d1;", "editBornChildFormUseCase", "p", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "joinBabyClubFormStepUseCase", "q", "b", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class n extends pa0.c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1410r = 8;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Gson f1411x = new Gson();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final kc0.j formDateHandler;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final b0<BabyClubJoinState> _babyClubJoinState;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final p0<BabyClubJoinState> babyClubJoinState;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<BabyClubState> _babyClubState;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final p0<BabyClubState> babyClubState;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final l30.m userController;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final a1 editChildFormStepUseCase;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final a1 editExpectedChildFormStepUseCase;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final d1 editBornChildFormUseCase;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final a1 joinBabyClubFormStepUseCase;

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$1", f = "BabyClubViewModel.kt", l = {R.styleable.AppCompatTheme_buttonStyleSmall}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class a extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1422a;

        /* JADX INFO: renamed from: ab0.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BabyClubViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$1$1", f = "BabyClubViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "Ll30/j0;", "<anonymous>", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)V"}, k = 3, mv = {2, 2, 0})
        static final class C0013a extends kotlin.coroutines.jvm.internal.m implements p<User, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1424a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f1425b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ n f1426c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0013a(n nVar, Continuation<? super C0013a> continuation) {
                super(2, continuation);
                this.f1426c = nVar;
            }

            @Override // z30.p
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object invoke(User user, Continuation<? super j0> continuation) {
                return ((C0013a) create(user, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                C0013a c0013a = new C0013a(this.f1426c, continuation);
                c0013a.f1425b = obj;
                return c0013a;
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r27) {
                /*
                    Method dump skipped, instruction units count: 248
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: ab0.n.a.C0013a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new a(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1422a;
            if (i11 == 0) {
                v.b(obj);
                i70.g gVarA = C1408o.a(KVApp.INSTANCE.get().getUser());
                C0013a c0013a = new C0013a(n.this, null);
                this.f1422a = 1;
                if (i70.i.j(gVarA, c0013a, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1427a;

        static {
            int[] iArr = new int[ab0.j.values().length];
            try {
                iArr[ab0.j.BABY_NO_GIFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ab0.j.BABY_WITH_GIFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ab0.j.BABY_PREGNANCY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1427a = iArr;
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JV\u0010\f\u001a$\u0012\u0006\b\u0001\u0012\u00020\t\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\n0\bj\b\u0012\u0004\u0012\u00020\t`\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005H\u0094@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"ab0/n$d", "Lkc0/a1;", "", "url", "method", "", "", "dto", "Lcom/ovolab/asw/consumer2/network/network/ResponseApi;", "Lve0/e0;", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/network/ApiResponse;", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends a1 {

        /* JADX INFO: compiled from: BabyClubViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f1429a;

            static {
                int[] iArr = new int[ab0.j.values().length];
                try {
                    iArr[ab0.j.BABY_NO_GIFT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ab0.j.BABY_WITH_GIFT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ab0.j.BABY_PREGNANCY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f1429a = iArr;
            }
        }

        /* JADX INFO: compiled from: BabyClubViewModel.kt */
        @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$joinBabyClubFormStepUseCase$1", f = "BabyClubViewModel.kt", l = {R.styleable.AppCompatTheme_seekBarStyle, 101, 106, R.styleable.AppCompatTheme_toolbarStyle, R.styleable.AppCompatTheme_windowActionBarOverlay}, m = "buildDataForSubmit", v = 1)
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        static final class b extends kotlin.coroutines.jvm.internal.d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f1430a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f1431b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f1432c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f1433d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f1434e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            /* synthetic */ Object f1435f;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f1437h;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f1435f = obj;
                this.f1437h |= Integer.MIN_VALUE;
                return d.this.e(null, null, null, this);
            }
        }

        d() {
            super(0, true, null, 5, null);
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x00e1, code lost:
        
            if (r14 == r0) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0138, code lost:
        
            if (r14 == r0) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0165, code lost:
        
            if (r14 == r0) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x01c4, code lost:
        
            if (r14 == r0) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0200, code lost:
        
            if (r14 == r0) goto L65;
         */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
        @Override // kc0.a1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        protected java.lang.Object e(java.lang.String r11, java.lang.String r12, java.util.Map<java.lang.String, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super com.ovolab.asw.consumer2.network.network.ResponseApi<? extends ve0.e0, ? extends gk0.y<? extends ve0.e0>>> r14) {
            /*
                Method dump skipped, instruction units count: 578
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ab0.n.d.e(java.lang.String, java.lang.String, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$loadJoinForm$1", f = "BabyClubViewModel.kt", l = {233}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1439b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f1440c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1441d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BabyClubJoinState f1442e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ n f1443f;

        /* JADX INFO: compiled from: BabyClubViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f1444a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final /* synthetic */ int[] f1445b;

            static {
                int[] iArr = new int[ab0.j.values().length];
                try {
                    iArr[ab0.j.BABY_NO_GIFT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ab0.j.BABY_WITH_GIFT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ab0.j.BABY_PREGNANCY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f1444a = iArr;
                int[] iArr2 = new int[da0.g.values().length];
                try {
                    iArr2[da0.g.BABY_CLUB_NO_GIFT.ordinal()] = 1;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[da0.g.BABY_CLUB_WITH_GIFT.ordinal()] = 2;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[da0.g.BABY_CLUB_PREGNANCY.ordinal()] = 3;
                } catch (NoSuchFieldError unused6) {
                }
                f1445b = iArr2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(BabyClubJoinState babyClubJoinState, n nVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f1442e = babyClubJoinState;
            this.f1443f = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return new e(this.f1442e, this.f1443f, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = q30.b.f()
                int r1 = r13.f1441d
                r2 = 1
                if (r1 == 0) goto L24
                if (r1 != r2) goto L1c
                java.lang.Object r0 = r13.f1440c
                java.util.Map r0 = (java.util.Map) r0
                java.lang.Object r0 = r13.f1439b
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r0 = r13.f1438a
                da0.g r0 = (da0.g) r0
                l30.v.b(r14)
                goto Lba
            L1c:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L24:
                l30.v.b(r14)
                ab0.i r14 = r13.f1442e
                ab0.j r14 = r14.getStep()
                int[] r1 = ab0.n.e.a.f1444a
                int r14 = r14.ordinal()
                r14 = r1[r14]
                r1 = 3
                r3 = 0
                r4 = 2
                if (r14 == r2) goto L47
                if (r14 == r4) goto L44
                if (r14 == r1) goto L40
                r6 = r3
                goto L4a
            L40:
                da0.g r14 = da0.g.BABY_CLUB_PREGNANCY
            L42:
                r6 = r14
                goto L4a
            L44:
                da0.g r14 = da0.g.BABY_CLUB_WITH_GIFT
                goto L42
            L47:
                da0.g r14 = da0.g.BABY_CLUB_NO_GIFT
                goto L42
            L4a:
                if (r6 != 0) goto L4f
                l30.j0 r14 = l30.j0.f45804a
                return r14
            L4f:
                ab0.i r14 = r13.f1442e
                j$.time.LocalDate r14 = r14.getBabyBirthDate()
                if (r14 == 0) goto Lbd
                ab0.n r5 = r13.f1443f
                kc0.j r5 = ab0.n.E(r5)
                java.lang.String r14 = kc0.j.d(r5, r14, r3, r4, r3)
                if (r14 != 0) goto L64
                goto Lbd
            L64:
                java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
                r7.<init>()
                int[] r3 = ab0.n.e.a.f1445b
                int r5 = r6.ordinal()
                r3 = r3[r5]
                if (r3 == r2) goto L87
                if (r3 == r4) goto L87
                if (r3 == r1) goto L78
                goto L93
            L78:
                java.lang.String r1 = "pregnancyDueDate"
                r7.put(r1, r14)
                java.lang.String r1 = "pregnancy"
                java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.b.a(r2)
                r7.put(r1, r3)
                goto L93
            L87:
                java.lang.String r1 = "dateOfBirth"
                r7.put(r1, r14)
                java.lang.String r1 = "gender"
                java.lang.String r3 = "MALE"
                r7.put(r1, r3)
            L93:
                ab0.n r1 = r13.f1443f
                kc0.a1 r5 = r1.getJoinBabyClubFormStepUseCase()
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.l.a(r6)
                r13.f1438a = r1
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r14)
                r13.f1439b = r14
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.l.a(r7)
                r13.f1440c = r14
                r13.f1441d = r2
                r8 = 0
                r9 = 0
                r11 = 12
                r12 = 0
                r10 = r13
                java.lang.Object r14 = kc0.a1.u(r5, r6, r7, r8, r9, r10, r11, r12)
                if (r14 != r0) goto Lba
                return r0
            Lba:
                l30.j0 r14 = l30.j0.f45804a
                return r14
            Lbd:
                l30.j0 r14 = l30.j0.f45804a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: ab0.n.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$optOutBabyClub$2", f = "BabyClubViewModel.kt", l = {419, 430}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1447b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new f(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objUpdateUserPatch;
            ResponseApi responseApi;
            ResponseApi responseApi2;
            b0 b0Var;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f1447b;
            if (i11 == 0) {
                v.b(obj);
                UserController userControllerR = n.this.R();
                Map<String, Object> mapF = r0.f(z.a("personalInformation", r0.l(z.a("children", u.n()), z.a("pregnant", kotlin.coroutines.jvm.internal.b.a(false)))));
                this.f1447b = 1;
                objUpdateUserPatch = userControllerR.updateUserPatch("current", false, mapF, this);
                if (objUpdateUserPatch != objF) {
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                responseApi2 = (ResponseApi) this.f1446a;
                v.b(obj);
                responseApi = responseApi2;
                b0Var = n.this._babyClubState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, BabyClubState.b((BabyClubState) value, false, null, null, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), false, 31, null)));
                return j0.f45804a;
            }
            v.b(obj);
            objUpdateUserPatch = obj;
            responseApi = (ResponseApi) objUpdateUserPatch;
            if (responseApi.isSuccessful()) {
                UserController userControllerR2 = n.this.R();
                this.f1446a = responseApi;
                this.f1447b = 2;
                if (UserController.getUser$default(userControllerR2, null, null, null, this, 7, null) != objF) {
                    responseApi2 = responseApi;
                    responseApi = responseApi2;
                }
                return objF;
            }
            b0Var = n.this._babyClubState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, BabyClubState.b((BabyClubState) value, false, null, null, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), false, 31, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$reloadChildren$1", f = "BabyClubViewModel.kt", l = {283}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class g extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1449a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new g(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f1449a;
            if (i11 == 0) {
                v.b(obj);
                UserController userControllerR = n.this.R();
                this.f1449a = 1;
                if (UserController.getUser$default(userControllerR, null, null, null, this, 7, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$removeChild$1", f = "BabyClubViewModel.kt", l = {246, 251}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f1453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f1454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1455e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Child f1457g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Child child, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f1457g = child;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new h(this.f1457g, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            boolean zRemove;
            Object objUpdateChildren$default;
            BabyClubState babyClubState;
            List list;
            ResponseApi responseApi;
            ResponseApi responseApi2;
            b0 b0Var;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f1455e;
            if (i11 == 0) {
                v.b(obj);
                BabyClubState value2 = n.this.L().getValue();
                List listR1 = kotlin.collections.n.r1(value2.getChildren());
                zRemove = listR1.remove(this.f1457g);
                if (zRemove) {
                    UserController userControllerR = n.this.R();
                    ChildrenList childrenList = new ChildrenList(u.k1(listR1));
                    boolean z11 = value2.getChildrenCount() > 1;
                    this.f1451a = kotlin.coroutines.jvm.internal.l.a(value2);
                    this.f1452b = kotlin.coroutines.jvm.internal.l.a(listR1);
                    this.f1454d = zRemove;
                    this.f1455e = 1;
                    objUpdateChildren$default = UserController.updateChildren$default(userControllerR, null, z11, childrenList, this, 1, null);
                    if (objUpdateChildren$default != objF) {
                        babyClubState = value2;
                        list = listR1;
                    }
                    return objF;
                }
                return j0.f45804a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                responseApi2 = (ResponseApi) this.f1453c;
                v.b(obj);
                responseApi = responseApi2;
                b0Var = n.this._babyClubState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, BabyClubState.b((BabyClubState) value, false, null, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, false, 111, null)));
                return j0.f45804a;
            }
            boolean z12 = this.f1454d;
            list = (List) this.f1452b;
            babyClubState = (BabyClubState) this.f1451a;
            v.b(obj);
            zRemove = z12;
            objUpdateChildren$default = obj;
            responseApi = (ResponseApi) objUpdateChildren$default;
            if (responseApi.isSuccessful()) {
                UserController userControllerR2 = n.this.R();
                this.f1451a = kotlin.coroutines.jvm.internal.l.a(babyClubState);
                this.f1452b = kotlin.coroutines.jvm.internal.l.a(list);
                this.f1453c = responseApi;
                this.f1454d = zRemove;
                this.f1455e = 2;
                if (UserController.getUser$default(userControllerR2, null, null, null, this, 7, null) != objF) {
                    responseApi2 = responseApi;
                    responseApi = responseApi2;
                }
                return objF;
            }
            b0Var = n.this._babyClubState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, BabyClubState.b((BabyClubState) value, false, null, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, false, 111, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$removePregnancy$1", f = "BabyClubViewModel.kt", l = {263, 273}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class i extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1460c;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new i(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((i) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            BabyClubState value;
            Object objUpdateUserPatch;
            ResponseApi responseApi;
            ResponseApi responseApi2;
            b0 b0Var;
            Object value2;
            Object objF = q30.b.f();
            int i11 = this.f1460c;
            if (i11 == 0) {
                v.b(obj);
                value = n.this.L().getValue();
                UserController userControllerR = n.this.R();
                boolean z11 = value.getChildrenCount() > 1;
                Map<String, Object> mapF = r0.f(z.a("personalInformation", r0.f(z.a("pregnant", kotlin.coroutines.jvm.internal.b.a(false)))));
                this.f1458a = kotlin.coroutines.jvm.internal.l.a(value);
                this.f1460c = 1;
                objUpdateUserPatch = userControllerR.updateUserPatch("current", z11, mapF, this);
                if (objUpdateUserPatch != objF) {
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                responseApi2 = (ResponseApi) this.f1459b;
                v.b(obj);
                responseApi = responseApi2;
                b0Var = n.this._babyClubState;
                do {
                    value2 = b0Var.getValue();
                } while (!b0Var.d(value2, BabyClubState.b((BabyClubState) value2, false, null, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, false, 111, null)));
                return j0.f45804a;
            }
            value = (BabyClubState) this.f1458a;
            v.b(obj);
            objUpdateUserPatch = obj;
            responseApi = (ResponseApi) objUpdateUserPatch;
            if (responseApi.isSuccessful()) {
                UserController userControllerR2 = n.this.R();
                this.f1458a = kotlin.coroutines.jvm.internal.l.a(value);
                this.f1459b = responseApi;
                this.f1460c = 2;
                if (UserController.getUser$default(userControllerR2, null, null, null, this, 7, null) != objF) {
                    responseApi2 = responseApi;
                    responseApi = responseApi2;
                }
                return objF;
            }
            b0Var = n.this._babyClubState;
            do {
                value2 = b0Var.getValue();
            } while (!b0Var.d(value2, BabyClubState.b((BabyClubState) value2, false, null, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, false, 111, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$updateBornChild$1", f = "BabyClubViewModel.kt", l = {395, 406}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class j extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f1464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f1465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f1466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1467f;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new j(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((j) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listR1;
            List<a1> value;
            Map<String, Object> mapJ;
            Object objUpdateUserPatch;
            Map<String, Object> map;
            ResponseApi responseApi;
            ResponseApi responseApi2;
            b0 b0Var;
            Object value2;
            Object objF = q30.b.f();
            int i11 = this.f1467f;
            if (i11 == 0) {
                v.b(obj);
                listR1 = kotlin.collections.n.r1(n.this.L().getValue().getChildren());
                value = n.this.getEditBornChildFormUseCase().i().getValue();
                Map<String, Object> mapJ2 = value.get(0).o().getValue().j();
                mapJ = value.get(1).o().getValue().j();
                Object obj2 = mapJ2.get("dateOfBirth");
                String str = obj2 instanceof String ? (String) obj2 : null;
                Object obj3 = mapJ.get("gender");
                String str2 = obj3 instanceof String ? (String) obj3 : null;
                Gender genderValueOf = str2 != null ? Gender.valueOf(str2) : null;
                Object obj4 = mapJ.get(EContextPaymentMethod.FIRST_NAME);
                listR1.add(new Child(null, str, obj4 instanceof String ? (String) obj4 : null, genderValueOf, 1, null));
                UserController userControllerR = n.this.R();
                Map<String, Object> mapF = r0.f(z.a("personalInformation", r0.l(z.a("children", listR1), z.a("pregnant", kotlin.coroutines.jvm.internal.b.a(false)))));
                this.f1462a = kotlin.coroutines.jvm.internal.l.a(listR1);
                this.f1463b = kotlin.coroutines.jvm.internal.l.a(value);
                this.f1464c = kotlin.coroutines.jvm.internal.l.a(mapJ2);
                this.f1465d = kotlin.coroutines.jvm.internal.l.a(mapJ);
                this.f1467f = 1;
                objUpdateUserPatch = userControllerR.updateUserPatch("current", true, mapF, this);
                if (objUpdateUserPatch != objF) {
                    map = mapJ2;
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                responseApi2 = (ResponseApi) this.f1466e;
                v.b(obj);
                responseApi = responseApi2;
                b0Var = n.this._babyClubState;
                do {
                    value2 = b0Var.getValue();
                } while (!b0Var.d(value2, BabyClubState.b((BabyClubState) value2, false, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, null, false, R.styleable.AppCompatTheme_windowActionModeOverlay, null)));
                return j0.f45804a;
            }
            Map<String, Object> map2 = (Map) this.f1465d;
            map = (Map) this.f1464c;
            value = (List) this.f1463b;
            listR1 = (List) this.f1462a;
            v.b(obj);
            mapJ = map2;
            objUpdateUserPatch = obj;
            responseApi = (ResponseApi) objUpdateUserPatch;
            if (responseApi.isSuccessful()) {
                UserController userControllerR2 = n.this.R();
                this.f1462a = kotlin.coroutines.jvm.internal.l.a(listR1);
                this.f1463b = kotlin.coroutines.jvm.internal.l.a(value);
                this.f1464c = kotlin.coroutines.jvm.internal.l.a(map);
                this.f1465d = kotlin.coroutines.jvm.internal.l.a(mapJ);
                this.f1466e = responseApi;
                this.f1467f = 2;
                if (UserController.getUser$default(userControllerR2, null, null, null, this, 7, null) != objF) {
                    responseApi2 = responseApi;
                    responseApi = responseApi2;
                }
                return objF;
            }
            b0Var = n.this._babyClubState;
            do {
                value2 = b0Var.getValue();
            } while (!b0Var.d(value2, BabyClubState.b((BabyClubState) value2, false, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, null, false, R.styleable.AppCompatTheme_windowActionModeOverlay, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$updateChild$1", f = "BabyClubViewModel.kt", l = {339, 349}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class k extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f1471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f1472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1473e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1474f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f1475g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Child f1477i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Child child, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f1477i = child;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new k(this.f1477i, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((k) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            int i11;
            n nVar;
            Object objUpdateChildren$default;
            List list;
            int i12;
            Map<String, Object> map;
            ResponseApi responseApi;
            ResponseApi responseApi2;
            n nVar2;
            b0 b0Var;
            Object value;
            Object objF = q30.b.f();
            int i13 = this.f1475g;
            if (i13 == 0) {
                v.b(obj);
                List listR1 = kotlin.collections.n.r1(n.this.L().getValue().getChildren());
                Child child = this.f1477i;
                Iterator it = listR1.iterator();
                i11 = 0;
                int i14 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i14 = -1;
                        break;
                    }
                    if (s.e(((Child) it.next()).getId(), child.getId())) {
                        break;
                    }
                    i14++;
                }
                Integer numD = kotlin.coroutines.jvm.internal.b.d(i14);
                if (numD.intValue() == -1) {
                    numD = null;
                }
                if (numD != null) {
                    nVar = n.this;
                    Child child2 = this.f1477i;
                    int iIntValue = numD.intValue();
                    Map<String, Object> mapJ = nVar.getEditChildFormStepUseCase().o().getValue().j();
                    Object obj2 = mapJ.get(EContextPaymentMethod.FIRST_NAME);
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    Object obj3 = mapJ.get("gender");
                    String str2 = obj3 instanceof String ? (String) obj3 : null;
                    Gender genderValueOf = str2 != null ? Gender.valueOf(str2) : null;
                    Object obj4 = mapJ.get("dateOfBirth");
                    listR1.set(iIntValue, Child.copy$default(child2, null, obj4 instanceof String ? (String) obj4 : null, str, genderValueOf, 1, null));
                    UserController userControllerR = nVar.R();
                    ChildrenList childrenList = new ChildrenList(listR1);
                    this.f1469a = kotlin.coroutines.jvm.internal.l.a(listR1);
                    this.f1470b = nVar;
                    this.f1471c = kotlin.coroutines.jvm.internal.l.a(mapJ);
                    this.f1473e = iIntValue;
                    this.f1474f = 0;
                    this.f1475g = 1;
                    objUpdateChildren$default = UserController.updateChildren$default(userControllerR, null, true, childrenList, this, 1, null);
                    if (objUpdateChildren$default != objF) {
                        list = listR1;
                        i12 = iIntValue;
                        map = mapJ;
                    }
                    return objF;
                }
                return j0.f45804a;
            }
            if (i13 != 1) {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                responseApi2 = (ResponseApi) this.f1472d;
                nVar2 = (n) this.f1470b;
                v.b(obj);
                responseApi = responseApi2;
                nVar = nVar2;
                b0Var = nVar._babyClubState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, BabyClubState.b((BabyClubState) value, false, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, null, false, R.styleable.AppCompatTheme_windowActionModeOverlay, null)));
                return j0.f45804a;
            }
            int i15 = this.f1474f;
            i12 = this.f1473e;
            map = (Map) this.f1471c;
            n nVar3 = (n) this.f1470b;
            list = (List) this.f1469a;
            v.b(obj);
            i11 = i15;
            nVar = nVar3;
            objUpdateChildren$default = obj;
            responseApi = (ResponseApi) objUpdateChildren$default;
            if (responseApi.isSuccessful()) {
                e90.a.f25306a.a(new i80.b("my_account"));
                UserController userControllerR2 = nVar.R();
                this.f1469a = kotlin.coroutines.jvm.internal.l.a(list);
                this.f1470b = nVar;
                this.f1471c = kotlin.coroutines.jvm.internal.l.a(map);
                this.f1472d = responseApi;
                this.f1473e = i12;
                this.f1474f = i11;
                this.f1475g = 2;
                if (UserController.getUser$default(userControllerR2, null, null, null, this, 7, null) != objF) {
                    responseApi2 = responseApi;
                    nVar2 = nVar;
                    responseApi = responseApi2;
                    nVar = nVar2;
                }
                return objF;
            }
            b0Var = nVar._babyClubState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, BabyClubState.b((BabyClubState) value, false, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, null, false, R.styleable.AppCompatTheme_windowActionModeOverlay, null)));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: BabyClubViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.ui.babyclub.BabyClubViewModel$updateExpectedChild$1", f = "BabyClubViewModel.kt", l = {362, 373}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class l extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1478a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f1479b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f1480c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f1481d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1482e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1483f;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return n.this.new l(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((l) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Map<String, Object> mapJ;
            Object objUpdateUserPatch;
            n nVar;
            String str;
            int i11;
            ResponseApi responseApi;
            n nVar2;
            ResponseApi responseApi2;
            b0 b0Var;
            Object value;
            Object objF = q30.b.f();
            int i12 = this.f1483f;
            if (i12 == 0) {
                v.b(obj);
                mapJ = n.this.getEditExpectedChildFormStepUseCase().o().getValue().j();
                Object obj2 = mapJ.get("dateOfBirth");
                String str2 = obj2 instanceof String ? (String) obj2 : null;
                if (str2 != null) {
                    n nVar3 = n.this;
                    UserController userControllerR = nVar3.R();
                    Map<String, Object> mapF = r0.f(z.a("personalInformation", r0.l(z.a("pregnant", kotlin.coroutines.jvm.internal.b.a(true)), z.a("pregnancyDueDate", str2))));
                    this.f1478a = kotlin.coroutines.jvm.internal.l.a(mapJ);
                    this.f1479b = nVar3;
                    this.f1480c = kotlin.coroutines.jvm.internal.l.a(str2);
                    this.f1482e = 0;
                    this.f1483f = 1;
                    objUpdateUserPatch = userControllerR.updateUserPatch("current", true, mapF, this);
                    if (objUpdateUserPatch != objF) {
                        nVar = nVar3;
                        str = str2;
                        i11 = 0;
                    }
                    return objF;
                }
                return j0.f45804a;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                responseApi2 = (ResponseApi) this.f1481d;
                nVar2 = (n) this.f1479b;
                v.b(obj);
                responseApi = responseApi2;
                nVar = nVar2;
                b0Var = nVar._babyClubState;
                do {
                    value = b0Var.getValue();
                } while (!b0Var.d(value, BabyClubState.b((BabyClubState) value, false, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, null, false, R.styleable.AppCompatTheme_windowActionModeOverlay, null)));
                return j0.f45804a;
            }
            i11 = this.f1482e;
            String str3 = (String) this.f1480c;
            n nVar4 = (n) this.f1479b;
            mapJ = (Map) this.f1478a;
            v.b(obj);
            nVar = nVar4;
            str = str3;
            objUpdateUserPatch = obj;
            responseApi = (ResponseApi) objUpdateUserPatch;
            if (responseApi.isSuccessful()) {
                UserController userControllerR2 = nVar.R();
                this.f1478a = kotlin.coroutines.jvm.internal.l.a(mapJ);
                this.f1479b = nVar;
                this.f1480c = kotlin.coroutines.jvm.internal.l.a(str);
                this.f1481d = responseApi;
                this.f1482e = i11;
                this.f1483f = 2;
                if (UserController.getUser$default(userControllerR2, null, null, null, this, 7, null) != objF) {
                    nVar2 = nVar;
                    responseApi2 = responseApi;
                    responseApi = responseApi2;
                    nVar = nVar2;
                }
                return objF;
            }
            b0Var = nVar._babyClubState;
            do {
                value = b0Var.getValue();
            } while (!b0Var.d(value, BabyClubState.b((BabyClubState) value, false, null, null, kotlin.coroutines.jvm.internal.b.a(responseApi.isSuccessful()), null, null, false, R.styleable.AppCompatTheme_windowActionModeOverlay, null)));
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Application app2) {
        super(app2);
        s.i(app2, "app");
        this.formDateHandler = new kc0.j();
        b0<BabyClubJoinState> b0VarA = i70.r0.a(new BabyClubJoinState(null, null, null, false, null, false, false, 127, null));
        this._babyClubJoinState = b0VarA;
        this.babyClubJoinState = i70.i.b(b0VarA);
        b0<BabyClubState> b0VarA2 = i70.r0.a(new BabyClubState(false, null, null, null, null, null, false, 127, null));
        this._babyClubState = b0VarA2;
        this.babyClubState = i70.i.b(b0VarA2);
        this.userController = l30.n.b(new z30.a() { // from class: ab0.m
            @Override // z30.a
            public final Object invoke() {
                return n.f0();
            }
        });
        f70.k.d(e1.a(this), f70.e1.a(), null, new a(null), 2, null);
        this.editChildFormStepUseCase = new a1(0, false, null, 7, null);
        this.editExpectedChildFormStepUseCase = new a1(0, false, null, 7, null);
        this.editBornChildFormUseCase = new d1(null, false, 3, null);
        this.joinBabyClubFormStepUseCase = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Map<String, Object>> Q() {
        PersonalInformation personalInformation;
        Child[] children;
        Gson gson = new Gson();
        User user = KVApp.INSTANCE.getUser();
        if (user == null || (personalInformation = user.getPersonalInformation()) == null || (children = personalInformation.getChildren()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(children.length);
        for (Child child : children) {
            arrayList.add(ab0.l.b(child, gson));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserController R() {
        return (UserController) this.userController.getValue();
    }

    private final void S(BabyClubJoinState state) {
        f70.k.d(e1.a(this), null, null, new e(state, this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserController f0() {
        return KVApp.INSTANCE.getApis().getUserController();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J(java.lang.String r13) {
        /*
            r12 = this;
            if (r13 != 0) goto L4
            goto L75
        L4:
            i70.b0<ab0.i> r0 = r12._babyClubJoinState
        L6:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            ab0.i r2 = (ab0.BabyClubJoinState) r2
            kc0.j r3 = r12.formDateHandler
            j$.time.LocalDate r3 = r3.g(r13)
            j$.time.LocalDate r4 = j$.time.LocalDate.now()
            r5 = 0
            r6 = 0
            if (r3 != 0) goto L1e
            ab0.a r4 = ab0.a.INVALID_DATE
            goto L53
        L1e:
            r7 = 8
            j$.time.LocalDate r7 = r4.plusMonths(r7)
            boolean r7 = r3.isAfter(r7)
            if (r7 == 0) goto L2d
            ab0.a r4 = ab0.a.INVALID_PREGNANCY
            goto L53
        L2d:
            nl.kruidvat.customer.app.core.KVApp$a r7 = nl.kruidvat.customer.app.core.KVApp.INSTANCE
            com.ovolab.asw.consumer2.network.model.user.User r7 = r7.getUser()
            if (r7 == 0) goto L46
            com.ovolab.asw.consumer2.network.model.user.PersonalInformation r7 = r7.getPersonalInformation()
            if (r7 == 0) goto L46
            java.lang.Boolean r7 = r7.getPregnant()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r7 = kotlin.jvm.internal.s.e(r7, r8)
            goto L47
        L46:
            r7 = r6
        L47:
            if (r7 == 0) goto L52
            boolean r4 = r3.isAfter(r4)
            if (r4 == 0) goto L52
            ab0.a r4 = ab0.a.ALREADY_PREGNANT
            goto L53
        L52:
            r4 = r5
        L53:
            r7 = 1
            if (r3 == 0) goto L5e
            if (r4 != 0) goto L5a
            r8 = r7
            goto L5b
        L5a:
            r8 = r6
        L5b:
            if (r8 == 0) goto L5e
            goto L5f
        L5e:
            r3 = r5
        L5f:
            if (r4 != 0) goto L62
            r6 = r7
        L62:
            r10 = 113(0x71, float:1.58E-43)
            r11 = 0
            r5 = r4
            r4 = r3
            r3 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            ab0.i r2 = ab0.BabyClubJoinState.b(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = r0.d(r1, r2)
            if (r1 == 0) goto L6
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ab0.n.J(java.lang.String):void");
    }

    public final p0<BabyClubJoinState> K() {
        return this.babyClubJoinState;
    }

    public final p0<BabyClubState> L() {
        return this.babyClubState;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final d1 getEditBornChildFormUseCase() {
        return this.editBornChildFormUseCase;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final a1 getEditChildFormStepUseCase() {
        return this.editChildFormStepUseCase;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final a1 getEditExpectedChildFormStepUseCase() {
        return this.editExpectedChildFormStepUseCase;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final a1 getJoinBabyClubFormStepUseCase() {
        return this.joinBabyClubFormStepUseCase;
    }

    public final void T() {
        BabyClubJoinState value;
        BabyClubJoinState babyClubJoinState;
        ab0.j jVar;
        b0<BabyClubJoinState> b0Var = this._babyClubJoinState;
        do {
            value = b0Var.getValue();
            babyClubJoinState = value;
            int i11 = c.f1427a[babyClubJoinState.getStep().ordinal()];
            jVar = i11 != 1 ? (i11 == 2 || i11 == 3) ? ab0.j.ACTIVATED_GIFT : ab0.j.BIRTH_DATE : ab0.j.ACTIVATED_NO_GIFT;
        } while (!b0Var.d(value, BabyClubJoinState.b(babyClubJoinState, jVar, null, null, false, null, false, false, R.styleable.AppCompatTheme_windowNoTitle, null)));
        if (this.babyClubState.getValue().getChildrenCount() == 0) {
            e90.a.f25306a.a(new i80.a("form_page"));
        }
    }

    public final void U(Child child) {
        s.i(child, "child");
        a1.s(this.editChildFormStepUseCase, ((KVApp) t()).getFormManager().getFormById(da0.g.OVO_EDIT_CHILD.getFormID()), r0.w(ab0.l.b(child, f1411x)), false, null, 12, null);
    }

    public final void V(BabyClubState.Pregnancy pregnancy) {
        s.i(pregnancy, "pregnancy");
        Map mapF = r0.f(z.a("dateOfBirth", pregnancy.getDate().toString()));
        a1.s(this.editExpectedChildFormStepUseCase, ((KVApp) t()).getFormManager().getFormById(da0.g.OVO_EDIT_EXPECTED_CHILD.getFormID()), r0.w(mapF), false, null, 12, null);
        if (pregnancy.getShouldCheckBirth()) {
            d1.n(this.editBornChildFormUseCase, ((KVApp) t()).getFormManager().getFormById(da0.g.OVO_EDIT_BORN_CHILD.getFormID()), u.q(mapF, r0.i()), null, 4, null);
        }
    }

    public final void W() {
        BabyClubState value;
        b0<BabyClubState> b0Var = this._babyClubState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, BabyClubState.b(value, false, null, null, null, null, null, true, 63, null)));
        f70.k.d(e1.a(this), f70.e1.b(), null, new f(null), 2, null);
    }

    public final void X() {
        BabyClubState value;
        f70.k.d(e1.a(this), f70.e1.b(), null, new g(null), 2, null);
        b0<BabyClubState> b0Var = this._babyClubState;
        do {
            value = b0Var.getValue();
        } while (!b0Var.d(value, BabyClubState.b(value, false, null, null, null, null, null, false, 7, null)));
    }

    public final void Y(Child child) {
        s.i(child, "child");
        f70.k.d(e1.a(this), f70.e1.b(), null, new h(child, null), 2, null);
    }

    public final void Z() {
        f70.k.d(e1.a(this), f70.e1.b(), null, new i(null), 2, null);
    }

    public final void a0() {
        this._babyClubJoinState.setValue(new BabyClubJoinState(null, null, null, false, null, false, false, 127, null));
    }

    public final void b0() {
        BabyClubJoinState value;
        BabyClubJoinState babyClubJoinStateB;
        b0<BabyClubJoinState> b0Var = this._babyClubJoinState;
        do {
            value = b0Var.getValue();
            BabyClubJoinState babyClubJoinState = value;
            LocalDate localDateNow = LocalDate.now();
            LocalDate babyBirthDate = babyClubJoinState.getBabyBirthDate();
            if (babyBirthDate == null) {
                return;
            }
            babyClubJoinStateB = BabyClubJoinState.b(babyClubJoinState, babyBirthDate.isBefore(localDateNow) ? babyBirthDate.isAfter(localDateNow.minusYears(1L)) ? ab0.j.BABY_WITH_GIFT : ab0.j.BABY_NO_GIFT : babyBirthDate.isBefore(localDateNow.plusMonths(8L)) ? ab0.j.BABY_PREGNANCY : ab0.j.BIRTH_DATE, babyBirthDate, null, false, null, false, false, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
            S(babyClubJoinStateB);
        } while (!b0Var.d(value, babyClubJoinStateB));
    }

    public final void c0() {
        f70.k.d(e1.a(this), f70.e1.b(), null, new j(null), 2, null);
    }

    public final void d0(Child child) {
        s.i(child, "child");
        f70.k.d(e1.a(this), f70.e1.b(), null, new k(child, null), 2, null);
    }

    public final void e0() {
        f70.k.d(e1.a(this), f70.e1.b(), null, new l(null), 2, null);
    }
}
