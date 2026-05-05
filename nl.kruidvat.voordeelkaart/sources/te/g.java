package te;

import ag.EncryptedCard;
import ag.b;
import androidx.view.LifecycleOwner;
import com.adyen.checkout.card.internal.data.model.Brand;
import com.adyen.checkout.card.internal.data.model.DetectedCardType;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.PaymentComponentData;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.components.core.paymentmethod.CardPaymentMethod;
import com.adyen.checkout.core.Environment;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.cse.EncryptionException;
import com.adyen.threeds2.R;
import com.adyen.threeds2.ThreeDS2Service;
import com.modiface.mfecommon.utils.h;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import df.LookupAddress;
import f70.k;
import f70.o0;
import i70.b0;
import i70.r0;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.a1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import l30.j0;
import ne.BinLookupData;
import ne.CardComponentState;
import of.AddressInputModel;
import of.FieldState;
import of.t;
import ol.j;
import ol.u;
import ol.v;
import ol.w;
import pl.AddressOutputData;
import sf.CardBrand;
import sf.b;
import te.a;
import ue.CardComponentParams;
import ue.CardInputData;
import ue.CardOutputData;
import x60.r;
import yf.ExpiryDate;
import z30.l;
import z30.p;

/* JADX INFO: compiled from: StoredCardDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\"\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 f2\u00020\u0001:\u0001ZBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010*\u001a\u00020\u00112\b\b\u0002\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00110,H\u0002¢\u0006\u0004\b-\u0010.J%\u00104\u001a\b\u0012\u0004\u0012\u00020/032\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J)\u0010>\u001a\u00020\u00112\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020/2\b\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b>\u0010?J\u001d\u0010C\u001a\b\u0012\u0004\u0012\u00020@0B2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u001cH\u0002¢\u0006\u0004\bE\u0010$J\u0017\u0010I\u001a\u00020H2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020H2\u0006\u0010K\u001a\u00020FH\u0002¢\u0006\u0004\bL\u0010JJ\u000f\u0010M\u001a\u00020/H\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\bO\u0010\"J9\u0010U\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020P2\u0006\u0010 \u001a\u00020\u001f2\u0018\u0010T\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110S\u0012\u0004\u0012\u00020\u001c0RH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u001cH\u0016¢\u0006\u0004\bW\u0010$J#\u0010Z\u001a\u00020\u001c2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u001c0RH\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020&H\u0001¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u001cH\u0016¢\u0006\u0004\b^\u0010$J\u000f\u0010_\u001a\u00020\u001cH\u0016¢\u0006\u0004\b_\u0010$J\u000f\u0010`\u001a\u000206H\u0016¢\u0006\u0004\b`\u00108J\u000f\u0010a\u001a\u000206H\u0016¢\u0006\u0004\ba\u00108J\u000f\u0010b\u001a\u000206H\u0016¢\u0006\u0004\bb\u00108J#\u0010d\u001a\u00020\u001c2\u0012\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020\u001c0RH\u0016¢\u0006\u0004\bd\u0010[J%\u0010f\u001a\u00020\u001c2\u0014\u0010e\u001a\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u001c\u0018\u00010RH\u0016¢\u0006\u0004\bf\u0010[J+\u0010i\u001a\u00020\u001c2\u001a\u0010e\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020h0g\u0012\u0004\u0012\u00020\u001c\u0018\u00010RH\u0016¢\u0006\u0004\bi\u0010[J\u0017\u0010l\u001a\u00020\u001c2\u0006\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bl\u0010mJ\u001d\u0010p\u001a\u00020\u001c2\f\u0010o\u001a\b\u0012\u0004\u0012\u00020n0gH\u0016¢\u0006\u0004\bp\u0010qJ\u0017\u0010t\u001a\u00020\u001c2\u0006\u0010s\u001a\u00020rH\u0016¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\u001c2\u0006\u0010v\u001a\u000206H\u0016¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\u001c2\u0006\u0010y\u001a\u000206H\u0016¢\u0006\u0004\bz\u0010xJ8\u0010\u0080\u0001\u001a\u00020\u001c2\u0006\u0010|\u001a\u00020{2\b\u0010}\u001a\u0004\u0018\u00010/2\b\u0010~\u001a\u0004\u0018\u00010{2\b\u0010\u007f\u001a\u0004\u0018\u00010{H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\b\u0082\u0001\u0010$R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bZ\u0010\u0083\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001e\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u008e\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001d\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020<0\u0099\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b^\u0010\u009a\u0001R\u0017\u0010\u009e\u0001\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0016\u0010 \u0001\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bl\u0010\u009f\u0001R\u0016\u0010¢\u0001\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010¡\u0001R\u001e\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020&0£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R#\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020&0,8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\bO\u0010§\u0001\u001a\u0005\b\u0086\u0001\u0010.R\u001d\u0010©\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110£\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010¥\u0001R$\u0010¬\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\bª\u0001\u0010§\u0001\u001a\u0005\b«\u0001\u0010.R\u001e\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bd\u0010¯\u0001R%\u0010³\u0001\u001a\t\u0012\u0005\u0012\u00030®\u00010,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b±\u0001\u0010§\u0001\u001a\u0005\b²\u0001\u0010.R!\u0010¶\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010´\u00010£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¥\u0001R'\u0010¸\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010´\u00010,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b·\u0001\u0010§\u0001\u001a\u0005\b\u0097\u0001\u0010.R$\u0010»\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b¹\u0001\u0010§\u0001\u001a\u0005\bº\u0001\u0010.R%\u0010¿\u0001\u001a\t\u0012\u0005\u0012\u00030¼\u00010,8\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b½\u0001\u0010§\u0001\u001a\u0005\b¾\u0001\u0010.R$\u0010Á\u0001\u001a\t\u0012\u0005\u0012\u00030À\u00010,8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b_\u0010§\u0001\u001a\u0005\bª\u0001\u0010.R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001a\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010Ê\u0001\u001a\u00030Ç\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010É\u0001R\u001d\u0010Ì\u0001\u001a\t\u0012\u0005\u0012\u00030Ç\u00010,8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bË\u0001\u0010.R\u0015\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010(¨\u0006Í\u0001"}, d2 = {"Lte/g;", "Lte/c;", "Lef/v;", "observerRepository", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "Lue/d;", "componentParams", "Lff/b;", "analyticsManager", "Lbg/b;", "cardEncryptor", "Lkf/f;", "publicKeyRepository", "Lol/w;", "Lne/d;", "submitHandler", "Lte/b;", "cardConfigDataGenerator", "Lte/d;", "cardValidationMapper", "Lmf/d;", "sdkDataProvider", "<init>", "(Lef/v;Lcom/adyen/checkout/components/core/StoredPaymentMethod;Lcom/adyen/checkout/components/core/OrderRequest;Lue/d;Lff/b;Lbg/b;Lkf/f;Lol/w;Lte/b;Lte/d;Lmf/d;)V", "cardComponentState", "Ll30/j0;", "r0", "(Lne/d;)V", "Lf70/o0;", "coroutineScope", "j0", "(Lf70/o0;)V", "d0", "()V", "q0", "Lue/h;", "Y", "()Lue/h;", "outputData", m20.a.f49005b, "(Lue/h;)Lne/d;", "Li70/g;", "i0", "()Li70/g;", "", "securityCode", "Lcom/adyen/checkout/card/internal/data/model/a;", "detectedCardType", "Lof/l;", "u0", "(Ljava/lang/String;Lcom/adyen/checkout/card/internal/data/model/a;)Lof/l;", "", "l0", "()Z", "Lag/a;", "encryptedCard", "cardNumber", "Lsf/c;", "firstCardBrand", "p0", "(Lag/a;Ljava/lang/String;Lsf/c;)Lne/d;", "Lcom/adyen/checkout/components/core/paymentmethod/CardPaymentMethod;", "cardPaymentMethod", "Lcom/adyen/checkout/components/core/PaymentComponentData;", "o0", "(Lcom/adyen/checkout/components/core/paymentmethod/CardPaymentMethod;)Lcom/adyen/checkout/components/core/PaymentComponentData;", "k0", "Lcom/adyen/checkout/card/internal/data/model/Brand$d;", "cvcPolicy", "Lue/j;", "m0", "(Lcom/adyen/checkout/card/internal/data/model/Brand$d;)Lue/j;", "expiryDatePolicy", "n0", "g0", "()Ljava/lang/String;", "q", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/s;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "s0", "Lue/f;", "update", "a", "(Lz30/l;)V", "t0", "(Lue/h;)V", "l", "F", "t", "o", "T", "Lof/a;", "y", "listener", "M", "", "Lne/b;", "a0", "Ldf/e;", "addressLookupCallback", "n", "(Ldf/e;)V", "Ldf/n;", "options", "v", "(Ljava/util/List;)V", "Ldf/f;", "addressLookupResult", "u", "(Ldf/f;)V", "isAvailable", "c0", "(Z)V", "didDisplay", "V", "", StatusResponse.RESULT_CODE, "pan", "expiryMonth", "expiryYear", "G", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "f", "Lef/v;", "b", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "c", "Lcom/adyen/checkout/components/core/OrderRequest;", "d", "Lue/d;", "e0", "()Lue/d;", "e", "Lff/b;", "Lbg/b;", "g", "Lkf/f;", "h", "Lol/w;", "i", "Lte/b;", "j", "Lte/d;", "k", "Lmf/d;", "", "Ljava/util/Set;", "noCvcBrands", "m", "Lsf/c;", "cardType", "Lcom/adyen/checkout/card/internal/data/model/a;", "storedDetectedCardTypes", "Lue/f;", "inputData", "Li70/b0;", "p", "Li70/b0;", "_outputDataFlow", "Li70/g;", "outputDataFlow", "_componentStateFlow", "x", "f0", "componentStateFlow", "Lh70/g;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "Lh70/g;", "exceptionChannel", "A", "w", "exceptionFlow", "Lol/j;", "B", "_viewFlow", "C", "viewFlow", m20.a.f49006c, "h0", "submitFlow", "Lol/v;", "E", "z", "uiStateFlow", "Lol/u;", "uiEventFlow", i.f21753n, "Ljava/lang/String;", "publicKey", i.f21760u, "Lf70/o0;", "Lpl/f;", "J", "()Lpl/f;", "addressOutputData", "b0", "addressOutputDataFlow", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g implements te.c {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final b0<j> _viewFlow;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final i70.g<CardComponentState> submitFlow;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final i70.g<v> uiStateFlow;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final i70.g<u> uiEventFlow;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private String publicKey;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private o0 coroutineScope;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ef.v observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final StoredPaymentMethod storedPaymentMethod;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final OrderRequest order;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final CardComponentParams componentParams;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final bg.b cardEncryptor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final kf.f publicKeyRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final w<CardComponentState> submitHandler;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final te.b cardConfigDataGenerator;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final te.d cardValidationMapper;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final mf.d sdkDataProvider;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final Set<CardBrand> noCvcBrands;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final CardBrand cardType;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final DetectedCardType storedDetectedCardTypes;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final CardInputData inputData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final b0<CardOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CardOutputData> outputDataFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final b0<CardComponentState> _componentStateFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CardComponentState> componentStateFlow;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: compiled from: StoredCardDelegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73676a;

        static {
            int[] iArr = new int[Brand.d.values().length];
            try {
                iArr[Brand.d.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Brand.d.OPTIONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Brand.d.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f73676a = iArr;
        }
    }

    /* JADX INFO: compiled from: StoredCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.StoredCardDelegate$fetchPublicKey$1", f = "StoredCardDelegate.kt", l = {195}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73677a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return g.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object objF = q30.b.f();
            int i11 = this.f73677a;
            if (i11 == 0) {
                l30.v.b(obj);
                kf.f fVar = g.this.publicKeyRepository;
                Environment environment = g.this.getComponentParams().getEnvironment();
                String clientKey = g.this.getComponentParams().getClientKey();
                this.f73677a = 1;
                objA = fVar.a(environment, clientKey, this);
                if (objA == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l30.v.b(obj);
                objA = ((l30.u) obj).getValue();
            }
            g gVar = g.this;
            Throwable thE = l30.u.e(objA);
            if (thE == null) {
                gVar.publicKey = (String) objA;
                gVar.t0(gVar.b());
            } else {
                ff.j jVar = ff.j.f30326a;
                String type = gVar.storedPaymentMethod.getType();
                if (type == null) {
                    type = "";
                }
                gVar.analyticsManager.b(ff.j.f(jVar, type, ff.i.API_PUBLIC_KEY, null, null, 12, null));
                gVar.exceptionChannel.a(new ComponentException("Unable to fetch publicKey.", thE));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoredCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.StoredCardDelegate$getTrackedSubmitFlow$1", f = "StoredCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lne/d;", "it", "Ll30/j0;", "<anonymous>", "(Lne/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class d extends m implements p<CardComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73679a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CardComponentState cardComponentState, Continuation<? super j0> continuation) {
            return ((d) create(cardComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return g.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73679a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            ff.j jVar = ff.j.f30326a;
            String type = g.this.storedPaymentMethod.getType();
            if (type == null) {
                type = "";
            }
            g.this.analyticsManager.b(jVar.k(type));
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: StoredCardDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.card.internal.ui.StoredCardDelegate$initialize$1", f = "StoredCardDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lne/d;", "it", "Ll30/j0;", "<anonymous>", "(Lne/d;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends m implements p<CardComponentState, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f73681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f73682b;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // z30.p
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CardComponentState cardComponentState, Continuation<? super j0> continuation) {
            return ((e) create(cardComponentState, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = g.this.new e(continuation);
            eVar.f73682b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f73681a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l30.v.b(obj);
            g.this.r0((CardComponentState) this.f73682b);
            return j0.f45804a;
        }
    }

    public g(ef.v observerRepository, StoredPaymentMethod storedPaymentMethod, OrderRequest orderRequest, CardComponentParams componentParams, ff.b analyticsManager, bg.b cardEncryptor, kf.f publicKeyRepository, w<CardComponentState> submitHandler, te.b cardConfigDataGenerator, te.d cardValidationMapper, mf.d sdkDataProvider) {
        s.i(observerRepository, "observerRepository");
        s.i(storedPaymentMethod, "storedPaymentMethod");
        s.i(componentParams, "componentParams");
        s.i(analyticsManager, "analyticsManager");
        s.i(cardEncryptor, "cardEncryptor");
        s.i(publicKeyRepository, "publicKeyRepository");
        s.i(submitHandler, "submitHandler");
        s.i(cardConfigDataGenerator, "cardConfigDataGenerator");
        s.i(cardValidationMapper, "cardValidationMapper");
        s.i(sdkDataProvider, "sdkDataProvider");
        this.observerRepository = observerRepository;
        this.storedPaymentMethod = storedPaymentMethod;
        this.order = orderRequest;
        this.componentParams = componentParams;
        this.analyticsManager = analyticsManager;
        this.cardEncryptor = cardEncryptor;
        this.publicKeyRepository = publicKeyRepository;
        this.submitHandler = submitHandler;
        this.cardConfigDataGenerator = cardConfigDataGenerator;
        this.cardValidationMapper = cardValidationMapper;
        this.sdkDataProvider = sdkDataProvider;
        HashSet hashSetE = a1.e(new CardBrand(sf.d.BCMC));
        this.noCvcBrands = hashSetE;
        String brand = storedPaymentMethod.getBrand();
        CardBrand cardBrand = new CardBrand(brand == null ? "" : brand);
        this.cardType = cardBrand;
        this.storedDetectedCardTypes = new DetectedCardType(cardBrand, true, true, (getComponentParams().getStoredCVCVisibility() == ue.p.HIDE || hashSetE.contains(cardBrand)) ? Brand.d.HIDDEN : Brand.d.REQUIRED, Brand.d.REQUIRED, true, null, null, null);
        this.inputData = new CardInputData(null, null, null, null, null, null, null, null, null, false, null, null, 4095, null);
        b0<CardOutputData> b0VarA = r0.a(Y());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        b0<CardComponentState> b0VarA2 = r0.a(W(this, null, 1, null));
        this._componentStateFlow = b0VarA2;
        this.componentStateFlow = b0VarA2;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        b0<j> b0VarA3 = r0.a(null);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        this.submitFlow = i0();
        this.uiStateFlow = submitHandler.f();
        this.uiEventFlow = submitHandler.e();
    }

    private final CardComponentState S(CardOutputData outputData) {
        String strB = outputData.d().b();
        DetectedCardType detectedCardType = (DetectedCardType) kotlin.collections.u.u0(outputData.f());
        CardBrand cardBrand = detectedCardType != null ? detectedCardType.getCardBrand() : null;
        String str = this.publicKey;
        if (!outputData.x() || str == null) {
            return new CardComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), outputData.x(), str != null, cardBrand, "", null);
        }
        b.a aVar = new b.a();
        try {
            if (!l0()) {
                String strB2 = outputData.q().b();
                if (strB2.length() > 0) {
                    aVar.c(strB2);
                }
            }
            String strB3 = outputData.h().b();
            if (!r.q0(strB3)) {
                ExpiryDate expiryDateB = ExpiryDate.INSTANCE.b(strB3);
                aVar.d(String.valueOf(expiryDateB.getExpiryMonth()), String.valueOf(expiryDateB.getExpiryYear()));
            }
            return p0(this.cardEncryptor.a(aVar.a(), str), strB, cardBrand);
        } catch (EncryptionException e11) {
            ff.j jVar = ff.j.f30326a;
            String type = this.storedPaymentMethod.getType();
            if (type == null) {
                type = "";
            }
            this.analyticsManager.b(ff.j.f(jVar, type, ff.i.ENCRYPTION, null, null, 12, null));
            this.exceptionChannel.a(e11);
            return new CardComponentState(new PaymentComponentData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16376, null), false, true, cardBrand, "", null);
        }
    }

    static /* synthetic */ CardComponentState W(g gVar, CardOutputData cardOutputData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cardOutputData = gVar.b();
        }
        return gVar.S(cardOutputData);
    }

    private final CardOutputData Y() {
        CardInputData cardInputData = this.inputData;
        String cardNumber = cardInputData.getCardNumber();
        t.b bVar = t.b.f58004a;
        return new CardOutputData(new FieldState(cardNumber, bVar), new FieldState(cardInputData.getExpiryDate(), bVar), u0(cardInputData.getSecurityCode(), this.storedDetectedCardTypes), new FieldState(cardInputData.getHolderName(), bVar), new FieldState(cardInputData.getSocialSecurityNumber(), bVar), new FieldState(cardInputData.getKcpBirthDateOrTaxNumber(), bVar), new FieldState(cardInputData.getKcpCardPassword(), bVar), rl.b.f65950a.a(this.inputData.getAddress()), new FieldState(this.inputData.getInstallmentOption(), bVar), cardInputData.getIsStorePaymentMethodSwitchChecked(), m0(this.storedDetectedCardTypes.getCvcPolicy()), n0(this.storedDetectedCardTypes.getExpiryDatePolicy()), ue.j.HIDDEN, false, kotlin.collections.u.e(this.storedDetectedCardTypes), false, false, ol.b.NONE, kotlin.collections.u.n(), kotlin.collections.u.n(), null, null, false);
    }

    private final void d0() {
        o0 o0Var = this.coroutineScope;
        if (o0Var != null) {
            k.d(o0Var, null, null, new c(null), 3, null);
        }
    }

    private final String g0() {
        String id2 = this.storedPaymentMethod.getId();
        return id2 == null ? "ID_NOT_FOUND" : id2;
    }

    private final i70.g<CardComponentState> i0() {
        return i70.i.P(this.submitHandler.d(), new d(null));
    }

    private final void j0(o0 coroutineScope) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "initializeAnalytics", null);
        }
        this.analyticsManager.d(this, coroutineScope);
        ff.j jVar = ff.j.f30326a;
        String type = this.storedPaymentMethod.getType();
        if (type == null) {
            type = "";
        }
        this.analyticsManager.b(ff.j.h(jVar, type, Boolean.TRUE, null, this.cardConfigDataGenerator.a(getComponentParams(), true), 4, null));
    }

    private final void k0() {
        CardInputData cardInputData = this.inputData;
        String lastFour = this.storedPaymentMethod.getLastFour();
        if (lastFour == null) {
            lastFour = "";
        }
        cardInputData.l(lastFour);
        String expiryMonth = this.storedPaymentMethod.getExpiryMonth();
        String expiryYear = this.storedPaymentMethod.getExpiryYear();
        if (expiryMonth == null || r.q0(expiryMonth) || expiryYear == null || r.q0(expiryYear)) {
            sf.a aVar = sf.a.WARN;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = g.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Failed to parse stored expiry date", null);
            }
            this.inputData.m("");
        } else {
            this.inputData.m(wf.a.a(expiryMonth, expiryYear));
        }
        q0();
    }

    private final boolean l0() {
        return b().getCvcUIState() == ue.j.HIDDEN;
    }

    private final ue.j m0(Brand.d cvcPolicy) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "makeCvcUIState: " + cvcPolicy, null);
        }
        int i11 = b.f73676a[cvcPolicy.ordinal()];
        if (i11 == 1) {
            return ue.j.REQUIRED;
        }
        if (i11 == 2) {
            return ue.j.OPTIONAL;
        }
        if (i11 == 3) {
            return ue.j.HIDDEN;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final ue.j n0(Brand.d expiryDatePolicy) {
        return !expiryDatePolicy.c() ? ue.j.OPTIONAL : ue.j.REQUIRED;
    }

    private final PaymentComponentData<CardPaymentMethod> o0(CardPaymentMethod cardPaymentMethod) {
        return new PaymentComponentData<>(cardPaymentMethod, this.order, getComponentParams().getAmount(), null, getComponentParams().getShopperReference(), null, null, null, null, null, null, null, null, null, 16360, null);
    }

    private final CardComponentState p0(EncryptedCard encryptedCard, String cardNumber, CardBrand firstCardBrand) {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        String sDKVersion;
        sf.a aVar2;
        sf.b bVarA2;
        StringBuilder sb3;
        String strA = this.analyticsManager.a();
        mf.d dVar = this.sdkDataProvider;
        String sDKVersion2 = null;
        try {
            sDKVersion = ThreeDS2Service.INSTANCE.getSDKVersion();
        } catch (ClassNotFoundException e11) {
            e = e11;
            aVar = sf.a.WARN;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                bVarA = companion.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            sDKVersion = null;
        } catch (NoClassDefFoundError e12) {
            e = e12;
            aVar = sf.a.WARN;
            b.Companion companion2 = sf.b.INSTANCE;
            if (companion2.a().b(aVar)) {
                bVarA = companion2.a();
                sb2 = new StringBuilder();
                sb2.append("CO.");
                sb2.append("runCompileOnly");
                bVarA.a(aVar, sb2.toString(), "Class not found. Are you missing a dependency?", e);
            }
            sDKVersion = null;
        }
        CardPaymentMethod cardPaymentMethod = new CardPaymentMethod(CardPaymentMethod.PAYMENT_METHOD_TYPE, strA, dVar.a(sDKVersion), null, null, null, null, null, null, null, null, null, null, null, 16376, null);
        cardPaymentMethod.setStoredPaymentMethodId(g0());
        if (!l0()) {
            cardPaymentMethod.setEncryptedSecurityCode(encryptedCard.getEncryptedSecurityCode());
        }
        try {
            sDKVersion2 = ThreeDS2Service.INSTANCE.getSDKVersion();
        } catch (ClassNotFoundException e13) {
            e = e13;
            aVar2 = sf.a.WARN;
            b.Companion companion3 = sf.b.INSTANCE;
            if (companion3.a().b(aVar2)) {
                bVarA2 = companion3.a();
                sb3 = new StringBuilder();
                sb3.append("CO.");
                sb3.append("runCompileOnly");
                bVarA2.a(aVar2, sb3.toString(), "Class not found. Are you missing a dependency?", e);
            }
        } catch (NoClassDefFoundError e14) {
            e = e14;
            aVar2 = sf.a.WARN;
            b.Companion companion4 = sf.b.INSTANCE;
            if (companion4.a().b(aVar2)) {
                bVarA2 = companion4.a();
                sb3 = new StringBuilder();
                sb3.append("CO.");
                sb3.append("runCompileOnly");
                bVarA2.a(aVar2, sb3.toString(), "Class not found. Are you missing a dependency?", e);
            }
        }
        cardPaymentMethod.setThreeDS2SdkVersion(sDKVersion2);
        return new CardComponentState(o0(cardPaymentMethod), true, true, firstCardBrand, "", r.s1(cardNumber, 4));
    }

    private final void q0() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onInputDataChanged", null);
        }
        CardOutputData cardOutputDataY = Y();
        this._outputDataFlow.a(cardOutputDataY);
        t0(cardOutputDataY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(CardComponentState cardComponentState) {
        if (cardComponentState.isValid()) {
            this.submitHandler.i(cardComponentState);
        }
    }

    private final FieldState<String> u0(String securityCode, DetectedCardType detectedCardType) {
        return this.cardValidationMapper.c(securityCode, we.h.f84098a.e(securityCode, detectedCardType, m0(detectedCardType.getCvcPolicy())));
    }

    @Override // ol.a
    public AddressOutputData J() {
        return this._outputDataFlow.getValue().getAddressState();
    }

    @Override // ol.g
    public boolean T() {
        return o() && getComponentParams().getIsSubmitButtonVisible();
    }

    @Override // te.c
    public void a(l<? super CardInputData, j0> update) {
        s.i(update, "update");
        update.invoke(this.inputData);
        q0();
    }

    @Override // te.c
    public CardOutputData b() {
        return this._outputDataFlow.getValue();
    }

    @Override // ol.a
    public i70.g<AddressOutputData> b0() {
        return r0.a(this._outputDataFlow.getValue().getAddressState());
    }

    @Override // te.c
    public i70.g<CardOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // nf.b
    /* JADX INFO: renamed from: e0, reason: from getter */
    public CardComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.b
    public void f() {
        s0();
        this.coroutineScope = null;
        this.analyticsManager.c(this);
    }

    public i70.g<CardComponentState> f0() {
        return this.componentStateFlow;
    }

    public i70.g<CardComponentState> h0() {
        return this.submitFlow;
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // ol.g
    public void l() {
        this.submitHandler.i(this._componentStateFlow.getValue());
    }

    @Override // te.c, ol.c
    public void n(df.e addressLookupCallback) {
        s.i(addressLookupCallback, "addressLookupCallback");
    }

    @Override // ol.g
    public boolean o() {
        return this._viewFlow.getValue() instanceof ol.f;
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.submitHandler.g(coroutineScope, f0());
        j0(coroutineScope);
        k0();
        d0();
        if (l0()) {
            i70.i.K(i70.i.P(f0(), new e(null)), coroutineScope);
        } else {
            this._viewFlow.a(a.c.f73568b);
        }
    }

    @Override // nf.e
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, l<? super ef.s<CardComponentState>, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(f0(), w(), h0(), lifecycleOwner, coroutineScope, callback);
    }

    public void s0() {
        this.observerRepository.b();
    }

    @Override // te.c
    public boolean t() {
        return false;
    }

    public final void t0(CardOutputData outputData) {
        s.i(outputData, "outputData");
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = g.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "updateComponentState", null);
        }
        this._componentStateFlow.a(S(outputData));
    }

    @Override // te.c, ol.c
    public void u(df.f addressLookupResult) {
        s.i(addressLookupResult, "addressLookupResult");
    }

    @Override // te.c, ol.c
    public void v(List<LookupAddress> options) {
        s.i(options, "options");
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
    }

    @Override // ol.b0
    public i70.g<v> z() {
        return this.uiStateFlow;
    }

    @Override // te.c
    public void F() {
    }

    @Override // te.c
    public void M(l<? super String, j0> listener) {
    }

    @Override // te.c
    public void V(boolean didDisplay) {
    }

    @Override // te.c
    public void a0(l<? super List<BinLookupData>, j0> listener) {
    }

    @Override // te.c
    public void c0(boolean isAvailable) {
    }

    @Override // te.c
    public void G(int resultCode, String pan, Integer expiryMonth, Integer expiryYear) {
    }
}
