package je;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.ShopperName;
import com.adyen.checkout.components.core.paymentmethod.GenericPaymentMethod;
import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.v;
import f70.o0;
import ge.BoletoComponentState;
import i70.b0;
import i70.g;
import i70.h;
import i70.l0;
import i70.p0;
import i70.r0;
import java.util.Iterator;
import java.util.List;
import ke.BoletoComponentParams;
import ke.BoletoInputData;
import ke.BoletoOutputData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import mf.d;
import of.AddressInputModel;
import ol.j;
import ol.u;
import ol.w;
import pl.AddressListItem;
import pl.AddressOutputData;
import pl.g;
import sf.b;
import x60.r;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultBoletoDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u0019\u0010 \u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u001bJ/\u0010'\u001a\u00020\u00172\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b'\u0010(J/\u0010*\u001a\u00020)2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010.J\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020\u00030/H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b2\u0010\u0019J#\u00106\u001a\u00020\u00172\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u001703H\u0016¢\u0006\u0004\b6\u00107J#\u00109\u001a\u00020\u00172\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u001703H\u0016¢\u0006\u0004\b9\u00107J\u0017\u0010:\u001a\u00020\u00172\u0006\u0010,\u001a\u00020)H\u0001¢\u0006\u0004\b:\u0010;J9\u0010@\u001a\u00020\u00172\u0006\u0010=\u001a\u00020<2\u0006\u0010\u0016\u001a\u00020\u00152\u0018\u0010?\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030>\u0012\u0004\u0012\u00020\u001703H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0017H\u0016¢\u0006\u0004\bB\u0010\u001bJ\u000f\u0010C\u001a\u00020\u0017H\u0016¢\u0006\u0004\bC\u0010\u001bJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020DH\u0016¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\u0017H\u0016¢\u0006\u0004\bH\u0010\u001bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010IR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bH\u0010R\u001a\u0004\bS\u0010TR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010[\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020)0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R \u0010b\u001a\b\u0012\u0004\u0012\u00020)0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bL\u00101R!\u0010f\u001a\b\u0012\u0004\u0012\u00020c0/8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bC\u0010d\u001a\u0004\be\u00101R\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00030\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010^R \u0010k\u001a\b\u0012\u0004\u0012\u00020\u00030/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bi\u0010a\u001a\u0004\bj\u00101R\u001c\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010l0\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010^R\"\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010l0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bn\u0010a\u001a\u0004\b`\u00101R \u0010q\u001a\b\u0012\u0004\u0012\u00020\u00030/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u0010a\u001a\u0004\bp\u00101R \u0010t\u001a\b\u0012\u0004\u0012\u00020r0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010a\u001a\u0004\bs\u00101R \u0010w\u001a\b\u0012\u0004\u0012\u00020u0/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bv\u0010a\u001a\u0004\bv\u00101R\u0018\u0010y\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010xR\u0014\u0010\u0016\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0014\u0010,\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010|R\u0014\u0010\u007f\u001a\u00020c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~¨\u0006\u0080\u0001"}, d2 = {"Lje/d;", "Lje/b;", "Lol/w;", "Lge/b;", "submitHandler", "Lff/b;", "analyticsManager", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lke/b;", "componentParams", "Lnl/a;", "addressRepository", "Lmf/d;", "sdkDataProvider", "<init>", "(Lol/w;Lff/b;Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lke/b;Lnl/a;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "i0", "(Lf70/o0;)V", "o0", "()V", "n0", "l0", "", "countryCode", "m0", "(Ljava/lang/String;)V", "j0", "", "Lpl/b;", "countryOptions", "stateOptions", "q0", "(Ljava/util/List;Ljava/util/List;)V", "Lke/e;", "W", "(Ljava/util/List;Ljava/util/List;)Lke/e;", "outputData", i.f21760u, "(Lke/e;)Lge/b;", "Li70/g;", "h0", "()Li70/g;", "q", "Lkotlin/Function1;", "Lof/a;", "update", "y", "(Lz30/l;)V", "Lke/d;", "a", "p0", "(Lke/e;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "k0", "l", "", "o", "()Z", "T", "f", "Lol/w;", "b", "Lff/b;", "c", "Lef/v;", "d", "Lcom/adyen/checkout/components/core/PaymentMethod;", "e", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lke/b;", "d0", "()Lke/b;", "g", "Lnl/a;", "h", "Lmf/d;", "i", "Lke/d;", "inputData", "Li70/b0;", "j", "Li70/b0;", "_outputDataFlow", "k", "Li70/g;", "outputDataFlow", "Lpl/f;", "Ll30/m;", "b0", "addressOutputDataFlow", "m", "_componentStateFlow", "n", "e0", "componentStateFlow", "Lol/j;", "_viewFlow", "p", "viewFlow", "g0", "submitFlow", "Lol/v;", "z", "uiStateFlow", "Lol/u;", "x", "uiEventFlow", "Lf70/o0;", "_coroutineScope", "f0", "()Lf70/o0;", "()Lke/e;", "J", "()Lpl/f;", "addressOutputData", "boleto_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements je.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final w<BoletoComponentState> submitHandler;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final v observerRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final BoletoComponentParams componentParams;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final nl.a addressRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final BoletoInputData inputData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<BoletoOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final g<BoletoOutputData> outputDataFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final m addressOutputDataFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<BoletoComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<BoletoComponentState> componentStateFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<BoletoComponentState> submitFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final g<ol.v> uiStateFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final g<u> uiEventFlow;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: compiled from: DefaultBoletoDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li70/p0;", "Lpl/f;", "a", "()Li70/p0;"}, k = 3, mv = {1, 9, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.a<p0<? extends AddressOutputData>> {

        /* JADX INFO: renamed from: je.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class C0590a implements g<AddressOutputData> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g f41919a;

            /* JADX INFO: renamed from: je.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C0591a<T> implements h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h f41920a;

                /* JADX INFO: renamed from: je.d$a$a$a$a, reason: collision with other inner class name */
                @f(c = "com.adyen.checkout.boleto.internal.ui.DefaultBoletoDelegate$addressOutputDataFlow$2$invoke$$inlined$map$1$2", f = "DefaultBoletoDelegate.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C0592a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f41921a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f41922b;

                    public C0592a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f41921a = obj;
                        this.f41922b |= Integer.MIN_VALUE;
                        return C0591a.this.emit(null, this);
                    }
                }

                public C0591a(h hVar) {
                    this.f41920a = hVar;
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
                        boolean r0 = r6 instanceof je.d.a.C0590a.C0591a.C0592a
                        if (r0 == 0) goto L13
                        r0 = r6
                        je.d$a$a$a$a r0 = (je.d.a.C0590a.C0591a.C0592a) r0
                        int r1 = r0.f41922b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f41922b = r1
                        goto L18
                    L13:
                        je.d$a$a$a$a r0 = new je.d$a$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f41921a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f41922b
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
                        i70.h r6 = r4.f41920a
                        ke.e r5 = (ke.BoletoOutputData) r5
                        pl.f r5 = r5.getAddressState()
                        r0.f41922b = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L45
                        return r1
                    L45:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: je.d.a.C0590a.C0591a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public C0590a(g gVar) {
                this.f41919a = gVar;
            }

            @Override // i70.g
            public Object collect(h<? super AddressOutputData> hVar, Continuation continuation) {
                Object objCollect = this.f41919a.collect(new C0591a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : j0.f45804a;
            }
        }

        a() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p0<AddressOutputData> invoke() {
            return i70.i.V(new C0590a(d.this.c()), d.this.f0(), l0.INSTANCE.d(), d.this.b().getAddressState());
        }
    }

    /* JADX INFO: compiled from: DefaultBoletoDelegate.kt */
    @f(c = "com.adyen.checkout.boleto.internal.ui.DefaultBoletoDelegate$getTrackedSubmitFlow$1", f = "DefaultBoletoDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lge/b;", "it", "Ll30/j0;", "<anonymous>", "(Lge/b;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.coroutines.jvm.internal.m implements p<BoletoComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41924a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(BoletoComponentState boletoComponentState, Continuation<? super j0> continuation) {
            return ((b) create(boletoComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f41924a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = d.this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            d.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultBoletoDelegate.kt */
    @f(c = "com.adyen.checkout.boleto.internal.ui.DefaultBoletoDelegate$subscribeToCountryList$1", f = "DefaultBoletoDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "countries", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<List<? extends AddressItem>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41926a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f41927b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<AddressItem> list, Continuation<? super j0> continuation) {
            return ((c) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = d.this.new c(continuation);
            cVar.f41927b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object next;
            q30.b.f();
            if (this.f41926a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<AddressListItem> listB = rl.a.f65948a.b(d.this.getComponentParams().getShopperLocale(), d.this.getComponentParams().getAddressParams(), (List) this.f41927b);
            Iterator<T> it = listB.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((AddressListItem) next).getSelected()) {
                    break;
                }
            }
            AddressListItem addressListItem = (AddressListItem) next;
            if (addressListItem != null) {
                d dVar = d.this;
                dVar.inputData.getAddress().o(addressListItem.getCode());
                dVar.inputData.getAddress().p(addressListItem.getName());
                dVar.m0(addressListItem.getCode());
            }
            d.r0(d.this, listB, null, 2, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: je.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultBoletoDelegate.kt */
    @f(c = "com.adyen.checkout.boleto.internal.ui.DefaultBoletoDelegate$subscribeToStatesList$1", f = "DefaultBoletoDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "states", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0593d extends kotlin.coroutines.jvm.internal.m implements p<List<? extends AddressItem>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f41930b;

        C0593d(Continuation<? super C0593d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<AddressItem> list, Continuation<? super j0> continuation) {
            return ((C0593d) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0593d c0593d = d.this.new C0593d(continuation);
            c0593d.f41930b = obj;
            return c0593d;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f41929a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<AddressItem> list = (List) this.f41930b;
            d dVar = d.this;
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = dVar.getClass().getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "New states emitted - states: " + list.size(), null);
            }
            d.r0(d.this, null, rl.a.f65948a.c(list), 1, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultBoletoDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lke/d;", "Ll30/j0;", "a", "(Lke/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.jvm.internal.u implements l<BoletoInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<AddressInputModel, j0> f41932b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        e(l<? super AddressInputModel, j0> lVar) {
            super(1);
            this.f41932b = lVar;
        }

        public final void a(BoletoInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            this.f41932b.invoke(updateInputData.getAddress());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(BoletoInputData boletoInputData) {
            a(boletoInputData);
            return j0.f45804a;
        }
    }

    public d(w<BoletoComponentState> submitHandler, ff.b analyticsManager, v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, BoletoComponentParams componentParams, nl.a addressRepository, mf.d sdkDataProvider) {
        s.i(submitHandler, "submitHandler");
        s.i(analyticsManager, "analyticsManager");
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(componentParams, "componentParams");
        s.i(addressRepository, "addressRepository");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.submitHandler = submitHandler;
        this.analyticsManager = analyticsManager;
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.addressRepository = addressRepository;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new BoletoInputData(null, null, null, null, false, null, 63, null);
        b0<BoletoOutputData> b0VarA = r0.a(Y(this, null, null, 3, null));
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        this.addressOutputDataFlow = n.b(new a());
        b0<BoletoComponentState> b0VarA2 = r0.a(S(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(je.a.f41894a);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = h0();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final BoletoComponentState L(BoletoOutputData outputData) {
        PaymentComponentData paymentComponentData = new PaymentComponentData(new GenericPaymentMethod(this.paymentMethod.getType(), this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), null), this.order, getComponentParams().getAmount(), null, null, null, null, new ShopperName(outputData.c().b(), null, outputData.d().b(), null, 10, null), null, null, null, outputData.f().b(), null, null, 14200, null);
        if (outputData.getIsSendEmailSelected()) {
            paymentComponentData.setShopperEmail(outputData.e().b());
        }
        rl.a aVar = rl.a.f65948a;
        if (aVar.d(outputData.getAddressUIState())) {
            paymentComponentData.setBillingAddress(aVar.e(outputData.getAddressState(), outputData.getAddressUIState()));
        }
        return new BoletoComponentState(paymentComponentData, outputData.i(), (outputData.getAddressState().e().isEmpty() || outputData.getAddressState().h().isEmpty()) ? false : true);
    }

    static /* synthetic */ BoletoComponentState S(d dVar, BoletoOutputData boletoOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            boletoOutputData = dVar.b();
        }
        return dVar.L(boletoOutputData);
    }

    private final BoletoOutputData W(List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        rl.a aVar = rl.a.f65948a;
        List<AddressListItem> listH = aVar.h(countryOptions, this.inputData.getAddress().getCountry());
        List<AddressListItem> listH2 = aVar.h(stateOptions, this.inputData.getAddress().getStateOrProvince());
        ol.b bVarA = ol.b.INSTANCE.a(getComponentParams().getAddressParams());
        me.a aVar2 = me.a.f49729a;
        return new BoletoOutputData(aVar2.a(this.inputData.getFirstName()), aVar2.b(this.inputData.getLastName()), rl.l.f66002a.c(this.inputData.getSocialSecurityNumber()), rl.b.f65950a.c(this.inputData.getAddress(), bVarA, listH, listH2, false), bVarA, getComponentParams().getIsEmailVisible(), this.inputData.getIsSendEmailSelected(), aVar2.c(this.inputData.getIsSendEmailSelected(), this.inputData.getShopperEmail()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ BoletoOutputData Y(d dVar, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = kotlin.collections.u.n();
        }
        if ((i11 & 2) != 0) {
            list2 = kotlin.collections.u.n();
        }
        return dVar.W(list, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o0 f0() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final g<BoletoComponentState> h0() {
        return i70.i.P(this.submitHandler.d(), new b(null));
    }

    private final void i0(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initializeAnalytics", null);
        }
        this.analyticsManager.d(this, coroutineScope);
        ff.j jVar = ff.j.f30326a;
        String type = this.paymentMethod.getType();
        if (type == null) {
            type = "";
        }
        this.analyticsManager.b(ff.j.h(jVar, type, null, null, null, 14, null));
    }

    private final void j0() {
        BoletoOutputData boletoOutputDataW = W(b().getAddressState().e(), b().getAddressState().h());
        this._outputDataFlow.a(boletoOutputDataW);
        p0(boletoOutputDataW);
        m0(this.inputData.getAddress().getCountry());
    }

    private final void l0() {
        this.addressRepository.a(getComponentParams().getShopperLocale(), f0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(String countryCode) {
        this.addressRepository.d(getComponentParams().getShopperLocale(), countryCode, f0());
    }

    private final void n0() {
        i70.i.K(i70.i.P(i70.i.q(this.addressRepository.b()), new c(null)), f0());
    }

    private final void o0() {
        i70.i.K(i70.i.P(i70.i.q(this.addressRepository.c()), new C0593d(null)), f0());
    }

    private final void q0(List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        BoletoOutputData boletoOutputDataW = W(countryOptions, stateOptions);
        this._outputDataFlow.a(boletoOutputDataW);
        p0(boletoOutputDataW);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void r0(d dVar, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = dVar.b().getAddressState().e();
        }
        if ((i11 & 2) != 0) {
            list2 = dVar.b().getAddressState().h();
        }
        dVar.q0(list, list2);
    }

    @Override // ol.a
    public AddressOutputData J() {
        return b().getAddressState();
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // je.b
    public void a(l<? super BoletoInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        j0();
    }

    @Override // je.b
    public BoletoOutputData b() {
        return this._outputDataFlow.getValue();
    }

    @Override // ol.a
    public g<AddressOutputData> b0() {
        return (g) this.addressOutputDataFlow.getValue();
    }

    public g<BoletoOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // nf.b
    /* JADX INFO: renamed from: d0, reason: from getter */
    public BoletoComponentParams getComponentParams() {
        return this.componentParams;
    }

    public g<BoletoComponentState> e0() {
        return this.componentStateFlow;
    }

    @Override // nf.b
    public void f() {
        k0();
        this.analyticsManager.c(this);
    }

    public g<BoletoComponentState> g0() {
        return this.submitFlow;
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    public void k0() {
        this.observerRepository.b();
    }

    @Override // ol.g
    public void l() {
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    @Override // ol.g
    public boolean o() {
        return this._viewFlow.getValue() instanceof ol.f;
    }

    public final void p0(BoletoOutputData outputData) {
        s.i(outputData, "outputData");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateComponentState", null);
        }
        this._componentStateFlow.a(L(outputData));
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        this.submitHandler.g(coroutineScope, e0());
        i0(coroutineScope);
        if (getComponentParams().getAddressParams() instanceof g.FullAddress) {
            o0();
            n0();
            l0();
        }
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<BoletoComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(e0(), null, g0(), lifecycleOwner, coroutineScope, callback);
    }

    @Override // ol.b0
    public i70.g<u> x() {
        return this.uiEventFlow;
    }

    @Override // ol.a
    public void y(l<? super AddressInputModel, j0> update) {
        s.i(update, "update");
        a(new e(update));
    }

    @Override // ol.b0
    public i70.g<ol.v> z() {
        return this.uiStateFlow;
    }
}
