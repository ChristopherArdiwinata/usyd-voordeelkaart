package bh;

import ag.EncryptedCard;
import ag.b;
import androidx.view.LifecycleOwner;
import ch.GiftCardComponentParams;
import ch.GiftCardInputData;
import ch.GiftCardOutputData;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.cse.EncryptionException;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f70.k;
import f70.o0;
import i70.b0;
import i70.g;
import i70.r0;
import kf.f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import mf.d;
import of.FieldState;
import of.t;
import ol.j;
import ol.u;
import ol.v;
import ol.w;
import sf.b;
import x60.r;
import xg.GiftCardComponentState;
import xg.a;
import yf.ExpiryDate;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: DefaultGiftCardDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0088\u00012\u00020\u0001:\u0001EBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020&0(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020&0(2\u0006\u0010+\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010*J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u00020\u00112\b\b\u0002\u00100\u001a\u00020#H\u0002¢\u0006\u0004\b1\u00102J\u0015\u00104\u001a\b\u0012\u0004\u0012\u00020\u001103H\u0002¢\u0006\u0004\b4\u00105J!\u00108\u001a\u0004\u0018\u0001072\u0006\u00100\u001a\u00020#2\u0006\u00106\u001a\u00020&H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b:\u0010\u001fJ9\u0010@\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020;2\u0006\u0010\u001c\u001a\u00020\u001b2\u0018\u0010?\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110>\u0012\u0004\u0012\u00020\u001d0=H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u001dH\u0016¢\u0006\u0004\bB\u0010\"J#\u0010E\u001a\u00020\u001d2\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020\u001d0=H\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020-H\u0016¢\u0006\u0004\bG\u0010/J\u0017\u0010H\u001a\u00020\u001d2\u0006\u00100\u001a\u00020#H\u0001¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u001dH\u0016¢\u0006\u0004\bJ\u0010\"J\u000f\u0010K\u001a\u00020-H\u0016¢\u0006\u0004\bK\u0010/J\u000f\u0010L\u001a\u00020-H\u0016¢\u0006\u0004\bL\u0010/J\u000f\u0010M\u001a\u00020\u001dH\u0016¢\u0006\u0004\bM\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010NR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bM\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010dR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020#0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR \u0010m\u001a\b\u0012\u0004\u0012\u00020#038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u00105R\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00110f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010hR \u0010q\u001a\b\u0012\u0004\u0012\u00020\u0011038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bo\u0010k\u001a\u0004\bp\u00105R\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020s0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010tR \u0010w\u001a\b\u0012\u0004\u0012\u00020s038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b@\u0010k\u001a\u0004\bv\u00105R\u001c\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010x0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010hR\"\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010x038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b{\u0010k\u001a\u0004\bb\u00105R \u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u0011038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b}\u0010k\u001a\u0004\b~\u00105R$\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u0001038\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010k\u001a\u0005\b\u0082\u0001\u00105R\"\u0010\u0085\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u0001038\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010k\u001a\u0004\by\u00105R\u001a\u00106\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0014\u00100\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010%¨\u0006\u0089\u0001"}, d2 = {"Lbh/a;", "Lbh/c;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lff/b;", "analyticsManager", "Lkf/f;", "publicKeyRepository", "Lch/a;", "componentParams", "Lbg/b;", "cardEncryptor", "Lol/w;", "Lxg/d;", "submitHandler", "Lfh/i;", "validator", "Ldh/b;", "protocol", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/PaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lff/b;Lkf/f;Lch/a;Lbg/b;Lol/w;Lfh/i;Ldh/b;Lmf/d;)V", "Lf70/o0;", "coroutineScope", "Ll30/j0;", "h0", "(Lf70/o0;)V", "W", "j0", "()V", "Lch/d;", i.f21760u, "()Lch/d;", "", "pin", "Lof/l;", "e0", "(Ljava/lang/String;)Lof/l;", "expiryDate", "d0", "", "i0", "()Z", "outputData", i.f21753n, "(Lch/d;)Lxg/d;", "Li70/g;", "g0", "()Li70/g;", "publicKey", "Lag/a;", m20.a.f49005b, "(Lch/d;Ljava/lang/String;)Lag/a;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "k0", "Lch/c;", "update", "a", "(Lz30/l;)V", "C", "l0", "(Lch/d;)V", "l", "o", "T", "f", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/PaymentMethod;", "c", "Lcom/adyen/checkout/components/core/OrderRequest;", "d", "Lff/b;", "e", "Lkf/f;", "Lch/a;", "Y", "()Lch/a;", "g", "Lbg/b;", "h", "Lol/w;", "i", "Lfh/i;", "j", "Ldh/b;", "k", "Lmf/d;", "Lch/c;", "inputData", "Li70/b0;", "m", "Li70/b0;", "_outputDataFlow", "n", "Li70/g;", "getOutputDataFlow", "outputDataFlow", "_componentStateFlow", "p", "b0", "componentStateFlow", "Lh70/g;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "Lh70/g;", "exceptionChannel", "w", "exceptionFlow", "Lol/j;", "x", "_viewFlow", "y", "viewFlow", "A", "f0", "submitFlow", "Lol/v;", "B", "z", "uiStateFlow", "Lol/u;", "uiEventFlow", m20.a.f49006c, "Ljava/lang/String;", "E", "giftcard_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements bh.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final g<GiftCardComponentState> submitFlow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final g<v> uiStateFlow;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final g<u> uiEventFlow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private String publicKey;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ef.v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final PaymentMethod paymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f publicKeyRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final GiftCardComponentParams componentParams;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final bg.b cardEncryptor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final w<GiftCardComponentState> submitHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final fh.i validator;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final dh.b protocol;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final GiftCardInputData inputData;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b0<GiftCardOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<GiftCardOutputData> outputDataFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final b0<GiftCardComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final g<GiftCardComponentState> componentStateFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: compiled from: DefaultGiftCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.giftcard.internal.ui.DefaultGiftCardDelegate$fetchPublicKey$2", f = "DefaultGiftCardDelegate.kt", l = {R.styleable.AppCompatTheme_windowFixedWidthMajor}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f10412b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            b bVar = a.this.new b(continuation);
            bVar.f10412b = obj;
            return bVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((b) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            o0 o0Var;
            Object value;
            Object objF = q30.b.f();
            int i11 = this.f10411a;
            if (i11 == 0) {
                l30.v.b(obj);
                o0 o0Var2 = (o0) this.f10412b;
                f fVar = a.this.publicKeyRepository;
                Environment environment = a.this.getComponentParams().getEnvironment();
                String clientKey = a.this.getComponentParams().getClientKey();
                this.f10412b = o0Var2;
                this.f10411a = 1;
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
                o0Var = (o0) this.f10412b;
                l30.v.b(obj);
                value = ((l30.u) obj).getValue();
            }
            a aVar = a.this;
            Throwable thE = l30.u.e(value);
            if (thE == null) {
                String str = (String) value;
                sf.a aVar2 = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar2)) {
                    String name = o0Var.getClass().getName();
                    s.f(name);
                    String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = r.I0(strC1, "Kt");
                    }
                    companion.a().a(aVar2, "CO." + name, "Public key fetched", null);
                }
                aVar.publicKey = str;
                aVar.l0(aVar.b());
            } else {
                sf.a aVar3 = sf.a.ERROR;
                b.Companion companion2 = sf.b.INSTANCE;
                if (companion2.a().b(aVar3)) {
                    String name2 = o0Var.getClass().getName();
                    s.f(name2);
                    String strC12 = r.c1(r.g1(name2, '$', null, 2, null), h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = r.I0(strC12, "Kt");
                    }
                    companion2.a().a(aVar3, "CO." + name2, "Unable to fetch public key", null);
                }
                ff.j jVar = ff.j.f30326a;
                String type = aVar.paymentMethod.getType();
                if (type == null) {
                    type = "";
                }
                aVar.analyticsManager.b(ff.j.f(jVar, type, ff.i.API_PUBLIC_KEY, null, null, 12, null));
                aVar.exceptionChannel.a(new ComponentException("Unable to fetch publicKey.", thE));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultGiftCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.giftcard.internal.ui.DefaultGiftCardDelegate$getTrackedSubmitFlow$1", f = "DefaultGiftCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lxg/d;", "it", "Ll30/j0;", "<anonymous>", "(Lxg/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<GiftCardComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10414a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(GiftCardComponentState giftCardComponentState, Continuation<? super j0> continuation) {
            return ((c) create(giftCardComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f10414a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = a.this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            a.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    public a(ef.v observerRepository, PaymentMethod paymentMethod, OrderRequest orderRequest, ff.b analyticsManager, f publicKeyRepository, GiftCardComponentParams componentParams, bg.b cardEncryptor, w<GiftCardComponentState> submitHandler, fh.i validator, dh.b protocol, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(paymentMethod, "paymentMethod");
        s.i(analyticsManager, "analyticsManager");
        s.i(publicKeyRepository, "publicKeyRepository");
        s.i(componentParams, "componentParams");
        s.i(cardEncryptor, "cardEncryptor");
        s.i(submitHandler, "submitHandler");
        s.i(validator, "validator");
        s.i(protocol, "protocol");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.paymentMethod = paymentMethod;
        this.order = orderRequest;
        this.analyticsManager = analyticsManager;
        this.publicKeyRepository = publicKeyRepository;
        this.componentParams = componentParams;
        this.cardEncryptor = cardEncryptor;
        this.submitHandler = submitHandler;
        this.validator = validator;
        this.protocol = protocol;
        this.sdkDataProvider = sdkDataProvider;
        this.inputData = new GiftCardInputData(null, null, null, 7, null);
        b0<GiftCardOutputData> b0VarA = r0.a(L());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<GiftCardComponentState> b0VarA2 = r0.a(J(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        b0<j> b0VarA3 = r0.a(protocol.b());
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = g0();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final GiftCardComponentState H(GiftCardOutputData outputData) {
        String str = this.publicKey;
        if (str == null) {
            return new GiftCardComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), outputData.d(), false, null, null, a.c.f87381a);
        }
        if (!outputData.d()) {
            return new GiftCardComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), false, true, null, null, a.c.f87381a);
        }
        EncryptedCard encryptedCardS = S(outputData, str);
        if (encryptedCardS == null) {
            return new GiftCardComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), false, true, null, null, a.c.f87381a);
        }
        GiftCardPaymentMethod giftCardPaymentMethodA = this.protocol.a(this.paymentMethod, encryptedCardS, this.analyticsManager.a(), d.a.a(this.sdkDataProvider, null, 1, null));
        return new GiftCardComponentState(new PaymentComponentData(giftCardPaymentMethodA, this.order, getComponentParams().getAmount(), null, null, null, null, null, null, null, null, null, null, null, 16376, null), true, true, r.s1(outputData.b().b(), 4), this.paymentMethod.getName(), a.C1286a.f87379a);
    }

    static /* synthetic */ GiftCardComponentState J(a aVar, GiftCardOutputData giftCardOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            giftCardOutputData = aVar.b();
        }
        return aVar.H(giftCardOutputData);
    }

    private final GiftCardOutputData L() {
        return new GiftCardOutputData(this.validator.b(this.inputData.getCardNumber()), e0(this.inputData.getPin()), d0(this.inputData.getExpiryDate()));
    }

    private final EncryptedCard S(GiftCardOutputData outputData, String publicKey) {
        try {
            b.a aVar = new b.a();
            aVar.e(outputData.b().b());
            if (getComponentParams().getIsPinRequired()) {
                aVar.c(outputData.c().b());
            }
            String strB = outputData.a().b();
            if (getComponentParams().getIsExpiryDateRequired() && !r.q0(strB)) {
                ExpiryDate expiryDateB = ExpiryDate.INSTANCE.b(strB);
                aVar.d(String.valueOf(expiryDateB.getExpiryMonth()), String.valueOf(expiryDateB.getExpiryYear()));
            }
            return this.cardEncryptor.a(aVar.a(), publicKey);
        } catch (EncryptionException e11) {
            ff.j jVar = ff.j.f30326a;
            String type = this.paymentMethod.getType();
            if (type == null) {
                type = "";
            }
            this.analyticsManager.b(ff.j.f(jVar, type, ff.i.ENCRYPTION, null, null, 12, null));
            this.exceptionChannel.a(e11);
            return null;
        }
    }

    private final void W(o0 coroutineScope) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "fetchPublicKey", null);
        }
        k.d(coroutineScope, null, null, new b(null), 3, null);
    }

    private final FieldState<String> d0(String expiryDate) {
        return i0() ? this.validator.a(expiryDate) : new FieldState<>(expiryDate, t.b.f58004a);
    }

    private final FieldState<String> e0(String pin) {
        return C() ? this.validator.c(pin) : new FieldState<>(pin, t.b.f58004a);
    }

    private final g<GiftCardComponentState> g0() {
        return i70.i.P(this.submitHandler.d(), new c(null));
    }

    private final void h0(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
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

    private final boolean i0() {
        return getComponentParams().getIsExpiryDateRequired();
    }

    private final void j0() {
        GiftCardOutputData giftCardOutputDataL = L();
        this._outputDataFlow.a(giftCardOutputDataL);
        l0(giftCardOutputDataL);
    }

    @Override // bh.c
    public boolean C() {
        return getComponentParams().getIsPinRequired();
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // nf.b
    /* JADX INFO: renamed from: Y, reason: from getter */
    public GiftCardComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // bh.c
    public void a(l<? super GiftCardInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        j0();
    }

    @Override // bh.c
    public GiftCardOutputData b() {
        return this._outputDataFlow.getValue();
    }

    public g<GiftCardComponentState> b0() {
        return this.componentStateFlow;
    }

    @Override // nf.b
    public void f() {
        k0();
        this.analyticsManager.c(this);
    }

    public g<GiftCardComponentState> f0() {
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

    public final void l0(GiftCardOutputData outputData) {
        s.i(outputData, "outputData");
        this._componentStateFlow.a(H(outputData));
    }

    @Override // ol.g
    public boolean o() {
        return this._viewFlow.getValue() instanceof ol.f;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this.submitHandler.g(coroutineScope, b0());
        h0(coroutineScope);
        W(coroutineScope);
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<GiftCardComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(b0(), w(), f0(), lifecycleOwner, coroutineScope, callback);
    }

    public g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ol.b0
    public g<u> x() {
        return this.uiEventFlow;
    }

    @Override // ol.b0
    public g<v> z() {
        return this.uiStateFlow;
    }
}
