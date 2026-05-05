package wc;

import androidx.view.LifecycleOwner;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.ACHDirectDebitPaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.cse.EncryptionException;
import com.adyen.checkout.ui.core.internal.data.model.AddressItem;
import com.adyen.threeds2.R;
import f70.k;
import f70.o0;
import i70.h;
import i70.i;
import i70.l0;
import i70.p0;
import i70.r0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.m;
import l30.n;
import mf.d;
import of.AddressInputModel;
import ol.b0;
import ol.j;
import ol.u;
import ol.v;
import ol.w;
import pl.AddressListItem;
import pl.AddressOutputData;
import pl.g;
import sf.b;
import tc.ACHDirectDebitComponentState;
import x60.r;
import xc.ACHDirectDebitComponentParams;
import xc.ACHDirectDebitInputData;
import xc.ACHDirectDebitOutputData;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultACHDirectDebitDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u009c\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0001JBe\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u000e\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010(\u001a\u00020'2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010 J\u000f\u0010+\u001a\u00020\u001eH\u0002¢\u0006\u0004\b+\u0010\"J\u000f\u0010,\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010\"J/\u0010-\u001a\u00020\u001e2\u000e\b\u0002\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\u001e2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u001eH\u0002¢\u0006\u0004\b3\u0010\"J\u0017\u00105\u001a\u00020\u001e2\u0006\u00104\u001a\u00020'H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u000f2\b\b\u0002\u00104\u001a\u00020'H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010<\u001a\u00020;2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020;H\u0002¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000f0@H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\bC\u0010 J#\u0010G\u001a\u00020\u001e2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u001e0DH\u0016¢\u0006\u0004\bG\u0010HJ#\u0010J\u001a\u00020\u001e2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020I\u0012\u0004\u0012\u00020\u001e0DH\u0016¢\u0006\u0004\bJ\u0010HJ9\u0010O\u001a\u00020\u001e2\u0006\u0010L\u001a\u00020K2\u0006\u0010\u001d\u001a\u00020\u001c2\u0018\u0010N\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0M\u0012\u0004\u0012\u00020\u001e0DH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u001eH\u0016¢\u0006\u0004\bQ\u0010\"J\u000f\u0010R\u001a\u00020\u001eH\u0016¢\u0006\u0004\bR\u0010\"J\u000f\u0010S\u001a\u00020\u001eH\u0016¢\u0006\u0004\bS\u0010\"J\u000f\u0010T\u001a\u00020;H\u0016¢\u0006\u0004\bT\u0010?J\u000f\u0010U\u001a\u00020;H\u0016¢\u0006\u0004\bU\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010_R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001a\u0010\u0014\u001a\u00020\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010\u0017\u001a\n\u0018\u00010\u0015j\u0004\u0018\u0001`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020'0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010nR \u0010r\u001a\b\u0012\u0004\u0012\u00020'0@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\bY\u0010BR!\u0010w\u001a\b\u0012\u0004\u0012\u00020s0@8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010BR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020y0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010zR \u0010~\u001a\b\u0012\u0004\u0012\u00020y0@8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b|\u0010q\u001a\u0004\b}\u0010BR\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u000f0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010nR\"\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0@8\u0016X\u0096\u0004¢\u0006\r\n\u0004\bO\u0010q\u001a\u0005\b\u0080\u0001\u0010BR\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bG\u0010\u0085\u0001R\u001f\u0010\u0089\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u00010m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010nR%\u0010\u008b\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u00010@8\u0016X\u0096\u0004¢\u0006\r\n\u0005\b\u008a\u0001\u0010q\u001a\u0004\bj\u0010BR#\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0@8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010q\u001a\u0005\b\u008d\u0001\u0010BR$\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010@8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010q\u001a\u0005\b\u0091\u0001\u0010BR$\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0093\u00010@8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010q\u001a\u0005\b\u0082\u0001\u0010BR\u0016\u0010\u001d\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0015\u00104\u001a\u00020'8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bW\u0010\u0098\u0001R\u0017\u0010\u009b\u0001\u001a\u00020s8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009d\u0001"}, d2 = {"Lwc/d;", "Lwc/b;", "Lol/g;", "Lol/b0;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lff/b;", "analyticsManager", "Lkf/f;", "publicKeyRepository", "Lnl/a;", "addressRepository", "Lol/w;", "Ltc/c;", "submitHandler", "Lbg/c;", "genericEncryptor", "Lxc/a;", "componentParams", "Lcom/adyen/checkout/components/core/OrderRequest;", "Lcom/adyen/checkout/components/core/Order;", "order", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lff/b;Lkf/f;Lnl/a;Lol/w;Lbg/c;Lxc/a;Lcom/adyen/checkout/components/core/OrderRequest;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "n0", "(Lf70/o0;)V", "p0", "()V", "", "Lpl/b;", "countryOptions", "stateOptions", "Lxc/d;", "f0", "(Ljava/util/List;Ljava/util/List;)Lxc/d;", "h0", "u0", "v0", "x0", "(Ljava/util/List;Ljava/util/List;)V", "", "countryCode", "s0", "(Ljava/lang/String;)V", "r0", "outputData", "w0", "(Lxc/d;)V", "d0", "(Lxc/d;)Ltc/c;", "Lol/b;", "addressFormUIState", "", "o0", "(Lol/b;)Z", "t0", "()Z", "Li70/g;", "m0", "()Li70/g;", "q", "Lkotlin/Function1;", "Lof/a;", "update", "y", "(Lz30/l;)V", "Lxc/c;", "a", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "q0", "f", "l", "o", "T", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/PaymentMethod;", "c", "Lff/b;", "d", "Lkf/f;", "e", "Lnl/a;", "Lol/w;", "g", "Lbg/c;", "h", "Lxc/a;", "i0", "()Lxc/a;", "i", "Lcom/adyen/checkout/components/core/OrderRequest;", "j", "Lmf/d;", "k", "Lxc/c;", "inputData", "Li70/b0;", "Li70/b0;", "_outputDataFlow", "m", "Li70/g;", "outputDataFlow", "Lpl/f;", "n", "Ll30/m;", "b0", "addressOutputDataFlow", "Lh70/g;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "Lh70/g;", "exceptionChannel", "p", "w", "exceptionFlow", "_componentStateFlow", "j0", "componentStateFlow", "x", "Ljava/lang/String;", "publicKey", "Lf70/o0;", "_coroutineScope", "Lol/j;", "A", "_viewFlow", "B", "viewFlow", "C", "l0", "submitFlow", "Lol/v;", m20.a.f49006c, "z", "uiStateFlow", "Lol/u;", "E", "uiEventFlow", "k0", "()Lf70/o0;", "()Lxc/d;", "J", "()Lpl/f;", "addressOutputData", "F", "ach_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements wc.b, ol.g, b0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.b0<j> _viewFlow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final i70.g<ACHDirectDebitComponentState> submitFlow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final i70.g<v> uiStateFlow;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final i70.g<u> uiEventFlow;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ef.v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final kf.f publicKeyRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final nl.a addressRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final w<ACHDirectDebitComponentState> submitHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final bg.c genericEncryptor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ACHDirectDebitComponentParams componentParams;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ACHDirectDebitInputData inputData;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<ACHDirectDebitOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ACHDirectDebitOutputData> outputDataFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final m addressOutputDataFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.b0<ACHDirectDebitComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ACHDirectDebitComponentState> componentStateFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String publicKey;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: compiled from: DefaultACHDirectDebitDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Li70/p0;", "Lpl/f;", "a", "()Li70/p0;"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<p0<? extends AddressOutputData>> {

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Li70/g;", "Li70/h;", "collector", "Ll30/j0;", "collect", "(Li70/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class a implements i70.g<AddressOutputData> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i70.g f83891a;

            /* JADX INFO: renamed from: wc.d$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
            public static final class C1244a<T> implements h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ h f83892a;

                /* JADX INFO: renamed from: wc.d$b$a$a$a, reason: collision with other inner class name */
                @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ach.internal.ui.DefaultACHDirectDebitDelegate$addressOutputDataFlow$2$invoke$$inlined$map$1$2", f = "DefaultACHDirectDebitDelegate.kt", l = {50}, m = "emit")
                @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
                public static final class C1245a extends kotlin.coroutines.jvm.internal.d {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f83893a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f83894b;

                    public C1245a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.a
                    public final Object invokeSuspend(Object obj) {
                        this.f83893a = obj;
                        this.f83894b |= Integer.MIN_VALUE;
                        return C1244a.this.emit(null, this);
                    }
                }

                public C1244a(h hVar) {
                    this.f83892a = hVar;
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
                        boolean r0 = r6 instanceof wc.d.b.a.C1244a.C1245a
                        if (r0 == 0) goto L13
                        r0 = r6
                        wc.d$b$a$a$a r0 = (wc.d.b.a.C1244a.C1245a) r0
                        int r1 = r0.f83894b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f83894b = r1
                        goto L18
                    L13:
                        wc.d$b$a$a$a r0 = new wc.d$b$a$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f83893a
                        java.lang.Object r1 = q30.b.f()
                        int r2 = r0.f83894b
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
                        i70.h r6 = r4.f83892a
                        xc.d r5 = (xc.ACHDirectDebitOutputData) r5
                        pl.f r5 = r5.getAddressState()
                        r0.f83894b = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L45
                        return r1
                    L45:
                        l30.j0 r5 = l30.j0.f45804a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: wc.d.b.a.C1244a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(i70.g gVar) {
                this.f83891a = gVar;
            }

            @Override // i70.g
            public Object collect(h<? super AddressOutputData> hVar, Continuation continuation) {
                Object objCollect = this.f83891a.collect(new C1244a(hVar), continuation);
                return objCollect == q30.b.f() ? objCollect : j0.f45804a;
            }
        }

        b() {
            super(0);
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p0<AddressOutputData> invoke() {
            return i.V(new a(d.this.c()), d.this.k0(), l0.INSTANCE.d(), d.this.b().getAddressState());
        }
    }

    /* JADX INFO: compiled from: DefaultACHDirectDebitDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ach.internal.ui.DefaultACHDirectDebitDelegate$fetchPublicKey$2", f = "DefaultACHDirectDebitDelegate.kt", l = {195}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f83897b;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            c cVar = d.this.new c(continuation);
            cVar.f83897b = obj;
            return cVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f83896a;
            if (i11 == 0) {
                l30.v.b(obj);
                o0 o0Var2 = (o0) this.f83897b;
                kf.f fVar = d.this.publicKeyRepository;
                Environment environment = d.this.getComponentParams().getEnvironment();
                String clientKey = d.this.getComponentParams().getClientKey();
                this.f83897b = o0Var2;
                this.f83896a = 1;
                Object objA = fVar.a(environment, clientKey, this);
                if (objA == objF) {
                    return objF;
                }
                o0Var = o0Var2;
                value = objA;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o0Var = (o0) this.f83897b;
                l30.v.b(obj);
                value = ((l30.u) obj).getValue();
            }
            d dVar = d.this;
            Throwable thE = l30.u.e(value);
            if (thE == null) {
                String str = (String) value;
                sf.a aVar = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = o0Var.getClass().getName();
                    s.f(name);
                    String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = r.I0(strC1, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name, "Public key fetched", null);
                }
                dVar.publicKey = str;
                dVar.w0(dVar.b());
            } else {
                sf.a aVar2 = sf.a.ERROR;
                b.Companion companion2 = sf.b.INSTANCE;
                if (companion2.a().b(aVar2)) {
                    String name2 = o0Var.getClass().getName();
                    s.f(name2);
                    String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = r.I0(strC12, "Kt");
                    }
                    companion2.a().a(aVar2, "CO." + name2, "Unable to fetch public key", null);
                }
                ff.j jVar = ff.j.f30326a;
                String type = dVar.paymentMethod.getType();
                if (type == null) {
                    type = "";
                }
                dVar.analyticsManager.b(ff.j.f(jVar, type, ff.i.API_PUBLIC_KEY, null, null, 12, null));
                dVar.exceptionChannel.a(new ComponentException("Unable to fetch publicKey.", thE));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: wc.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultACHDirectDebitDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ach.internal.ui.DefaultACHDirectDebitDelegate$getTrackedSubmitFlow$1", f = "DefaultACHDirectDebitDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ltc/c;", "it", "Ll30/j0;", "<anonymous>", "(Ltc/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class C1246d extends kotlin.coroutines.jvm.internal.m implements p<ACHDirectDebitComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83899a;

        C1246d(Continuation<? super C1246d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ACHDirectDebitComponentState aCHDirectDebitComponentState, Continuation<? super j0> continuation) {
            return ((C1246d) create(aCHDirectDebitComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return d.this.new C1246d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f83899a != 0) {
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

    /* JADX INFO: compiled from: DefaultACHDirectDebitDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ach.internal.ui.DefaultACHDirectDebitDelegate$subscribeToCountryList$1", f = "DefaultACHDirectDebitDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "countries", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements p<List<? extends AddressItem>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f83902b;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<AddressItem> list, Continuation<? super j0> continuation) {
            return ((e) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = d.this.new e(continuation);
            eVar.f83902b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object next;
            q30.b.f();
            if (this.f83901a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<AddressItem> list = (List) this.f83902b;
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
                bVarA.a(aVar, "CO." + name, "New countries emitted - countries: " + list.size(), null);
            }
            List<AddressListItem> listB = rl.a.f65948a.b(d.this.getComponentParams().getShopperLocale(), d.this.getComponentParams().getAddressParams(), list);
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
                d dVar2 = d.this;
                dVar2.inputData.getAddress().o(addressListItem.getCode());
                dVar2.inputData.getAddress().p(addressListItem.getName());
                dVar2.s0(addressListItem.getCode());
            }
            d.y0(d.this, listB, null, 2, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultACHDirectDebitDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.ach.internal.ui.DefaultACHDirectDebitDelegate$subscribeToStatesList$1", f = "DefaultACHDirectDebitDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Lcom/adyen/checkout/ui/core/internal/data/model/AddressItem;", "states", "Ll30/j0;", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements p<List<? extends AddressItem>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f83904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f83905b;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(List<AddressItem> list, Continuation<? super j0> continuation) {
            return ((f) create(list, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            f fVar = d.this.new f(continuation);
            fVar.f83905b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f83904a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            List<AddressItem> list = (List) this.f83905b;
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
            d.y0(d.this, null, rl.a.f65948a.c(list), 1, null);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultACHDirectDebitDelegate.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lxc/c;", "Ll30/j0;", "a", "(Lxc/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class g extends kotlin.jvm.internal.u implements l<ACHDirectDebitInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<AddressInputModel, j0> f83907b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        g(l<? super AddressInputModel, j0> lVar) {
            super(1);
            this.f83907b = lVar;
        }

        public final void a(ACHDirectDebitInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            this.f83907b.invoke(updateInputData.getAddress());
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(ACHDirectDebitInputData aCHDirectDebitInputData) {
            a(aCHDirectDebitInputData);
            return j0.f45804a;
        }
    }

    public d(ef.v observerRepository, PaymentMethod paymentMethod, ff.b analyticsManager, kf.f publicKeyRepository, nl.a addressRepository, w<ACHDirectDebitComponentState> submitHandler, bg.c genericEncryptor, ACHDirectDebitComponentParams componentParams, OrderRequest orderRequest, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(analyticsManager, "analyticsManager");
        s.i(publicKeyRepository, "publicKeyRepository");
        s.i(addressRepository, "addressRepository");
        s.i(submitHandler, "submitHandler");
        s.i(genericEncryptor, "genericEncryptor");
        s.i(componentParams, "componentParams");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.analyticsManager = analyticsManager;
        this.publicKeyRepository = publicKeyRepository;
        this.addressRepository = addressRepository;
        this.submitHandler = submitHandler;
        this.genericEncryptor = genericEncryptor;
        this.componentParams = componentParams;
        this.order = orderRequest;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new ACHDirectDebitInputData(null, null, null, null, false, 31, null);
        i70.b0<ACHDirectDebitOutputData> b0VarA = r0.a(g0(this, null, null, 3, null));
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        this.addressOutputDataFlow = n.b(new b());
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i.S(gVarA);
        i70.b0<ACHDirectDebitComponentState> b0VarA2 = r0.a(e0(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        i70.b0<j> b0VarA3 = r0.a(a.f83866a);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = m0();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final ACHDirectDebitComponentState d0(ACHDirectDebitOutputData outputData) {
        String str = this.publicKey;
        if (!outputData.h() || str == null) {
            return new ACHDirectDebitComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), outputData.h(), str != null);
        }
        try {
            PaymentComponentData paymentComponentData = new PaymentComponentData(new ACHDirectDebitPaymentMethod(ACHDirectDebitPaymentMethod.PAYMENT_METHOD_TYPE, this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null), this.genericEncryptor.a("bankAccountNumber", outputData.c().b(), str), this.genericEncryptor.a("bankLocationId", outputData.d().b(), str), outputData.e().b(), null, 64, null), this.order, getComponentParams().getAmount(), t0() ? Boolean.valueOf(outputData.getShouldStorePaymentMethod()) : null, null, null, null, null, null, null, null, null, null, null, 16368, null);
            if (o0(outputData.getAddressUIState())) {
                paymentComponentData.setBillingAddress(rl.a.f65948a.e(outputData.getAddressState(), outputData.getAddressUIState()));
            }
            return new ACHDirectDebitComponentState(paymentComponentData, true, true);
        } catch (EncryptionException e11) {
            ff.j jVar = ff.j.f30326a;
            String type = this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            this.analyticsManager.b(ff.j.f(jVar, type, ff.i.ENCRYPTION, null, null, 12, null));
            this.exceptionChannel.a(e11);
            return new ACHDirectDebitComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), false, true);
        }
    }

    static /* synthetic */ ACHDirectDebitComponentState e0(d dVar, ACHDirectDebitOutputData aCHDirectDebitOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            aCHDirectDebitOutputData = dVar.b();
        }
        return dVar.d0(aCHDirectDebitOutputData);
    }

    private final ACHDirectDebitOutputData f0(List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        rl.a aVar = rl.a.f65948a;
        List<AddressListItem> listH = aVar.h(countryOptions, this.inputData.getAddress().getCountry());
        List<AddressListItem> listH2 = aVar.h(stateOptions, this.inputData.getAddress().getStateOrProvince());
        ol.b bVarA = ol.b.INSTANCE.a(getComponentParams().getAddressParams());
        zc.a aVar2 = zc.a.f92951a;
        return new ACHDirectDebitOutputData(aVar2.a(this.inputData.getBankAccountNumber()), aVar2.b(this.inputData.getBankLocationId()), aVar2.c(this.inputData.getOwnerName()), rl.b.f65950a.c(this.inputData.getAddress(), bVarA, listH, listH2, false), bVarA, this.inputData.getIsStorePaymentMethodSwitchChecked(), t0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ ACHDirectDebitOutputData g0(d dVar, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = kotlin.collections.u.n();
        }
        if ((i11 & 2) != 0) {
            list2 = kotlin.collections.u.n();
        }
        return dVar.f0(list, list2);
    }

    private final void h0(o0 coroutineScope) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "fetchPublicKey", null);
        }
        k.d(coroutineScope, null, null, new c(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o0 k0() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final i70.g<ACHDirectDebitComponentState> m0() {
        return i.P(this.submitHandler.d(), new C1246d(null));
    }

    private final void n0(o0 coroutineScope) {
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

    private final boolean o0(ol.b addressFormUIState) {
        return rl.a.f65948a.d(addressFormUIState);
    }

    private final void p0() {
        ACHDirectDebitOutputData aCHDirectDebitOutputDataF0 = f0(b().getAddressState().e(), b().getAddressState().h());
        this._outputDataFlow.a(aCHDirectDebitOutputDataF0);
        w0(aCHDirectDebitOutputDataF0);
        s0(this.inputData.getAddress().getCountry());
    }

    private final void r0() {
        this.addressRepository.a(getComponentParams().getShopperLocale(), k0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(String countryCode) {
        this.addressRepository.d(getComponentParams().getShopperLocale(), countryCode, k0());
    }

    private final boolean t0() {
        return getComponentParams().getIsStorePaymentFieldVisible();
    }

    private final void u0() {
        i.K(i.P(i.q(this.addressRepository.b()), new e(null)), k0());
    }

    private final void v0() {
        i.K(i.P(i.q(this.addressRepository.c()), new f(null)), k0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w0(ACHDirectDebitOutputData outputData) {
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
        this._componentStateFlow.a(d0(outputData));
    }

    private final void x0(List<AddressListItem> countryOptions, List<AddressListItem> stateOptions) {
        ACHDirectDebitOutputData aCHDirectDebitOutputDataF0 = f0(countryOptions, stateOptions);
        this._outputDataFlow.a(aCHDirectDebitOutputDataF0);
        w0(aCHDirectDebitOutputDataF0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void y0(d dVar, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = dVar.b().getAddressState().e();
        }
        if ((i11 & 2) != 0) {
            list2 = dVar.b().getAddressState().h();
        }
        dVar.x0(list, list2);
    }

    @Override // ol.a
    public AddressOutputData J() {
        return b().getAddressState();
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // wc.b
    public void a(l<? super ACHDirectDebitInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        p0();
    }

    @Override // wc.b
    public ACHDirectDebitOutputData b() {
        return this._outputDataFlow.getValue();
    }

    @Override // ol.a
    public i70.g<AddressOutputData> b0() {
        return (i70.g) this.addressOutputDataFlow.getValue();
    }

    @Override // wc.b
    public i70.g<ACHDirectDebitOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // nf.b
    public void f() {
        q0();
        this._coroutineScope = null;
        this.analyticsManager.c(this);
    }

    @Override // nf.b
    /* JADX INFO: renamed from: i0, reason: from getter */
    public ACHDirectDebitComponentParams getComponentParams() {
        return this.componentParams;
    }

    public i70.g<ACHDirectDebitComponentState> j0() {
        return this.componentStateFlow;
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    public i70.g<ACHDirectDebitComponentState> l0() {
        return this.submitFlow;
    }

    @Override // ol.g
    public boolean o() {
        return this._viewFlow.getValue() instanceof ol.f;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        this.submitHandler.g(coroutineScope, j0());
        n0(coroutineScope);
        h0(coroutineScope);
        if (getComponentParams().getAddressParams() instanceof g.FullAddress) {
            v0();
            u0();
            r0();
        }
    }

    public void q0() {
        this.observerRepository.b();
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<ACHDirectDebitComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(j0(), w(), l0(), lifecycleOwner, coroutineScope, callback);
    }

    public i70.g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ol.b0
    public i70.g<u> x() {
        return this.uiEventFlow;
    }

    @Override // ol.a
    public void y(l<? super AddressInputModel, j0> update) {
        s.i(update, "update");
        a(new g(update));
    }

    @Override // ol.b0
    public i70.g<v> z() {
        return this.uiStateFlow;
    }
}
