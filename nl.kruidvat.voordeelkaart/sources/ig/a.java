package ig;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import df.LookupAddress;
import eg.b;
import f70.b2;
import f70.e2;
import f70.k;
import f70.o0;
import f70.p0;
import h70.g;
import i70.i;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.v;
import ne.BinLookupData;
import sf.b;
import sf.e;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: BaseDropInService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 42\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002+9B\t\b\u0007¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0006J\u0015\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020#¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020&H\u0004¢\u0006\u0004\b'\u0010(J$\u0010+\u001a\u00020\u00142\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00140)H\u0086@¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0014¢\u0006\u0004\b1\u0010\u0006J\u0015\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u001b\u00109\u001a\u00020\u00142\f\u00108\u001a\b\u0012\u0004\u0012\u00020706¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00142\u0006\u0010;\u001a\u000202¢\u0006\u0004\b<\u00105J\u0015\u0010?\u001a\u00020\u00112\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010BR\u001a\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b9\u0010E\u0012\u0004\bF\u0010\u0006R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020&0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020&0K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010PR\u0011\u0010U\u001a\u00020R8F¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, d2 = {"Lig/a;", "Landroid/app/Service;", "Lf70/o0;", "Lig/b;", "Leg/b;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "onUnbind", "(Landroid/content/Intent;)Z", "Ll30/j0;", "onRebind", "(Landroid/content/Intent;)V", "onCreate", "onDestroy", "Lcom/adyen/checkout/dropin/b;", "result", "y", "(Lcom/adyen/checkout/dropin/b;)V", "Lcom/adyen/checkout/dropin/a;", "v", "(Lcom/adyen/checkout/dropin/a;)V", "Lcom/adyen/checkout/dropin/c;", "w", "(Lcom/adyen/checkout/dropin/c;)V", "Lcom/adyen/checkout/dropin/d;", "x", "(Lcom/adyen/checkout/dropin/d;)V", "Leg/c;", "o", "(Leg/c;)V", "Lkotlin/Function1;", "callback", "a", "(Lz30/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "k", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "e", "", "binValue", "f", "(Ljava/lang/String;)V", "", "Lne/b;", "data", "b", "(Ljava/util/List;)V", "query", "l", "Ldf/n;", "lookupAddress", "c", "(Ldf/n;)Z", "Lf70/b2;", "Lf70/b2;", "coroutineJob", "Lig/a$b;", "Lig/a$b;", "getBinder$annotations", "binder", "Lh70/g;", "Lh70/g;", "resultChannel", "Li70/g;", "d", "Li70/g;", "resultFlow", "Landroid/os/Bundle;", "Landroid/os/Bundle;", "additionalData", "Lp30/h;", "getCoroutineContext", "()Lp30/h;", "coroutineContext", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class a extends Service implements o0, ig.b, eg.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final b2 coroutineJob = e2.b(null, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b binder = new b(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final g<eg.c> resultChannel;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i70.g<eg.c> resultFlow;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private Bundle additionalData;

    /* JADX INFO: renamed from: ig.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: BaseDropInService.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lig/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/ServiceConnection;", "connection", "Landroid/content/ComponentName;", "merchantService", "Landroid/os/Bundle;", "additionalData", "", "a", "(Landroid/content/Context;Landroid/content/ServiceConnection;Landroid/content/ComponentName;Landroid/os/Bundle;)Z", "Ll30/j0;", "b", "(Landroid/content/Context;Landroid/content/ServiceConnection;)V", "", "INTENT_EXTRA_ADDITIONAL_DATA", "Ljava/lang/String;", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(Context context, ServiceConnection connection, ComponentName merchantService, Bundle additionalData) {
            s.i(context, "context");
            s.i(connection, "connection");
            s.i(merchantService, "merchantService");
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = Companion.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "bindService - " + kotlin.jvm.internal.o0.c(context.getClass()).u(), null);
            }
            Intent intent = new Intent();
            intent.setComponent(merchantService);
            intent.putExtra("ADDITIONAL_DATA", additionalData);
            return context.bindService(intent, connection, 1);
        }

        public final void b(Context context, ServiceConnection connection) {
            s.i(context, "context");
            s.i(connection, "connection");
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = Companion.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "unbindService - " + kotlin.jvm.internal.o0.c(context.getClass()).u(), null);
            }
            context.unbindService(connection);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: BaseDropInService.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, d2 = {"Lig/a$b;", "Landroid/os/Binder;", "Lig/a;", "service", "<init>", "(Lig/a;)V", "Lig/b;", "a", "()Lig/b;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "serviceRef", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b extends Binder {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final WeakReference<a> serviceRef;

        public b(a service) {
            s.i(service, "service");
            this.serviceRef = new WeakReference<>(service);
        }

        public final ig.b a() {
            return this.serviceRef.get();
        }
    }

    /* JADX INFO: compiled from: BaseDropInService.kt */
    @f(c = "com.adyen.checkout.dropin.internal.service.BaseDropInService$emitResult$1", f = "BaseDropInService.kt", l = {R.styleable.AppCompatTheme_windowFixedWidthMajor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f38402a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ eg.c f38404c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(eg.c cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f38404c = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(this.f38404c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f38402a;
            if (i11 == 0) {
                v.b(obj);
                g gVar = a.this.resultChannel;
                eg.c cVar = this.f38404c;
                this.f38402a = 1;
                if (gVar.j(cVar, this) == objF) {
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

    /* JADX INFO: compiled from: BaseDropInService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Leg/c;", "it", "Ll30/j0;", "c", "(Leg/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
    static final class d<T> implements i70.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l<eg.c, j0> f38405a;

        /* JADX WARN: Multi-variable type inference failed */
        d(l<? super eg.c, j0> lVar) {
            this.f38405a = lVar;
        }

        @Override // i70.h
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object emit(eg.c cVar, Continuation<? super j0> continuation) {
            this.f38405a.invoke(cVar);
            return j0.f45804a;
        }
    }

    public a() {
        g<eg.c> gVarA = pf.c.a();
        this.resultChannel = gVarA;
        this.resultFlow = i.S(gVarA);
    }

    @Override // ig.b
    public final Object a(l<? super eg.c, j0> lVar, Continuation<? super j0> continuation) {
        Object objCollect = this.resultFlow.collect(new d(lVar), continuation);
        return objCollect == q30.b.f() ? objCollect : j0.f45804a;
    }

    @Override // ig.b
    public final void b(List<BinLookupData> data) {
        s.i(data, "data");
        r(data);
    }

    @Override // ig.b
    public final boolean c(LookupAddress lookupAddress) {
        s.i(lookupAddress, "lookupAddress");
        return p(lookupAddress);
    }

    @Override // ig.b
    public final void e() {
        t();
    }

    @Override // ig.b
    public final void f(String binValue) {
        s.i(binValue, "binValue");
        s(binValue);
    }

    @Override // f70.o0
    public final p30.h getCoroutineContext() {
        return e.f69090a.c().plus(this.coroutineJob);
    }

    @Override // ig.b
    public final void k(StoredPaymentMethod storedPaymentMethod) {
        s.i(storedPaymentMethod, "storedPaymentMethod");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "requestRemoveStoredPaymentMethod", null);
        }
        u(storedPaymentMethod);
    }

    @Override // ig.b
    public final void l(String query) {
        s.i(query, "query");
        q(query);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void o(eg.c result) {
        s.i(result, "result");
        k.d(this, null, null, new c(result, null), 3, null);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onBind", null);
        }
        if (intent != null && intent.hasExtra("ADDITIONAL_DATA")) {
            this.additionalData = intent.getBundleExtra("ADDITIONAL_DATA");
        }
        return this.binder;
    }

    @Override // android.app.Service
    public void onCreate() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onCreate", null);
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onDestroy", null);
        }
        p0.e(this, null, 1, null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onRebind", null);
        }
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onUnbind", null);
        }
        return super.onUnbind(intent);
    }

    public boolean p(LookupAddress lookupAddress) {
        return b.a.a(this, lookupAddress);
    }

    public void q(String str) {
        b.a.b(this, str);
    }

    public void r(List<BinLookupData> list) {
        b.a.c(this, list);
    }

    public void s(String str) {
        b.a.d(this, str);
    }

    public void t() {
        b.a.e(this);
    }

    public void u(StoredPaymentMethod storedPaymentMethod) {
        b.a.f(this, storedPaymentMethod);
    }

    public final void v(com.adyen.checkout.dropin.a result) {
        s.i(result, "result");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "dispatching BalanceDropInServiceResult", null);
        }
        o(result);
    }

    public final void w(com.adyen.checkout.dropin.c result) {
        s.i(result, "result");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "dispatching OrderDropInServiceResult", null);
        }
        o(result);
    }

    public final void x(com.adyen.checkout.dropin.d result) {
        s.i(result, "result");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "dispatching RecurringDropInServiceResult", null);
        }
        o(result);
    }

    public final void y(com.adyen.checkout.dropin.b result) {
        s.i(result, "result");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = getClass().getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "dispatching DropInServiceResult", null);
        }
        o(result);
    }
}
