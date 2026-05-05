package na0;

import android.content.Context;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.user.CrmInformation;
import com.ovolab.asw.consumer2.network.model.user.CrmSegment;
import com.ovolab.asw.consumer2.network.model.user.User;
import com.ovolab.asw.consumer2.network.network.controller.UserController;
import com.ovolab.aswgandalf.model.GandalfComponent;
import com.ovolab.aswgandalf.repository.CachePolicy;
import com.ovolab.aswgandalf.repository.model.ResponseStatus;
import f70.e1;
import f70.l0;
import f70.o0;
import f70.w2;
import i70.p0;
import i70.r0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: BaseGandalfRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00112\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0014\u00108\u001a\u0002058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lna0/a;", "", "Landroid/content/Context;", "context", "Lcom/ovolab/aswgandalf/repository/e;", "gandalfRepository", "<init>", "(Landroid/content/Context;Lcom/ovolab/aswgandalf/repository/e;)V", "", "url", "Lcom/ovolab/aswgandalf/repository/b;", "cachePolicy", "Ll30/j0;", "i", "(Ljava/lang/String;Lcom/ovolab/aswgandalf/repository/b;)V", "Lcom/ovolab/asw/consumer2/network/model/user/User;", "user", "", "h", "(Lcom/ovolab/asw/consumer2/network/model/user/User;)Ljava/util/List;", "", "forceUpdate", "j", "(ZLjava/lang/String;)V", "m", "()V", "e", "(Landroid/content/Context;)Ljava/lang/String;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "components", "l", "(Ljava/util/List;)Ljava/util/List;", "a", "Landroid/content/Context;", "b", "Lcom/ovolab/aswgandalf/repository/e;", "Lf70/a0;", "c", "Lf70/a0;", "job", "Lf70/o0;", "d", "Lf70/o0;", "ioScope", "Li70/b0;", "Lna0/q;", "Li70/b0;", "_state", "Li70/p0;", "f", "Li70/p0;", "()Li70/p0;", "state", "Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "g", "()Lcom/ovolab/asw/consumer2/network/network/controller/UserController;", "userController", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final com.ovolab.aswgandalf.repository.e gandalfRepository;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final f70.a0 job;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final o0 ioScope;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<GandalfUIState> _state;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p0<GandalfUIState> state;

    /* JADX INFO: renamed from: na0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseGandalfRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.BaseGandalfRepository$load$2", f = "BaseGandalfRepository.kt", l = {R.styleable.AppCompatTheme_panelMenuListWidth}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class C0784a extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f51563a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f51565c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CachePolicy f51566d;

        /* JADX INFO: renamed from: na0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BaseGandalfRepository.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final /* synthetic */ class C0785a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f51567a;

            static {
                int[] iArr = new int[ResponseStatus.values().length];
                try {
                    iArr[ResponseStatus.CACHED.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ResponseStatus.REMOTE_RESPONSE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ResponseStatus.FAILED_REMOTE_WITH_CACHE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ResponseStatus.FAILED_REMOTE_NO_CACHE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f51567a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0784a(String str, CachePolicy cachePolicy, Continuation<? super C0784a> continuation) {
            super(2, continuation);
            this.f51565c = str;
            this.f51566d = cachePolicy;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0784a(this.f51565c, this.f51566d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((C0784a) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x011e  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 497
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.a.C0784a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: BaseGandalfRepository.kt */
    @kotlin.coroutines.jvm.internal.f(c = "nl.kruidvat.customer.app.network.repository.BaseGandalfRepository$refresh$1", f = "BaseGandalfRepository.kt", l = {R.styleable.AppCompatTheme_listChoiceIndicatorSingleAnimated}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {2, 2, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super l30.j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f51568a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<l30.j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new b(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super l30.j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(l30.j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b bVar;
            Object objF = q30.b.f();
            int i11 = this.f51568a;
            if (i11 == 0) {
                l30.v.b(obj);
                UserController userControllerG = a.this.g();
                this.f51568a = 1;
                bVar = this;
                if (UserController.getUser$default(userControllerG, null, null, null, bVar, 7, null) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                bVar = this;
            }
            String url = ((GandalfUIState) a.this._state.getValue()).getUrl();
            if (url != null) {
                a.this.j(true, url);
            }
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"na0/a$c", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends p30.a implements f70.l0 {
        public c(l0.Companion companion) {
            super(companion);
        }

        @Override // f70.l0
        public void handleException(p30.h context, Throwable exception) {
            lk0.a.INSTANCE.c(exception);
            ou.h.a(com.google.firebase.c.f18974a).e(exception);
        }
    }

    public a(Context context, com.ovolab.aswgandalf.repository.e gandalfRepository) {
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(gandalfRepository, "gandalfRepository");
        this.context = context;
        this.gandalfRepository = gandalfRepository;
        f70.a0 a0VarB = w2.b(null, 1, null);
        this.job = a0VarB;
        this.ioScope = f70.p0.a(e1.a().plus(a0VarB).plus(new c(f70.l0.INSTANCE)));
        i70.b0<GandalfUIState> b0VarA = r0.a(new GandalfUIState(false, null, null, null, null, 0L, 63, null));
        this._state = b0VarA;
        this.state = i70.i.b(b0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserController g() {
        return KVApp.INSTANCE.getApis().getUserController();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> h(User user) {
        CrmInformation crmInformation;
        List<CrmSegment> crmSegments = (user == null || (crmInformation = user.getCrmInformation()) == null) ? null : crmInformation.getCrmSegments();
        if (crmSegments == null) {
            return kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = crmSegments.iterator();
        while (it.hasNext()) {
            String code = ((CrmSegment) it.next()).getCode();
            if (code != null) {
                arrayList.add(code);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    private final void i(String url, CachePolicy cachePolicy) {
        f70.k.d(this.ioScope, null, null, new C0784a(url, cachePolicy, null), 3, null);
    }

    public static /* synthetic */ void k(a aVar, boolean z11, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        aVar.j(z11, str);
    }

    public abstract String e(Context context);

    public final p0<GandalfUIState> f() {
        return this.state;
    }

    public final void j(boolean forceUpdate, String url) {
        if (url == null) {
            url = e(this.context);
        }
        if (url != null) {
            i(url, new CachePolicy(forceUpdate ? CachePolicy.a.REFRESH : CachePolicy.a.CACHED, 0L, 2, null));
        }
    }

    public final void m() {
        f70.k.d(this.ioScope, null, null, new b(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<GandalfComponent> l(List<? extends GandalfComponent> components) {
        return components;
    }
}
