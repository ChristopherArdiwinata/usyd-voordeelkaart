package com.adyen.checkout.dropin.internal.ui;

import android.content.ComponentName;
import androidx.view.d1;
import androidx.view.e1;
import com.adjust.sdk.network.ErrorCodes;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.components.core.BalanceResult;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.OrderResponse;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.PaymentMethodsApiResponse;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.GiftCardPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.IdealPaymentMethod;
import com.adyen.checkout.components.core.paymentmethod.PayByBankPaymentMethod;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.dropin.internal.ui.i;
import com.adyen.checkout.sessions.core.SessionModel;
import com.adyen.threeds2.R;
import df.LookupAddress;
import df.f;
import f70.k0;
import f70.o0;
import fh.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kg.DropInParams;
import kg.GiftCardPaymentConfirmationData;
import kg.OrderModel;
import kg.a;
import kg.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l30.j0;
import of.DropInOverrideParams;
import sf.b;
import wk.SessionDetails;
import xg.GiftCardComponentState;

/* JADX INFO: compiled from: DropInViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b$\b\u0000\u0018\u0000 ¾\u00012\u00020\u0001:\u0002¿\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u001c\u0010$\u001a\u0004\u0018\u00010\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0082@¢\u0006\u0004\b$\u0010\u001eJ\u001f\u0010'\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b/\u00100J\u0013\u00102\u001a\b\u0012\u0004\u0012\u0002010-¢\u0006\u0004\b2\u00100J\r\u00103\u001a\u00020%¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u000201¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u0002012\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020%¢\u0006\u0004\b;\u00104J\r\u0010=\u001a\u00020<¢\u0006\u0004\b=\u0010>J\u0015\u0010@\u001a\u00020\u00102\u0006\u0010?\u001a\u00020%¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0010¢\u0006\u0004\bB\u0010\u0012J\u0015\u0010D\u001a\u00020\u00102\u0006\u0010C\u001a\u000207¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u00102\u0006\u0010F\u001a\u00020%¢\u0006\u0004\bG\u0010AJ\u001d\u0010J\u001a\n\u0012\u0004\u0012\u00020I\u0018\u00010H2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\bJ\u0010KJ\u0015\u0010O\u001a\u00020N2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\bQ\u0010RJ\u0019\u0010U\u001a\u00020\u00102\n\u0010T\u001a\u0006\u0012\u0002\b\u00030S¢\u0006\u0004\bU\u0010VJ\u001f\u0010Y\u001a\u00020\u00102\u0006\u0010X\u001a\u00020W2\b\u0010 \u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u00102\b\u0010X\u001a\u0004\u0018\u00010W¢\u0006\u0004\b[\u0010\\J\u0015\u0010]\u001a\u00020\u00102\u0006\u00108\u001a\u000207¢\u0006\u0004\b]\u0010EJ\r\u0010^\u001a\u00020\u0010¢\u0006\u0004\b^\u0010\u0012J\r\u0010_\u001a\u00020\u0010¢\u0006\u0004\b_\u0010\u0012J\u001b\u0010b\u001a\u00020\u00102\f\u0010a\u001a\b\u0012\u0004\u0012\u00020`0-¢\u0006\u0004\bb\u0010cJ\u0015\u0010e\u001a\u00020\u00102\u0006\u0010d\u001a\u00020`¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\u0010¢\u0006\u0004\bg\u0010\u0012J\u000f\u0010h\u001a\u00020\u0010H\u0014¢\u0006\u0004\bh\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020)0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR!\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020)0{8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001d\u0010\u0086\u0001\u001a\u00030\u0081\u00018\u0006¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001d\u0010\u0090\u0001\u001a\u00030\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\"\u0010\u0092\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0-0w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010yR&\u0010\u0095\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020`0-0{8\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010}\u001a\u0005\b\u0094\u0001\u0010\u007fR\u001d\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010w8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010yR!\u0010\u009b\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010{8\u0006¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010}\u001a\u0005\b\u009a\u0001\u0010\u007fR0\u0010¢\u0001\u001a\u0005\u0018\u00010\u009c\u00012\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R(\u0010¥\u0001\u001a\u00020%2\u0007\u0010\u009d\u0001\u001a\u00020%8B@BX\u0082\u000e¢\u0006\u000e\u001a\u0005\b£\u0001\u00104\"\u0005\b¤\u0001\u0010AR(\u0010X\u001a\u00020W2\u0007\u0010\u009d\u0001\u001a\u00020W8B@BX\u0082\u000e¢\u0006\u000f\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0005\b¨\u0001\u0010\\R.\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u00162\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00168B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R0\u0010²\u0001\u001a\u0005\u0018\u00010\u0087\u00012\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0087\u00018B@BX\u0082\u000e¢\u0006\u0010\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R.\u0010·\u0001\u001a\u0004\u0018\u00010\u001f2\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001f8F@BX\u0086\u000e¢\u0006\u0010\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R\u0014\u0010º\u0001\u001a\u00020\b8F¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001R(\u0010½\u0001\u001a\u00020%2\u0007\u0010\u009d\u0001\u001a\u00020%8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b»\u0001\u00104\"\u0005\b¼\u0001\u0010A¨\u0006À\u0001"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/g;", "Landroidx/lifecycle/d1;", "Ljg/r;", "bundleHandler", "Lkf/d;", "orderStatusRepository", "Lff/b;", "analyticsManager", "Lkg/d;", "initialDropInParams", "Ljg/q;", "dropInConfigDataGenerator", "Lf70/k0;", "coroutineDispatcher", "<init>", "(Ljg/r;Lkf/d;Lff/b;Lkg/d;Ljg/q;Lf70/k0;)V", "Ll30/j0;", "d0", "()V", "a0", "Lfh/b$a;", "giftCardBalanceStatus", "Lxg/d;", "giftCardComponentState", "Lkg/i;", "C", "(Lfh/b$a;Lxg/d;)Lkg/i;", "Lcom/adyen/checkout/components/core/OrderResponse;", "orderResponse", "Y", "(Lcom/adyen/checkout/components/core/OrderResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkg/k;", "order", "Lcom/adyen/checkout/components/core/OrderRequest;", m20.a.f49006c, "(Lkg/k;)Lcom/adyen/checkout/components/core/OrderRequest;", "O", "", "isDropInCancelledByUser", "p0", "(Lkg/k;Z)V", "Lkg/a;", "event", "q0", "(Lkg/a;)V", "", "Lcom/adyen/checkout/components/core/PaymentMethod;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "()Ljava/util/List;", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "V", "y0", "()Z", "R", "()Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "", "id", "U", "(Ljava/lang/String;)Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "z0", "Lof/k;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "()Lof/k;", "noDialogPresent", "h0", "(Z)V", "i0", "sessionData", "j0", "(Ljava/lang/String;)V", "isFlowTakenOver", "k0", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "Lcom/adyen/checkout/components/core/paymentmethod/GiftCardPaymentMethod;", "g0", "(Lxg/d;)Lcom/adyen/checkout/components/core/PaymentComponentData;", "Lcom/adyen/checkout/components/core/BalanceResult;", "balanceResult", "Lcom/adyen/checkout/dropin/internal/ui/i;", "W", "(Lcom/adyen/checkout/components/core/BalanceResult;)Lcom/adyen/checkout/dropin/internal/ui/i;", "X", "(Lcom/adyen/checkout/components/core/OrderResponse;)V", "Ldf/o;", "paymentComponentState", "A0", "(Ldf/o;)V", "Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;", "paymentMethodsApiResponse", "Z", "(Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;Lcom/adyen/checkout/components/core/OrderResponse;)V", "l0", "(Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;)V", "o0", "n0", "m0", "Ldf/n;", "options", "f0", "(Ljava/util/List;)V", "lookupAddress", "e0", "(Ldf/n;)V", "B", "s", "b", "Ljg/r;", "c", "Lkf/d;", "d", "Lff/b;", "G", "()Lff/b;", "e", "Lkg/d;", "f", "Ljg/q;", "g", "Lf70/k0;", "Lh70/g;", "h", "Lh70/g;", "eventChannel", "Li70/g;", "i", "Li70/g;", "N", "()Li70/g;", "eventsFlow", "Ldf/i;", "j", "Ldf/i;", "J", "()Ldf/i;", "checkoutConfiguration", "Lcom/adyen/checkout/components/core/Amount;", "k", "Lcom/adyen/checkout/components/core/Amount;", "overrideAmount", "Landroid/content/ComponentName;", "l", "Landroid/content/ComponentName;", m20.a.f49005b, "()Landroid/content/ComponentName;", "serviceComponentName", "m", "_addressLookupOptionsFlow", "n", "F", "addressLookupOptionsFlow", "Ldf/f;", "o", "_addressLookupCompleteFlow", "p", "E", "addressLookupCompleteFlow", "Lwk/a;", "value", "T", "()Lwk/a;", "v0", "(Lwk/a;)V", "sessionDetails", "b0", "w0", "isSessionsFlowTakenOver", "Q", "()Lcom/adyen/checkout/components/core/PaymentMethodsApiResponse;", "u0", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "()Lxg/d;", "r0", "(Lxg/d;)V", "cachedGiftCardComponentState", "I", "()Lcom/adyen/checkout/components/core/Amount;", "s0", "(Lcom/adyen/checkout/components/core/Amount;)V", "cachedPartialPaymentAmount", "K", "()Lkg/k;", "t0", "(Lkg/k;)V", "currentOrder", "M", "()Lkg/d;", "dropInParams", "c0", "x0", "isWaitingResult", "q", "a", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g extends d1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final List<String> f13629r = kotlin.collections.u.q("duitnow", "googlepay", "paywithgoogle", IdealPaymentMethod.PAYMENT_METHOD_TYPE, "multibanco", PayByBankPaymentMethod.PAYMENT_METHOD_TYPE, "paynow", "pix", "promptpay", "twint", "wechatpaySDK");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List<String> f13630x = kotlin.collections.u.q("upi_intent", "upi_collect", "upi_qr");

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final jg.r bundleHandler;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final kf.d orderStatusRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final DropInParams initialDropInParams;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final jg.q dropInConfigDataGenerator;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final h70.g<kg.a> eventChannel;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final i70.g<kg.a> eventsFlow;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final df.i checkoutConfiguration;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Amount overrideAmount;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final ComponentName serviceComponentName;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final h70.g<List<LookupAddress>> _addressLookupOptionsFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final i70.g<List<LookupAddress>> addressLookupOptionsFlow;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final h70.g<df.f> _addressLookupCompleteFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final i70.g<df.f> addressLookupCompleteFlow;

    /* JADX INFO: compiled from: DropInViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInViewModel", f = "DropInViewModel.kt", l = {414}, m = "getOrderDetails")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f13646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f13647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f13648c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f13650e;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f13648c = obj;
            this.f13650e |= Integer.MIN_VALUE;
            return g.this.O(null, this);
        }
    }

    /* JADX INFO: compiled from: DropInViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInViewModel$handleOrderCreated$1", f = "DropInViewModel.kt", l = {335}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13651a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OrderResponse f13653c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(OrderResponse orderResponse, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f13653c = orderResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return g.this.new c(this.f13653c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f13651a;
            if (i11 == 0) {
                l30.v.b(obj);
                g gVar = g.this;
                OrderResponse orderResponse = this.f13653c;
                this.f13651a = 1;
                if (gVar.Y(orderResponse, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            if (g.this.K() != null) {
                g.this.n0();
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DropInViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInViewModel", f = "DropInViewModel.kt", l = {343}, m = "handleOrderResponse")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f13654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f13655b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f13657d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f13655b = obj;
            this.f13657d |= Integer.MIN_VALUE;
            return g.this.Y(null, this);
        }
    }

    /* JADX INFO: compiled from: DropInViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInViewModel$handlePaymentMethodsUpdate$1", f = "DropInViewModel.kt", l = {389}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13658a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ OrderResponse f13660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ PaymentMethodsApiResponse f13661d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(OrderResponse orderResponse, PaymentMethodsApiResponse paymentMethodsApiResponse, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f13660c = orderResponse;
            this.f13661d = paymentMethodsApiResponse;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return g.this.new e(this.f13660c, this.f13661d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((e) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f13658a;
            if (i11 == 0) {
                l30.v.b(obj);
                g gVar = g.this;
                OrderResponse orderResponse = this.f13660c;
                this.f13658a = 1;
                if (gVar.Y(orderResponse, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            g.this.u0(this.f13661d);
            g.this.q0(a.f.f44573a);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DropInViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInViewModel$onAddressLookupComplete$2", f = "DropInViewModel.kt", l = {456}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class f extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13662a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ LookupAddress f13664c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(LookupAddress lookupAddress, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f13664c = lookupAddress;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return g.this.new f(this.f13664c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((f) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f13662a;
            if (i11 == 0) {
                l30.v.b(obj);
                h70.g gVar = g.this._addressLookupCompleteFlow;
                f.Completed completed = new f.Completed(this.f13664c);
                this.f13662a = 1;
                if (gVar.j(completed, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DropInViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInViewModel$onAddressLookupOptions$2", f = "DropInViewModel.kt", l = {451}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0225g extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13665a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<LookupAddress> f13667c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0225g(List<LookupAddress> list, Continuation<? super C0225g> continuation) {
            super(2, continuation);
            this.f13667c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return g.this.new C0225g(this.f13667c, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0225g) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f13665a;
            if (i11 == 0) {
                l30.v.b(obj);
                h70.g gVar = g.this._addressLookupOptionsFlow;
                List<LookupAddress> list = this.f13667c;
                this.f13665a = 1;
                if (gVar.j(list, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DropInViewModel.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInViewModel$sendEvent$1", f = "DropInViewModel.kt", l = {479}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class h extends kotlin.coroutines.jvm.internal.m implements z30.p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f13669b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kg.a f13671d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(kg.a aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f13671d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            h hVar = g.this.new h(this.f13671d, continuation);
            hVar.f13669b = obj;
            return hVar;
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((h) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f13668a;
            if (i11 == 0) {
                l30.v.b(obj);
                o0 o0Var = (o0) this.f13669b;
                sf.a aVar = sf.a.DEBUG;
                kg.a aVar2 = this.f13671d;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = o0Var.getClass().getName();
                    kotlin.jvm.internal.s.f(name);
                    String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = x60.r.I0(strC1, "Kt");
                    }
                    sf.b bVarA = companion.a();
                    bVarA.a(aVar, "CO." + name, "sendEvent - " + kotlin.jvm.internal.o0.c(aVar2.getClass()).u(), null);
                }
                h70.g gVar = g.this.eventChannel;
                kg.a aVar3 = this.f13671d;
                this.f13668a = 1;
                if (gVar.j(aVar3, this) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
            }
            return j0.f45804a;
        }
    }

    public /* synthetic */ g(jg.r rVar, kf.d dVar, ff.b bVar, DropInParams dropInParams, jg.q qVar, k0 k0Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(rVar, dVar, bVar, dropInParams, qVar, (i11 & 32) != 0 ? sf.e.f69090a.b() : k0Var);
    }

    private final GiftCardPaymentConfirmationData C(b.a giftCardBalanceStatus, GiftCardComponentState giftCardComponentState) {
        Amount amountPaid = giftCardBalanceStatus.getAmountPaid();
        Amount remainingBalance = giftCardBalanceStatus.getRemainingBalance();
        Locale shopperLocale = M().getShopperLocale();
        GiftCardPaymentMethod giftCardPaymentMethod = (GiftCardPaymentMethod) giftCardComponentState.getData().getPaymentMethod();
        String brand = giftCardPaymentMethod != null ? giftCardPaymentMethod.getBrand() : null;
        if (brand == null) {
            brand = "";
        }
        String lastFourDigits = giftCardComponentState.getLastFourDigits();
        if (lastFourDigits == null) {
            lastFourDigits = "";
        }
        String paymentMethodName = giftCardComponentState.getPaymentMethodName();
        return new GiftCardPaymentConfirmationData(amountPaid, remainingBalance, shopperLocale, brand, lastFourDigits, paymentMethodName == null ? "" : paymentMethodName);
    }

    private final OrderRequest D(OrderModel order) {
        return new OrderRequest(order.getPspReference(), order.getOrderData());
    }

    private final GiftCardComponentState H() {
        return this.bundleHandler.a();
    }

    private final Amount I() {
        return this.bundleHandler.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O(com.adyen.checkout.components.core.OrderResponse r7, kotlin.coroutines.Continuation<? super kg.OrderModel> r8) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.dropin.internal.ui.g.O(com.adyen.checkout.components.core.OrderResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final PaymentMethodsApiResponse Q() {
        PaymentMethodsApiResponse paymentMethodsApiResponseE = this.bundleHandler.e();
        if (paymentMethodsApiResponseE != null) {
            return paymentMethodsApiResponseE;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final SessionDetails T() {
        return this.bundleHandler.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Y(com.adyen.checkout.components.core.OrderResponse r13, kotlin.coroutines.Continuation<? super l30.j0> r14) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adyen.checkout.dropin.internal.ui.g.Y(com.adyen.checkout.components.core.OrderResponse, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void a0() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initializeAnalytics", null);
        }
        this.analyticsManager.d(this, e1.a(this));
        this.analyticsManager.b(gg.a.f32379a.c(this.dropInConfigDataGenerator.a(M())));
    }

    private final boolean b0() {
        Boolean boolH = this.bundleHandler.h();
        if (boolH != null) {
            return boolH.booleanValue();
        }
        return false;
    }

    private final void d0() {
        kg.b c0637b;
        if (z0()) {
            PaymentMethod paymentMethod = (PaymentMethod) kotlin.collections.u.u0(P());
            if (paymentMethod == null) {
                throw new CheckoutException("First payment method is null", null, 2, null);
            }
            c0637b = new b.C0637b(paymentMethod);
        } else {
            c0637b = y0() ? b.d.f44576a : b.c.f44575a;
        }
        q0(new a.d(c0637b));
    }

    private final void p0(OrderModel order, boolean isDropInCancelledByUser) {
        q0(new a.b(new OrderRequest(order.getPspReference(), order.getOrderData()), isDropInCancelledByUser));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(kg.a event) {
        f70.k.d(e1.a(this), null, null, new h(event, null), 3, null);
    }

    private final void r0(GiftCardComponentState giftCardComponentState) {
        this.bundleHandler.j(giftCardComponentState);
    }

    private final void s0(Amount amount) {
        this.bundleHandler.k(amount);
    }

    private final void t0(OrderModel orderModel) {
        this.bundleHandler.l(orderModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0(PaymentMethodsApiResponse paymentMethodsApiResponse) {
        this.bundleHandler.m(paymentMethodsApiResponse);
    }

    private final void v0(SessionDetails sessionDetails) {
        this.bundleHandler.n(sessionDetails);
    }

    private final void w0(boolean z11) {
        this.bundleHandler.o(Boolean.valueOf(z11));
    }

    public final void A0(df.o<?> paymentComponentState) {
        kotlin.jvm.internal.s.i(paymentComponentState, "paymentComponentState");
        Amount amount = paymentComponentState.getData().getAmount();
        if (amount != null) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = g.class.getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "Payment amount already set: " + amount, null);
            }
        } else if (M().getAmount() != null) {
            paymentComponentState.getData().setAmount(M().getAmount());
            sf.a aVar2 = sf.a.DEBUG;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar2)) {
                String name2 = g.class.getName();
                kotlin.jvm.internal.s.f(name2);
                String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = x60.r.I0(strC12, "Kt");
                }
                sf.b bVarA2 = companion2.a();
                bVarA2.a(aVar2, "CO." + name2, "Payment amount set: " + M().getAmount(), null);
            }
        } else {
            sf.a aVar3 = sf.a.DEBUG;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar3)) {
                String name3 = g.class.getName();
                kotlin.jvm.internal.s.f(name3);
                String strC13 = x60.r.c1(x60.r.g1(name3, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC13.length() != 0) {
                    name3 = x60.r.I0(strC13, "Kt");
                }
                companion3.a().a(aVar3, "CO." + name3, "Payment amount not set", null);
            }
        }
        OrderModel orderModelK = K();
        if (orderModelK != null) {
            paymentComponentState.getData().setOrder(D(orderModelK));
            sf.a aVar4 = sf.a.DEBUG;
            b.Companion companion4 = sf.b.INSTANCE;
            if (companion4.a().b(aVar4)) {
                String name4 = g.class.getName();
                kotlin.jvm.internal.s.f(name4);
                String strC14 = x60.r.c1(x60.r.g1(name4, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC14.length() != 0) {
                    name4 = x60.r.I0(strC14, "Kt");
                }
                companion4.a().a(aVar4, "CO." + name4, "Order appended to payment", null);
            }
        }
    }

    public final void B() {
        OrderModel orderModelK = K();
        if (orderModelK != null) {
            p0(orderModelK, true);
        }
        this.analyticsManager.b(gg.a.b(gg.a.f32379a, null, 1, null));
        q0(a.C0636a.f44563a);
    }

    public final i70.g<df.f> E() {
        return this.addressLookupCompleteFlow;
    }

    public final i70.g<List<LookupAddress>> F() {
        return this.addressLookupOptionsFlow;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final ff.b getAnalyticsManager() {
        return this.analyticsManager;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final df.i getCheckoutConfiguration() {
        return this.checkoutConfiguration;
    }

    public final OrderModel K() {
        return this.bundleHandler.d();
    }

    public final DropInOverrideParams L() {
        Amount amount = M().getAmount();
        kg.c cVar = kg.c.f44577a;
        SessionDetails sessionDetailsT = T();
        return cVar.a(amount, sessionDetailsT != null ? SessionDetails.e(sessionDetailsT, null, null, amount, null, null, null, null, null, null, 507, null) : null);
    }

    public final DropInParams M() {
        Amount amount = this.overrideAmount;
        return amount == null ? this.initialDropInParams : DropInParams.b(this.initialDropInParams, null, null, null, null, amount, false, false, false, null, null, ErrorCodes.IO_EXCEPTION, null);
    }

    public final i70.g<kg.a> N() {
        return this.eventsFlow;
    }

    public final List<PaymentMethod> P() {
        ArrayList arrayList;
        List<PaymentMethod> paymentMethods = Q().getPaymentMethods();
        if (paymentMethods != null) {
            arrayList = new ArrayList();
            for (Object obj : paymentMethods) {
                PaymentMethod paymentMethod = (PaymentMethod) obj;
                List<String> list = f13630x;
                if (list == null || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (kotlin.jvm.internal.s.e((String) it.next(), paymentMethod.getType())) {
                            break;
                        }
                    }
                }
                arrayList.add(obj);
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? kotlin.collections.u.n() : arrayList;
    }

    public final StoredPaymentMethod R() {
        Object next;
        Iterator<T> it = V().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (lg.c.a((StoredPaymentMethod) next)) {
                break;
            }
        }
        StoredPaymentMethod storedPaymentMethod = (StoredPaymentMethod) next;
        return storedPaymentMethod == null ? new StoredPaymentMethod(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null) : storedPaymentMethod;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final ComponentName getServiceComponentName() {
        return this.serviceComponentName;
    }

    public final StoredPaymentMethod U(String id2) {
        Object next;
        kotlin.jvm.internal.s.i(id2, "id");
        Iterator<T> it = V().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.s.e(((StoredPaymentMethod) next).getId(), id2)) {
                break;
            }
        }
        StoredPaymentMethod storedPaymentMethod = (StoredPaymentMethod) next;
        return storedPaymentMethod == null ? new StoredPaymentMethod(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null) : storedPaymentMethod;
    }

    public final List<StoredPaymentMethod> V() {
        List<StoredPaymentMethod> storedPaymentMethods = Q().getStoredPaymentMethods();
        return storedPaymentMethods == null ? kotlin.collections.u.n() : storedPaymentMethods;
    }

    public final i W(BalanceResult balanceResult) {
        kotlin.jvm.internal.s.i(balanceResult, "balanceResult");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "handleBalanceResult - balance: " + balanceResult.getBalance() + " - transactionLimit: " + balanceResult.getTransactionLimit(), null);
        }
        fh.b bVarB = fh.c.f30449a.b(balanceResult.getBalance(), balanceResult.getTransactionLimit(), M().getAmount());
        GiftCardComponentState giftCardComponentStateH = H();
        if (giftCardComponentStateH == null) {
            throw new CheckoutException("Failed to retrieved cached gift card object", null, 2, null);
        }
        if (bVarB instanceof b.e) {
            sf.a aVar2 = sf.a.INFO;
            if (companion.a().b(aVar2)) {
                String name2 = g.class.getName();
                kotlin.jvm.internal.s.f(name2);
                String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = x60.r.I0(strC12, "Kt");
                }
                companion.a().a(aVar2, "CO." + name2, "handleBalanceResult - Gift Card has zero balance", null);
            }
            return new i.a(eg.l.f26446c, "Gift Card has zero balance", false);
        }
        if (bVarB instanceof b.C0420b) {
            sf.a aVar3 = sf.a.ERROR;
            if (companion.a().b(aVar3)) {
                String name3 = g.class.getName();
                kotlin.jvm.internal.s.f(name3);
                String strC13 = x60.r.c1(x60.r.g1(name3, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC13.length() != 0) {
                    name3 = x60.r.I0(strC13, "Kt");
                }
                companion.a().a(aVar3, "CO." + name3, "handleBalanceResult - Gift Card currency mismatch", null);
            }
            return new i.a(eg.l.f26445b, "Gift Card currency mismatch", false);
        }
        if (!(bVarB instanceof b.d)) {
            if (bVarB instanceof b.a) {
                b.a aVar4 = (b.a) bVarB;
                s0(aVar4.getAmountPaid());
                return new i.b(C(aVar4, giftCardComponentStateH));
            }
            if (!(bVarB instanceof b.c)) {
                throw new NoWhenBranchMatchedException();
            }
            s0(((b.c) bVarB).getAmountPaid());
            return K() == null ? i.c.f13678a : i.d.f13679a;
        }
        sf.a aVar5 = sf.a.ERROR;
        if (companion.a().b(aVar5)) {
            String name4 = g.class.getName();
            kotlin.jvm.internal.s.f(name4);
            String strC14 = x60.r.c1(x60.r.g1(name4, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC14.length() != 0) {
                name4 = x60.r.I0(strC14, "Kt");
            }
            companion.a().a(aVar5, "CO." + name4, "handleBalanceResult - You must set an amount in DropInConfiguration.Builder to enable gift card payments", null);
        }
        return new i.a(eg.l.f26467x, "Drop-in amount is not set", true);
    }

    public final void X(OrderResponse orderResponse) {
        kotlin.jvm.internal.s.i(orderResponse, "orderResponse");
        f70.k.d(e1.a(this), this.coroutineDispatcher, null, new c(orderResponse, null), 2, null);
    }

    public final void Z(PaymentMethodsApiResponse paymentMethodsApiResponse, OrderResponse order) {
        kotlin.jvm.internal.s.i(paymentMethodsApiResponse, "paymentMethodsApiResponse");
        f70.k.d(e1.a(this), this.coroutineDispatcher, null, new e(order, paymentMethodsApiResponse, null), 2, null);
    }

    public final boolean c0() {
        Boolean boolI = this.bundleHandler.i();
        if (boolI != null) {
            return boolI.booleanValue();
        }
        return false;
    }

    public final void e0(LookupAddress lookupAddress) {
        kotlin.jvm.internal.s.i(lookupAddress, "lookupAddress");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onAddressLookupComplete " + lookupAddress, null);
        }
        f70.k.d(e1.a(this), null, null, new f(lookupAddress, null), 3, null);
    }

    public final void f0(List<LookupAddress> options) {
        kotlin.jvm.internal.s.i(options, "options");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onAddressLookupOptions " + options, null);
        }
        f70.k.d(e1.a(this), null, null, new C0225g(options, null), 3, null);
    }

    public final PaymentComponentData<GiftCardPaymentMethod> g0(GiftCardComponentState giftCardComponentState) {
        kotlin.jvm.internal.s.i(giftCardComponentState, "giftCardComponentState");
        if (((GiftCardPaymentMethod) giftCardComponentState.getData().getPaymentMethod()) != null) {
            r0(giftCardComponentState);
            return giftCardComponentState.getData();
        }
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onBalanceCallRequested - paymentMethod is null", null);
        }
        return null;
    }

    public final void h0(boolean noDialogPresent) {
        if (noDialogPresent) {
            d0();
        }
        a0();
    }

    public final void i0() {
        SessionDetails sessionDetailsT = T();
        SessionModel sessionModelB = sessionDetailsT != null ? wk.b.b(sessionDetailsT) : null;
        if (sessionModelB != null) {
            q0(new a.SessionServiceConnected(sessionModelB, M().getClientKey(), M().getEnvironment(), b0(), this.analyticsManager));
            return;
        }
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Session is null", null);
        }
    }

    public final void j0(String sessionData) {
        kotlin.jvm.internal.s.i(sessionData, "sessionData");
        SessionDetails sessionDetailsT = T();
        v0(sessionDetailsT != null ? SessionDetails.e(sessionDetailsT, null, sessionData, null, null, null, null, null, null, null, 509, null) : null);
    }

    public final void k0(boolean isFlowTakenOver) {
        w0(isFlowTakenOver);
    }

    public final void l0(PaymentMethodsApiResponse paymentMethodsApiResponse) {
        if (paymentMethodsApiResponse != null) {
            u0(paymentMethodsApiResponse);
        }
        q0(a.f.f44573a);
    }

    public final void m0() {
        OrderModel orderModelK = K();
        if (orderModelK == null) {
            throw new CheckoutException("No order in progress", null, 2, null);
        }
        p0(orderModelK, false);
    }

    public final void n0() {
        GiftCardComponentState giftCardComponentStateH = H();
        if (giftCardComponentStateH == null) {
            throw new CheckoutException("Lost reference to cached GiftCardComponentState", null, 2, null);
        }
        Amount amountI = I();
        if (amountI == null) {
            throw new CheckoutException("Lost reference to cached partial payment amount", null, 2, null);
        }
        giftCardComponentStateH.getData().setAmount(amountI);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "Partial payment amount set: " + amountI, null);
        }
        r0(null);
        s0(null);
        q0(new a.MakePartialPayment(giftCardComponentStateH));
    }

    public final void o0(String id2) {
        kotlin.jvm.internal.s.i(id2, "id");
        Iterator<StoredPaymentMethod> it = V().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (kotlin.jvm.internal.s.e(it.next().getId(), id2)) {
                break;
            } else {
                i11++;
            }
        }
        List<StoredPaymentMethod> listN1 = kotlin.collections.u.n1(V());
        if (i11 != -1) {
            listN1.remove(i11);
            Q().setStoredPaymentMethods(listN1);
        }
    }

    @Override // androidx.view.d1
    protected void s() {
        super.s();
        this.analyticsManager.c(this);
    }

    public final void x0(boolean z11) {
        this.bundleHandler.p(Boolean.valueOf(z11));
    }

    public final boolean y0() {
        List<StoredPaymentMethod> listV = V();
        if (listV != null && listV.isEmpty()) {
            return false;
        }
        Iterator<T> it = listV.iterator();
        while (it.hasNext()) {
            if (lg.c.a((StoredPaymentMethod) it.next())) {
                return M().getShowPreselectedStoredPaymentMethod();
            }
        }
        return false;
    }

    public final boolean z0() {
        if (!M().getSkipListWhenSinglePaymentMethod()) {
            return false;
        }
        boolean zIsEmpty = V().isEmpty();
        boolean z11 = P().size() == 1;
        PaymentMethod paymentMethod = (PaymentMethod) kotlin.collections.u.u0(P());
        if (paymentMethod == null) {
            return false;
        }
        return zIsEmpty && z11 && (!kotlin.collections.u.h0(f13629r, paymentMethod.getType()) && kotlin.collections.u.h0(df.p.f24081a.a(), paymentMethod.getType()));
    }

    public g(jg.r bundleHandler, kf.d orderStatusRepository, ff.b analyticsManager, DropInParams initialDropInParams, jg.q dropInConfigDataGenerator, k0 coroutineDispatcher) {
        kotlin.jvm.internal.s.i(bundleHandler, "bundleHandler");
        kotlin.jvm.internal.s.i(orderStatusRepository, "orderStatusRepository");
        kotlin.jvm.internal.s.i(analyticsManager, "analyticsManager");
        kotlin.jvm.internal.s.i(initialDropInParams, "initialDropInParams");
        kotlin.jvm.internal.s.i(dropInConfigDataGenerator, "dropInConfigDataGenerator");
        kotlin.jvm.internal.s.i(coroutineDispatcher, "coroutineDispatcher");
        this.bundleHandler = bundleHandler;
        this.orderStatusRepository = orderStatusRepository;
        this.analyticsManager = analyticsManager;
        this.initialDropInParams = initialDropInParams;
        this.dropInConfigDataGenerator = dropInConfigDataGenerator;
        this.coroutineDispatcher = coroutineDispatcher;
        h70.g<kg.a> gVarA = pf.c.a();
        this.eventChannel = gVarA;
        this.eventsFlow = i70.i.S(gVarA);
        df.i iVarC = bundleHandler.c();
        if (iVarC != null) {
            this.checkoutConfiguration = iVarC;
            ComponentName componentNameF = bundleHandler.f();
            if (componentNameF != null) {
                this.serviceComponentName = componentNameF;
                h70.g<List<LookupAddress>> gVarA2 = pf.c.a();
                this._addressLookupOptionsFlow = gVarA2;
                this.addressLookupOptionsFlow = i70.i.S(gVarA2);
                h70.g<df.f> gVarA3 = pf.c.a();
                this._addressLookupCompleteFlow = gVarA3;
                this.addressLookupCompleteFlow = i70.i.S(gVarA3);
                return;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
