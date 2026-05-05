package com.adyen.checkout.dropin.internal.ui;

import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import androidx.appcompat.app.b;
import androidx.fragment.app.FragmentManager;
import androidx.view.C1418y;
import androidx.view.ComponentActivity;
import androidx.view.Lifecycle;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStore;
import androidx.view.f1;
import androidx.view.q0;
import androidx.view.viewmodel.CreationExtras;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.BalanceResult;
import com.adyen.checkout.components.core.OrderRequest;
import com.adyen.checkout.components.core.OrderResponse;
import com.adyen.checkout.components.core.PaymentMethod;
import com.adyen.checkout.components.core.StoredPaymentMethod;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.dropin.a;
import com.adyen.checkout.dropin.b;
import com.adyen.checkout.dropin.c;
import com.adyen.checkout.dropin.d;
import com.adyen.checkout.dropin.f;
import com.adyen.checkout.dropin.internal.ui.DropInActivity;
import com.adyen.checkout.dropin.internal.ui.f;
import com.adyen.checkout.dropin.internal.ui.i;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import df.LookupAddress;
import eg.ErrorDialog;
import eg.a;
import ig.a;
import java.util.List;
import java.util.Locale;
import kg.GiftCardPaymentConfirmationData;
import kg.a;
import kg.b;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import l30.j0;
import ne.BinLookupData;
import sf.b;
import tk.CheckoutSession;
import tk.SessionPaymentResult;
import xg.GiftCardComponentState;

/* JADX INFO: compiled from: DropInActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\b\u0004*\u0002Û\u0001\b\u0000\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0002Â\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u001b\u0010\u0016\u001a\u00020\u00072\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\"\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0014¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0014¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020 H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0007H\u0016¢\u0006\u0004\b1\u0010\u0004J\u0017\u00104\u001a\u00020\u00072\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u0010\u0004J\u0017\u00107\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010\u0004J\u000f\u0010:\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\u0004J\u000f\u0010;\u001a\u00020\u0007H\u0016¢\u0006\u0004\b;\u0010\u0004J\u0017\u0010=\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u001cH\u0016¢\u0006\u0004\b=\u0010>J\u001d\u0010B\u001a\u00020\u00072\f\u0010A\u001a\b\u0012\u0004\u0012\u00020@0?H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u001cH\u0016¢\u0006\u0004\bE\u0010>J\u0017\u0010H\u001a\u00020 2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020 H\u0002¢\u0006\u0004\bJ\u0010KJ\u001b\u0010M\u001a\u0004\u0018\u00010\u00052\b\u0010L\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0007H\u0002¢\u0006\u0004\bO\u0010\u0004J\u000f\u0010P\u001a\u00020\u0007H\u0002¢\u0006\u0004\bP\u0010\u0004J\u001f\u0010R\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020 H\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0007H\u0002¢\u0006\u0004\bT\u0010\u0004J\u000f\u0010U\u001a\u00020\u0007H\u0002¢\u0006\u0004\bU\u0010\u0004J\u001f\u0010Y\u001a\u00020\u00072\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020 H\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020_H\u0002¢\u0006\u0004\b`\u0010aJ\u0017\u0010c\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020bH\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010f\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020eH\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020hH\u0002¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020kH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010o\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020nH\u0002¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020qH\u0002¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020tH\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010y\u001a\u00020\u00072\u0006\u0010x\u001a\u00020wH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010|\u001a\u00020\u00072\u0006\u0010\\\u001a\u00020{H\u0002¢\u0006\u0004\b|\u0010}J\u001a\u0010\u0080\u0001\u001a\u00020\u00072\u0006\u0010\u007f\u001a\u00020~H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001b\u0010\u0083\u0001\u001a\u00020\u00072\u0007\u0010\u007f\u001a\u00030\u0082\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001a\u0010\u0086\u0001\u001a\u00020\u00072\u0007\u0010\u0085\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0005\b\u0086\u0001\u0010>J\u001c\u0010\u0088\u0001\u001a\u00020\u00072\b\u0010\u0085\u0001\u001a\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u008a\u0001\u0010\u0004J\u0019\u0010\u008b\u0001\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0005\b\u008b\u0001\u0010>J\u0011\u0010\u008c\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u008c\u0001\u0010\u0004J\u0019\u0010\u008d\u0001\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0005\b\u008d\u0001\u0010\u0011J\u001a\u0010\u008e\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0019\u0010\u0090\u0001\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0005\b\u0090\u0001\u0010\u0011J\u0015\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u00020\u0007H\u0002¢\u0006\u0005\b\u0094\u0001\u0010\u0004J\u001c\u0010\u0097\u0001\u001a\u00020\u00072\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001c\u0010\u009a\u0001\u001a\u00020\u00072\b\u0010\u0096\u0001\u001a\u00030\u0099\u0001H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001c\u0010\u009e\u0001\u001a\u00020\u00072\b\u0010\u009d\u0001\u001a\u00030\u009c\u0001H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001a\u0010¡\u0001\u001a\u00020\u00072\u0007\u0010 \u0001\u001a\u00020\u001cH\u0002¢\u0006\u0005\b¡\u0001\u0010>J\u001e\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00012\u0007\u0010 \u0001\u001a\u00020\u001cH\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001b\u0010¦\u0001\u001a\u00020\u00072\u0007\u0010¥\u0001\u001a\u00020 H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0017\u0010©\u0001\u001a\u00020\u0007*\u00030¨\u0001H\u0002¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u001c\u0010\u00ad\u0001\u001a\u00020\u00072\b\u0010¬\u0001\u001a\u00030«\u0001H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001c\u0010±\u0001\u001a\u00020\u00072\b\u0010°\u0001\u001a\u00030¯\u0001H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001b\u0010´\u0001\u001a\u00020\u00072\u0007\u0010A\u001a\u00030³\u0001H\u0002¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001b\u0010·\u0001\u001a\u00020\u00072\u0007\u0010W\u001a\u00030¶\u0001H\u0002¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001a\u0010º\u0001\u001a\u00020\u00072\u0007\u0010¹\u0001\u001a\u00020\u001cH\u0002¢\u0006\u0005\bº\u0001\u0010>J4\u0010¿\u0001\u001a\u00020\u00072\u0007\u0010»\u0001\u001a\u00020\u001c2\u0007\u0010¼\u0001\u001a\u00020\u001c2\u000e\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070½\u0001H\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001R!\u0010Æ\u0001\u001a\u00030Á\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0018\u0010Ì\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bË\u0001\u0010RR\u001f\u0010Ï\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001b\u0010Ò\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u001b\u0010Õ\u0001\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001a\u0010Ú\u0001\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bH\u0010Ù\u0001R\u0017\u0010Ý\u0001\u001a\u00030Û\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0016\u0010Ü\u0001¨\u0006Þ\u0001"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/DropInActivity;", "Landroidx/appcompat/app/c;", "Lcom/adyen/checkout/dropin/internal/ui/f$a;", "<init>", "()V", "Landroid/content/Context;", "newBase", "Ll30/j0;", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onStart", "onStop", "Ldf/o;", "paymentComponentState", "i", "(Ldf/o;)V", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionComponentData", "j", "(Lcom/adyen/checkout/components/core/ActionComponentData;)V", "", "dialogTitle", "errorMessage", "reason", "", "terminate", "s", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "onResume", "onDestroy", "r", "w", "Lcom/adyen/checkout/components/core/StoredPaymentMethod;", "storedPaymentMethod", "fromPreselected", "k", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;Z)V", "Lcom/adyen/checkout/components/core/PaymentMethod;", "paymentMethod", "x", "(Lcom/adyen/checkout/components/core/PaymentMethod;)V", "u", "Lxg/d;", "giftCardComponentState", "v", "(Lxg/d;)V", "q", "t", "(Lcom/adyen/checkout/components/core/StoredPaymentMethod;)V", "n", "l", "p", "binValue", "o", "(Ljava/lang/String;)V", "", "Lne/b;", "data", "y", "(Ljava/util/List;)V", "query", "m", "Ldf/n;", "lookupAddress", "h", "(Ldf/n;)Z", "D0", "()Z", "baseContext", "Y", "(Landroid/content/Context;)Landroid/content/Context;", "O0", "P0", "terminateDropIn", "Z", "(Ljava/lang/String;Z)V", "y0", "G0", "Lcom/adyen/checkout/components/core/OrderRequest;", "order", "isDropInCancelledByUser", "F0", "(Lcom/adyen/checkout/components/core/OrderRequest;Z)V", "Leg/c;", "dropInServiceResult", "p0", "(Leg/c;)V", "Lcom/adyen/checkout/dropin/b;", "k0", "(Lcom/adyen/checkout/dropin/b;)V", "Lcom/adyen/checkout/dropin/a;", "j0", "(Lcom/adyen/checkout/dropin/a;)V", "Lcom/adyen/checkout/dropin/c;", "l0", "(Lcom/adyen/checkout/dropin/c;)V", "Lcom/adyen/checkout/dropin/d;", "m0", "(Lcom/adyen/checkout/dropin/d;)V", "Leg/a;", "o0", "(Leg/a;)V", "Lcom/adyen/checkout/dropin/f;", "n0", "(Lcom/adyen/checkout/dropin/f;)V", "Leg/g;", "q0", "(Leg/g;)V", "Lcom/adyen/checkout/dropin/b$c;", "s0", "(Lcom/adyen/checkout/dropin/b$c;)V", "Lcom/adyen/checkout/components/core/action/Action;", "action", "e0", "(Lcom/adyen/checkout/components/core/action/Action;)V", "Lcom/adyen/checkout/dropin/b$e;", "w0", "(Lcom/adyen/checkout/dropin/b$e;)V", "Leg/a$b;", "lookupResult", "h0", "(Leg/a$b;)V", "Leg/a$a;", "g0", "(Leg/a$a;)V", "result", "H0", "Ltk/d;", "I0", "(Ltk/d;)V", "R0", "S0", "Q0", "u0", "B0", "(Landroid/content/Intent;)Z", "f0", "Lcom/adyen/checkout/dropin/internal/ui/a;", "c0", "()Lcom/adyen/checkout/dropin/internal/ui/a;", "A0", "Lkg/a;", "event", "r0", "(Lkg/a;)V", "Lkg/a$e;", "E0", "(Lkg/a$e;)V", "Lkg/b;", "destination", "C0", "(Lkg/b;)V", "tag", "z0", "Landroidx/fragment/app/o;", "d0", "(Ljava/lang/String;)Landroidx/fragment/app/o;", "showLoading", "J0", "(Z)V", "Landroidx/fragment/app/FragmentManager;", "a0", "(Landroidx/fragment/app/FragmentManager;)V", "Lcom/adyen/checkout/components/core/BalanceResult;", "balanceResult", "i0", "(Lcom/adyen/checkout/components/core/BalanceResult;)V", "Lcom/adyen/checkout/dropin/internal/ui/i$b;", "fullPayment", "t0", "(Lcom/adyen/checkout/dropin/internal/ui/i$b;)V", "Lkg/i;", "N0", "(Lkg/i;)V", "Lcom/adyen/checkout/components/core/OrderResponse;", "v0", "(Lcom/adyen/checkout/components/core/OrderResponse;)V", "id", "x0", OTUXParamsKeys.OT_UX_TITLE, "message", "Lkotlin/Function0;", "onDismiss", "K0", "(Ljava/lang/String;Ljava/lang/String;Lz30/a;)V", "Lcom/adyen/checkout/dropin/internal/ui/g;", "a", "Ll30/m;", "b0", "()Lcom/adyen/checkout/dropin/internal/ui/g;", "dropInViewModel", "Lig/b;", "b", "Lig/b;", "dropInService", "c", "serviceBound", "d", "Ldf/o;", "paymentDataQueue", "e", "Lcom/adyen/checkout/components/core/ActionComponentData;", "actionDataQueue", "f", "Lxg/d;", "balanceDataQueue", "g", "Ll30/j0;", "orderDataQueue", "Lcom/adyen/checkout/components/core/OrderRequest;", "orderCancellationQueue", "com/adyen/checkout/dropin/internal/ui/DropInActivity$d", "Lcom/adyen/checkout/dropin/internal/ui/DropInActivity$d;", "serviceConnection", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class DropInActivity extends androidx.appcompat.app.c implements f.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ig.b dropInService;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean serviceBound;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private df.o<?> paymentDataQueue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ActionComponentData actionDataQueue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private GiftCardComponentState balanceDataQueue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private j0 orderDataQueue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private OrderRequest orderCancellationQueue;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l30.m dropInViewModel = new f1(o0.c(com.adyen.checkout.dropin.internal.ui.g.class), new f(this), new b(), new g(null, this));

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final d serviceConnection = new d();

    /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.DropInActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DropInActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/adyen/checkout/dropin/internal/ui/DropInActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ldf/i;", "checkoutConfiguration", "Ltk/a;", "checkoutSession", "Landroid/content/ComponentName;", "service", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ldf/i;Ltk/a;Landroid/content/ComponentName;)Landroid/content/Intent;", "", "ACTION_FRAGMENT_TAG", "Ljava/lang/String;", "COMPONENT_FRAGMENT_TAG", "GIFT_CARD_PAYMENT_CONFIRMATION_FRAGMENT_TAG", "LOADING_FRAGMENT_TAG", "PAYMENT_METHODS_LIST_FRAGMENT_TAG", "PRESELECTED_PAYMENT_METHOD_FRAGMENT_TAG", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, df.i checkoutConfiguration, CheckoutSession checkoutSession, ComponentName service) {
            kotlin.jvm.internal.s.i(context, "context");
            kotlin.jvm.internal.s.i(checkoutConfiguration, "checkoutConfiguration");
            kotlin.jvm.internal.s.i(checkoutSession, "checkoutSession");
            kotlin.jvm.internal.s.i(service, "service");
            Intent intent = new Intent(context, (Class<?>) DropInActivity.class);
            jg.p.f42136a.c(intent, checkoutConfiguration, checkoutSession, service);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DropInActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/ViewModelProvider$Factory;", "a", "()Landroidx/lifecycle/ViewModelProvider$Factory;"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.a<ViewModelProvider.Factory> {
        b() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelProvider.Factory invoke() {
            return new jg.s(DropInActivity.this, null, 2, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: DropInActivity.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInActivity$initObservers$1", f = "DropInActivity.kt", l = {559}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13539a;

        /* JADX INFO: compiled from: DropInActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInActivity$initObservers$1$1", f = "DropInActivity.kt", l = {560}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13541a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ DropInActivity f13542b;

            /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.DropInActivity$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DropInActivity.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkg/a;", "it", "Ll30/j0;", "c", "(Lkg/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
            static final class C0215a<T> implements i70.h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ DropInActivity f13543a;

                C0215a(DropInActivity dropInActivity) {
                    this.f13543a = dropInActivity;
                }

                @Override // i70.h
                /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                public final Object emit(kg.a aVar, Continuation<? super j0> continuation) {
                    this.f13543a.r0(aVar);
                    return j0.f45804a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(DropInActivity dropInActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13542b = dropInActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f13542b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f13541a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    i70.g<kg.a> gVarN = this.f13542b.b0().N();
                    C0215a c0215a = new C0215a(this.f13542b);
                    this.f13541a = 1;
                    if (gVarN.collect(c0215a, this) == objF) {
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

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return DropInActivity.this.new c(continuation);
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f13539a;
            if (i11 == 0) {
                l30.v.b(obj);
                DropInActivity dropInActivity = DropInActivity.this;
                Lifecycle.State state = Lifecycle.State.STARTED;
                a aVar = new a(dropInActivity, null);
                this.f13539a = 1;
                if (q0.b(dropInActivity, state, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: DropInActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/adyen/checkout/dropin/internal/ui/DropInActivity$d", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "className", "Landroid/os/IBinder;", "binder", "Ll30/j0;", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "drop-in_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d implements ServiceConnection {

        /* JADX INFO: compiled from: DropInActivity.kt */
        @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInActivity$serviceConnection$1$onServiceConnected$2", f = "DropInActivity.kt", l = {R.styleable.AppCompatTheme_spinnerStyle}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
        static final class a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super j0>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13545a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ DropInActivity f13546b;

            /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.DropInActivity$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DropInActivity.kt */
            @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.dropin.internal.ui.DropInActivity$serviceConnection$1$onServiceConnected$2$1", f = "DropInActivity.kt", l = {101}, m = "invokeSuspend")
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
            static final class C0216a extends kotlin.coroutines.jvm.internal.m implements z30.p<f70.o0, Continuation<? super j0>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f13547a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ DropInActivity f13548b;

                /* JADX INFO: renamed from: com.adyen.checkout.dropin.internal.ui.DropInActivity$d$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DropInActivity.kt */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Leg/c;", "it", "Ll30/j0;", "a", "(Leg/c;)V"}, k = 3, mv = {1, 9, 0})
                static final class C0217a extends kotlin.jvm.internal.u implements z30.l<eg.c, j0> {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ DropInActivity f13549b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0217a(DropInActivity dropInActivity) {
                        super(1);
                        this.f13549b = dropInActivity;
                    }

                    public final void a(eg.c it) {
                        kotlin.jvm.internal.s.i(it, "it");
                        this.f13549b.p0(it);
                    }

                    @Override // z30.l
                    public /* bridge */ /* synthetic */ j0 invoke(eg.c cVar) {
                        a(cVar);
                        return j0.f45804a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0216a(DropInActivity dropInActivity, Continuation<? super C0216a> continuation) {
                    super(2, continuation);
                    this.f13548b = dropInActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                    return new C0216a(this.f13548b, continuation);
                }

                @Override // z30.p
                public final Object invoke(f70.o0 o0Var, Continuation<? super j0> continuation) {
                    return ((C0216a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objF = q30.b.f();
                    int i11 = this.f13547a;
                    if (i11 == 0) {
                        l30.v.b(obj);
                        ig.b bVar = this.f13548b.dropInService;
                        if (bVar != null) {
                            C0217a c0217a = new C0217a(this.f13548b);
                            this.f13547a = 1;
                            if (bVar.a(c0217a, this) == objF) {
                                return objF;
                            }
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(DropInActivity dropInActivity, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f13546b = dropInActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
                return new a(this.f13546b, continuation);
            }

            @Override // z30.p
            public final Object invoke(f70.o0 o0Var, Continuation<? super j0> continuation) {
                return ((a) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objF = q30.b.f();
                int i11 = this.f13545a;
                if (i11 == 0) {
                    l30.v.b(obj);
                    DropInActivity dropInActivity = this.f13546b;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    C0216a c0216a = new C0216a(dropInActivity, null);
                    this.f13545a = 1;
                    if (q0.b(dropInActivity, state, c0216a, this) == objF) {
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

        d() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder binder) {
            kotlin.jvm.internal.s.i(className, "className");
            kotlin.jvm.internal.s.i(binder, "binder");
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = d.class.getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "onServiceConnected", null);
            }
            a.b bVar = binder instanceof a.b ? (a.b) binder : null;
            if (bVar == null) {
                return;
            }
            DropInActivity.this.dropInService = bVar.a();
            DropInActivity.this.b0().i0();
            f70.k.d(C1418y.a(DropInActivity.this), null, null, new a(DropInActivity.this, null), 3, null);
            df.o<?> oVar = DropInActivity.this.paymentDataQueue;
            if (oVar != null) {
                DropInActivity dropInActivity = DropInActivity.this;
                if (companion.a().b(aVar)) {
                    String name2 = d.class.getName();
                    kotlin.jvm.internal.s.f(name2);
                    String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC12.length() != 0) {
                        name2 = x60.r.I0(strC12, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name2, "Sending queued payment request", null);
                }
                dropInActivity.i(oVar);
                dropInActivity.paymentDataQueue = null;
            }
            ActionComponentData actionComponentData = DropInActivity.this.actionDataQueue;
            if (actionComponentData != null) {
                DropInActivity dropInActivity2 = DropInActivity.this;
                if (companion.a().b(aVar)) {
                    String name3 = d.class.getName();
                    kotlin.jvm.internal.s.f(name3);
                    String strC13 = x60.r.c1(x60.r.g1(name3, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC13.length() != 0) {
                        name3 = x60.r.I0(strC13, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name3, "Sending queued action request", null);
                }
                dropInActivity2.j(actionComponentData);
                dropInActivity2.actionDataQueue = null;
            }
            GiftCardComponentState giftCardComponentState = DropInActivity.this.balanceDataQueue;
            if (giftCardComponentState != null) {
                DropInActivity dropInActivity3 = DropInActivity.this;
                if (companion.a().b(aVar)) {
                    String name4 = d.class.getName();
                    kotlin.jvm.internal.s.f(name4);
                    String strC14 = x60.r.c1(x60.r.g1(name4, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC14.length() != 0) {
                        name4 = x60.r.I0(strC14, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name4, "Sending queued action request", null);
                }
                dropInActivity3.v(giftCardComponentState);
                dropInActivity3.balanceDataQueue = null;
            }
            if (DropInActivity.this.orderDataQueue != null) {
                DropInActivity dropInActivity4 = DropInActivity.this;
                if (companion.a().b(aVar)) {
                    String name5 = d.class.getName();
                    kotlin.jvm.internal.s.f(name5);
                    String strC15 = x60.r.c1(x60.r.g1(name5, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC15.length() != 0) {
                        name5 = x60.r.I0(strC15, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name5, "Sending queued order request", null);
                }
                dropInActivity4.G0();
                dropInActivity4.orderDataQueue = null;
            }
            OrderRequest orderRequest = DropInActivity.this.orderCancellationQueue;
            if (orderRequest != null) {
                DropInActivity dropInActivity5 = DropInActivity.this;
                if (companion.a().b(aVar)) {
                    String name6 = d.class.getName();
                    kotlin.jvm.internal.s.f(name6);
                    String strC16 = x60.r.c1(x60.r.g1(name6, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC16.length() != 0) {
                        name6 = x60.r.I0(strC16, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name6, "Sending queued cancel order request", null);
                }
                dropInActivity5.F0(orderRequest, true);
                dropInActivity5.orderCancellationQueue = null;
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName className) {
            kotlin.jvm.internal.s.i(className, "className");
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = d.class.getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "onServiceDisconnected", null);
            }
            DropInActivity.this.serviceBound = false;
            DropInActivity.this.dropInService = null;
        }
    }

    /* JADX INFO: compiled from: DropInActivity.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class e extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f13551c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f13552d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, boolean z11) {
            super(0);
            this.f13551c = str;
            this.f13552d = z11;
        }

        public final void a() {
            DropInActivity.this.Z(this.f13551c, this.f13552d);
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/ViewModelStore;", "a", "()Landroidx/lifecycle/ViewModelStore;"}, k = 3, mv = {1, 9, 0})
    public static final class f extends kotlin.jvm.internal.u implements z30.a<ViewModelStore> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f13553b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ComponentActivity componentActivity) {
            super(0);
            this.f13553b = componentActivity;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ViewModelStore invoke() {
            return this.f13553b.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/d1;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "a", "()Landroidx/lifecycle/viewmodel/CreationExtras;"}, k = 3, mv = {1, 9, 0})
    public static final class g extends kotlin.jvm.internal.u implements z30.a<CreationExtras> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z30.a f13554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ComponentActivity f13555c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(z30.a aVar, ComponentActivity componentActivity) {
            super(0);
            this.f13554b = aVar;
            this.f13555c = componentActivity;
        }

        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            z30.a aVar = this.f13554b;
            return (aVar == null || (creationExtras = (CreationExtras) aVar.invoke()) == null) ? this.f13555c.getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    private final void A0() {
        f70.k.d(C1418y.a(this), null, null, new c(null), 3, null);
    }

    private final boolean B0(Intent intent) {
        sf.a aVar;
        sf.b bVarA;
        StringBuilder sb2;
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(dm.c.f24381a.a(intent));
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
            boolValueOf = null;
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
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    private final void C0(kg.b destination) {
        if (destination instanceof b.a) {
            N0(((b.a) destination).a());
            return;
        }
        if (destination instanceof b.C0637b) {
            x(((b.C0637b) destination).getPaymentMethod());
        } else if (destination instanceof b.c) {
            w();
        } else if (destination instanceof b.d) {
            r();
        }
    }

    private final boolean D0() {
        return d0("PRESELECTED_PAYMENT_METHOD_FRAGMENT") == null && d0("PAYMENT_METHODS_LIST_FRAGMENT") == null && d0("COMPONENT_DIALOG_FRAGMENT") == null && d0("ACTION_DIALOG_FRAGMENT") == null && d0("GIFT_CARD_PAYMENT_CONFIRMATION_FRAGMENT") == null;
    }

    private final void E0(a.SessionServiceConnected event) {
        ig.b bVar = this.dropInService;
        ig.c cVar = bVar instanceof ig.c ? (ig.c) bVar : null;
        if (cVar != null) {
            cVar.d(event.getSessionModel(), event.getClientKey(), event.getEnvironment(), event.getIsFlowTakenOver(), event.getAnalyticsManager());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(OrderRequest order, boolean isDropInCancelledByUser) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "requestCancelOrderCall", null);
        }
        if (this.dropInService != null) {
            b0().x0(true);
            J0(true);
            ig.b bVar = this.dropInService;
            if (bVar != null) {
                bVar.h(order, isDropInCancelledByUser);
                return;
            }
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        if (companion.a().b(aVar2)) {
            String name2 = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name2);
            String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = x60.r.I0(strC12, "Kt");
            }
            companion.a().a(aVar2, "CO." + name2, "requestOrdersCall - service is disconnected", null);
        }
        this.orderCancellationQueue = order;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "requestOrdersCall", null);
        }
        if (this.dropInService != null) {
            b0().x0(true);
            J0(true);
            ig.b bVar = this.dropInService;
            if (bVar != null) {
                bVar.g();
                return;
            }
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        if (companion.a().b(aVar2)) {
            String name2 = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name2);
            String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = x60.r.I0(strC12, "Kt");
            }
            companion.a().a(aVar2, "CO." + name2, "requestOrdersCall - service is disconnected", null);
        }
        this.orderDataQueue = j0.f45804a;
    }

    private final void H0(String result) {
        Intent intentPutExtra = new Intent().putExtra("payment_result", result);
        kotlin.jvm.internal.s.h(intentPutExtra, "putExtra(...)");
        setResult(-1, intentPutExtra);
        R0();
    }

    private final void I0(SessionPaymentResult result) {
        Intent intentPutExtra = new Intent().putExtra("session_payment_result", result);
        kotlin.jvm.internal.s.h(intentPutExtra, "putExtra(...)");
        setResult(-1, intentPutExtra);
        R0();
    }

    private final void J0(boolean showLoading) {
        androidx.fragment.app.o oVarD0 = d0("LOADING_DIALOG_FRAGMENT");
        if (showLoading) {
            if (oVarD0 != null || getSupportFragmentManager().L0()) {
                return;
            }
            m.INSTANCE.a().show(getSupportFragmentManager(), "LOADING_DIALOG_FRAGMENT");
            return;
        }
        if (oVarD0 == null) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            kotlin.jvm.internal.s.h(supportFragmentManager, "getSupportFragmentManager(...)");
            a0(supportFragmentManager);
        }
        androidx.fragment.app.o oVarD02 = d0("LOADING_DIALOG_FRAGMENT");
        if (oVarD02 != null) {
            oVarD02.dismiss();
        }
    }

    private final void K0(String title, String message, final z30.a<j0> onDismiss) {
        new b.a(this).q(title).i(message).k(new DialogInterface.OnDismissListener() { // from class: jg.k
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                DropInActivity.L0(onDismiss, dialogInterface);
            }
        }).m(kl.h.f44854h, new DialogInterface.OnClickListener() { // from class: jg.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                DropInActivity.M0(dialogInterface, i11);
            }
        }).s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(z30.a onDismiss, DialogInterface dialogInterface) {
        kotlin.jvm.internal.s.i(onDismiss, "$onDismiss");
        onDismiss.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }

    private final void N0(GiftCardPaymentConfirmationData data) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "showGiftCardPaymentConfirmationDialog", null);
        }
        y0();
        k.INSTANCE.a(data).show(getSupportFragmentManager(), "GIFT_CARD_PAYMENT_CONFIRMATION_FRAGMENT");
    }

    private final void O0() {
        if (ig.a.INSTANCE.a(this, this.serviceConnection, b0().getServiceComponentName(), b0().M().getAdditionalDataForDropInService())) {
            this.serviceBound = true;
            return;
        }
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "Error binding to " + b0().getServiceComponentName().getClassName() + ". The system couldn't find the service or your client doesn't have permission to bind to it", null);
        }
    }

    private final void P0() {
        if (this.serviceBound) {
            ig.a.INSTANCE.b(this, this.serviceConnection);
            this.serviceBound = false;
        }
    }

    private final void Q0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "terminate", null);
        }
        P0();
        finish();
    }

    private final void R0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "terminateSuccessfully", null);
        }
        Q0();
    }

    private final void S0(String reason) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "terminateWithError", null);
        }
        Intent intentPutExtra = new Intent().putExtra("error_reason", reason);
        kotlin.jvm.internal.s.h(intentPutExtra, "putExtra(...)");
        setResult(0, intentPutExtra);
        Q0();
    }

    private final Context Y(Context baseContext) {
        if (baseContext == null) {
            return null;
        }
        Locale localeA = lg.a.f48336a.a(baseContext);
        return localeA == null ? baseContext : pf.f.b(baseContext, localeA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(String reason, boolean terminateDropIn) {
        if (terminateDropIn) {
            S0(reason);
        }
    }

    private final void a0(FragmentManager fragmentManager) {
        try {
            fragmentManager.h0();
        } catch (IllegalStateException e11) {
            sf.a aVar = sf.a.WARN;
            if (sf.b.INSTANCE.a().b(aVar)) {
                String name = fragmentManager.getClass().getName();
                kotlin.jvm.internal.s.f(name);
                String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = x60.r.I0(strC1, "Kt");
                }
                sf.b.INSTANCE.a().a(aVar, "CO." + name, "Executing pending transactions failed", e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.adyen.checkout.dropin.internal.ui.g b0() {
        return (com.adyen.checkout.dropin.internal.ui.g) this.dropInViewModel.getValue();
    }

    private final a c0() {
        androidx.fragment.app.o oVarD0 = d0("ACTION_DIALOG_FRAGMENT");
        if (oVarD0 instanceof a) {
            return (a) oVarD0;
        }
        return null;
    }

    private final androidx.fragment.app.o d0(String tag) {
        return (androidx.fragment.app.o) getSupportFragmentManager().findFragmentByTag(tag);
    }

    private final void e0(Action action) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "showActionDialog", null);
        }
        a aVarC0 = c0();
        if (aVarC0 != null) {
            aVarC0.P(action);
        } else {
            y0();
            a.INSTANCE.a(action, b0().getCheckoutConfiguration()).show(getSupportFragmentManager(), "ACTION_DIALOG_FRAGMENT");
        }
    }

    private final void f0(Intent intent) {
        a aVarC0 = c0();
        if (aVarC0 != null) {
            aVarC0.R(intent);
            return;
        }
        sf.a aVar = sf.a.ERROR;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "ActionComponentDialogFragment is not loaded", null);
        }
    }

    private final void g0(a.C0378a lookupResult) {
        b0().e0(lookupResult.d());
    }

    private final void h0(a.b lookupResult) {
        b0().f0(lookupResult.d());
    }

    private final void i0(BalanceResult balanceResult) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "handleBalanceResult", null);
        }
        i iVarW = b0().W(balanceResult);
        sf.a aVar2 = sf.a.DEBUG;
        if (companion.a().b(aVar2)) {
            String name2 = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name2);
            String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = x60.r.I0(strC12, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar2, "CO." + name2, "handleBalanceResult: " + iVarW.getClass().getSimpleName(), null);
        }
        if (iVarW instanceof i.a) {
            i.a aVar3 = (i.a) iVarW;
            String string = getString(aVar3.getErrorMessage());
            kotlin.jvm.internal.s.h(string, "getString(...)");
            s(null, string, aVar3.getReason(), aVar3.getTerminateDropIn());
            return;
        }
        if (iVarW instanceof i.b) {
            t0((i.b) iVarW);
        } else if (iVarW instanceof i.c) {
            G0();
        } else if (iVarW instanceof i.d) {
            n();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void j0(com.adyen.checkout.dropin.a dropInServiceResult) {
        if (dropInServiceResult instanceof a.C0213a) {
            i0(((a.C0213a) dropInServiceResult).getBalance());
        } else if (dropInServiceResult instanceof a.b) {
            q0((eg.g) dropInServiceResult);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void k0(com.adyen.checkout.dropin.b dropInServiceResult) {
        if (dropInServiceResult instanceof b.c) {
            s0((b.c) dropInServiceResult);
            return;
        }
        if (dropInServiceResult instanceof b.a) {
            e0(((b.a) dropInServiceResult).getAction());
            return;
        }
        if (dropInServiceResult instanceof b.e) {
            w0((b.e) dropInServiceResult);
        } else if (dropInServiceResult instanceof b.C0214b) {
            q0((eg.g) dropInServiceResult);
        } else if (dropInServiceResult instanceof b.d) {
            b0().l0(((b.d) dropInServiceResult).d());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void l0(com.adyen.checkout.dropin.c dropInServiceResult) {
        if (dropInServiceResult instanceof c.b) {
            v0(((c.b) dropInServiceResult).getOrder());
        } else if (dropInServiceResult instanceof c.a) {
            q0((eg.g) dropInServiceResult);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void m0(com.adyen.checkout.dropin.d dropInServiceResult) {
        if (dropInServiceResult instanceof d.b) {
            x0(((d.b) dropInServiceResult).getId());
        } else if (dropInServiceResult instanceof d.a) {
            q0((eg.g) dropInServiceResult);
        }
    }

    private final void n0(com.adyen.checkout.dropin.f dropInServiceResult) {
        if (dropInServiceResult instanceof f.SessionDataChanged) {
            b0().j0(((f.SessionDataChanged) dropInServiceResult).getSessionData());
        } else if (dropInServiceResult instanceof f.SessionTakenOverUpdated) {
            b0().k0(((f.SessionTakenOverUpdated) dropInServiceResult).getIsFlowTakenOver());
        } else if (dropInServiceResult instanceof f.a) {
            I0(((f.a) dropInServiceResult).getResult());
        }
    }

    private final void o0(eg.a dropInServiceResult) {
        if (dropInServiceResult instanceof a.b) {
            h0((a.b) dropInServiceResult);
        } else if (dropInServiceResult instanceof a.C0378a) {
            g0((a.C0378a) dropInServiceResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(eg.c dropInServiceResult) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "handleDropInServiceResult - " + o0.c(dropInServiceResult.getClass()).u(), null);
        }
        b0().x0(false);
        J0(false);
        if (dropInServiceResult instanceof com.adyen.checkout.dropin.b) {
            k0((com.adyen.checkout.dropin.b) dropInServiceResult);
            return;
        }
        if (dropInServiceResult instanceof com.adyen.checkout.dropin.a) {
            j0((com.adyen.checkout.dropin.a) dropInServiceResult);
            return;
        }
        if (dropInServiceResult instanceof com.adyen.checkout.dropin.c) {
            l0((com.adyen.checkout.dropin.c) dropInServiceResult);
            return;
        }
        if (dropInServiceResult instanceof com.adyen.checkout.dropin.d) {
            m0((com.adyen.checkout.dropin.d) dropInServiceResult);
        } else if (dropInServiceResult instanceof com.adyen.checkout.dropin.f) {
            n0((com.adyen.checkout.dropin.f) dropInServiceResult);
        } else if (dropInServiceResult instanceof eg.a) {
            o0((eg.a) dropInServiceResult);
        }
    }

    private final void q0(eg.g dropInServiceResult) {
        String reason = dropInServiceResult.getReason();
        if (reason == null) {
            reason = "Unspecified reason";
        }
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        j0 j0Var = null;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "handleDropInServiceResult ERROR - reason: " + reason, null);
        }
        ErrorDialog errorDialog = dropInServiceResult.getErrorDialog();
        if (errorDialog != null) {
            String message = errorDialog.getMessage();
            if (message == null) {
                message = getString(eg.l.A);
                kotlin.jvm.internal.s.h(message, "getString(...)");
            }
            s(errorDialog.getTitle(), message, reason, dropInServiceResult.getDismissDropIn());
            j0Var = j0.f45804a;
        }
        if (j0Var == null && dropInServiceResult.getDismissDropIn()) {
            S0(reason);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(kg.a event) {
        if (event instanceof a.MakePartialPayment) {
            i(((a.MakePartialPayment) event).a());
            return;
        }
        if (event instanceof a.f) {
            J0(false);
            w();
            return;
        }
        if (event instanceof a.b) {
            a.b bVar = (a.b) event;
            F0(bVar.getOrder(), bVar.getIsDropInCancelledByUser());
        } else if (event instanceof a.C0636a) {
            S0("Canceled by user");
        } else if (event instanceof a.d) {
            C0(((a.d) event).getDestination());
        } else if (event instanceof a.SessionServiceConnected) {
            E0((a.SessionServiceConnected) event);
        }
    }

    private final void s0(b.c dropInServiceResult) {
        dropInServiceResult.d();
        H0(dropInServiceResult.e());
    }

    private final void t0(i.b fullPayment) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "handleGiftCardFullPayment", null);
        }
        N0(fullPayment.getData());
    }

    private final void u0(Intent intent) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "handleIntent: action - " + intent.getAction(), null);
        }
        b0().x0(false);
        if (B0(intent)) {
            if (companion.a().b(aVar)) {
                String name2 = DropInActivity.class.getName();
                kotlin.jvm.internal.s.f(name2);
                String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC12.length() != 0) {
                    name2 = x60.r.I0(strC12, "Kt");
                }
                companion.a().a(aVar, "CO." + name2, "isResultIntent", null);
            }
            f0(intent);
        }
        String action = intent.getAction();
        if (action == null || action.hashCode() != -1173171990 || !action.equals("android.intent.action.VIEW")) {
            sf.a aVar2 = sf.a.ERROR;
            if (companion.a().b(aVar2)) {
                String name3 = DropInActivity.class.getName();
                kotlin.jvm.internal.s.f(name3);
                String strC13 = x60.r.c1(x60.r.g1(name3, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC13.length() != 0) {
                    name3 = x60.r.I0(strC13, "Kt");
                }
                companion.a().a(aVar2, "CO." + name3, "Unable to find action", null);
                return;
            }
            return;
        }
        Uri data = intent.getData();
        if (data != null) {
            String string = data.toString();
            kotlin.jvm.internal.s.h(string, "toString(...)");
            if (x60.r.V(string, "adyencheckout://", false, 2, null)) {
                f0(intent);
                return;
            }
        }
        sf.a aVar3 = sf.a.ERROR;
        if (companion.a().b(aVar3)) {
            String name4 = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name4);
            String strC14 = x60.r.c1(x60.r.g1(name4, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC14.length() != 0) {
                name4 = x60.r.I0(strC14, "Kt");
            }
            sf.b bVarA2 = companion.a();
            bVarA2.a(aVar3, "CO." + name4, "Unexpected response from ACTION_VIEW - " + intent.getData(), null);
        }
    }

    private final void v0(OrderResponse order) {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "handleOrderResult", null);
        }
        b0().X(order);
    }

    private final void w0(b.e dropInServiceResult) {
        b0().Z(dropInServiceResult.getPaymentMethodsApiResponse(), dropInServiceResult.getOrder());
    }

    private final void x0(String id2) {
        b0().o0(id2);
        androidx.fragment.app.o oVarD0 = d0("PRESELECTED_PAYMENT_METHOD_FRAGMENT");
        if ((oVarD0 instanceof z ? (z) oVarD0 : null) != null) {
            w();
            return;
        }
        androidx.fragment.app.o oVarD02 = d0("PAYMENT_METHODS_LIST_FRAGMENT");
        v vVar = oVarD02 instanceof v ? (v) oVarD02 : null;
        if (vVar != null) {
            vVar.W(id2);
        }
    }

    private final void y0() {
        z0("PRESELECTED_PAYMENT_METHOD_FRAGMENT");
        z0("PAYMENT_METHODS_LIST_FRAGMENT");
        z0("COMPONENT_DIALOG_FRAGMENT");
        z0("ACTION_DIALOG_FRAGMENT");
        z0("GIFT_CARD_PAYMENT_CONFIRMATION_FRAGMENT");
    }

    private final void z0(String tag) {
        androidx.fragment.app.o oVarD0 = d0(tag);
        if (oVarD0 != null) {
            oVarD0.dismiss();
        }
    }

    @Override // androidx.appcompat.app.c, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context newBase) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "attachBaseContext", null);
        }
        super.attachBaseContext(Y(newBase));
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public boolean h(LookupAddress lookupAddress) {
        kotlin.jvm.internal.s.i(lookupAddress, "lookupAddress");
        ig.b bVar = this.dropInService;
        if (bVar != null) {
            return bVar.c(lookupAddress);
        }
        return false;
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void i(df.o<?> paymentComponentState) {
        kotlin.jvm.internal.s.i(paymentComponentState, "paymentComponentState");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "requestPaymentsCall", null);
        }
        if (this.dropInService != null) {
            b0().x0(true);
            J0(true);
            b0().A0(paymentComponentState);
            ig.b bVar = this.dropInService;
            if (bVar != null) {
                bVar.i(paymentComponentState);
                return;
            }
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        if (companion.a().b(aVar2)) {
            String name2 = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name2);
            String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = x60.r.I0(strC12, "Kt");
            }
            companion.a().a(aVar2, "CO." + name2, "service is disconnected, adding to queue", null);
        }
        this.paymentDataQueue = paymentComponentState;
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void j(ActionComponentData actionComponentData) {
        kotlin.jvm.internal.s.i(actionComponentData, "actionComponentData");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "requestDetailsCall", null);
        }
        if (this.dropInService != null) {
            b0().x0(true);
            J0(true);
            ig.b bVar = this.dropInService;
            if (bVar != null) {
                bVar.j(actionComponentData);
                return;
            }
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        if (companion.a().b(aVar2)) {
            String name2 = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name2);
            String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = x60.r.I0(strC12, "Kt");
            }
            companion.a().a(aVar2, "CO." + name2, "service is disconnected, adding to queue", null);
        }
        this.actionDataQueue = actionComponentData;
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void k(StoredPaymentMethod storedPaymentMethod, boolean fromPreselected) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "showStoredComponentDialog", null);
        }
        y0();
        hg.b.b(storedPaymentMethod, fromPreselected).show(getSupportFragmentManager(), "COMPONENT_DIALOG_FRAGMENT");
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void l() {
        b0().m0();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void m(String query) {
        kotlin.jvm.internal.s.i(query, "query");
        ig.b bVar = this.dropInService;
        if (bVar != null) {
            bVar.l(query);
        }
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void n() {
        b0().n0();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void o(String binValue) {
        kotlin.jvm.internal.s.i(binValue, "binValue");
        ig.b bVar = this.dropInService;
        if (bVar != null) {
            bVar.f(binValue);
        }
    }

    @Override // androidx.fragment.app.u, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onCreate - " + savedInstanceState, null);
        }
        fg.a aVarC = fg.a.c(getLayoutInflater());
        kotlin.jvm.internal.s.h(aVarC, "inflate(...)");
        setContentView(aVarC.getRoot());
        if (!jg.p.f42136a.a(getIntent().getExtras())) {
            S0("Initialization failed");
            return;
        }
        b0().h0(D0());
        Intent intent = getIntent();
        kotlin.jvm.internal.s.h(intent, "getIntent(...)");
        u0(intent);
        A0();
        O0();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.u, android.app.Activity
    protected void onDestroy() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onDestroy", null);
        }
        P0();
        super.onDestroy();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        kotlin.jvm.internal.s.i(intent, "intent");
        super.onNewIntent(intent);
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onNewIntent", null);
        }
        u0(intent);
    }

    @Override // androidx.fragment.app.u, android.app.Activity
    protected void onResume() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onResume", null);
        }
        super.onResume();
        J0(b0().c0());
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.u, android.app.Activity
    protected void onStart() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onStart", null);
        }
        super.onStart();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.u, android.app.Activity
    protected void onStop() {
        sf.a aVar = sf.a.VERBOSE;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "onStop", null);
        }
        super.onStop();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void p() {
        ig.b bVar = this.dropInService;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void q() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "finishWithActionCall", null);
        }
        H0("finish_with_action");
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void r() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "showPreselectedDialog", null);
        }
        y0();
        z.INSTANCE.a(b0().R()).show(getSupportFragmentManager(), "PRESELECTED_PAYMENT_METHOD_FRAGMENT");
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void s(String dialogTitle, String errorMessage, String reason, boolean terminate) {
        kotlin.jvm.internal.s.i(errorMessage, "errorMessage");
        kotlin.jvm.internal.s.i(reason, "reason");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "showError - message: " + errorMessage, null);
        }
        if (dialogTitle == null) {
            dialogTitle = getString(kl.h.f44855i);
            kotlin.jvm.internal.s.h(dialogTitle, "getString(...)");
        }
        K0(dialogTitle, errorMessage, new e(reason, terminate));
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void t(StoredPaymentMethod storedPaymentMethod) {
        kotlin.jvm.internal.s.i(storedPaymentMethod, "storedPaymentMethod");
        J0(true);
        ig.b bVar = this.dropInService;
        if (bVar != null) {
            bVar.k(storedPaymentMethod);
        }
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void u() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "terminateDropIn", null);
        }
        b0().B();
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void v(GiftCardComponentState giftCardComponentState) {
        kotlin.jvm.internal.s.i(giftCardComponentState, "giftCardComponentState");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "requestCheckBalanceCall", null);
        }
        if (b0().g0(giftCardComponentState) == null) {
            return;
        }
        if (this.dropInService != null) {
            b0().x0(true);
            J0(true);
            ig.b bVar = this.dropInService;
            if (bVar != null) {
                bVar.m(giftCardComponentState);
                return;
            }
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        if (companion.a().b(aVar2)) {
            String name2 = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name2);
            String strC12 = x60.r.c1(x60.r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = x60.r.I0(strC12, "Kt");
            }
            companion.a().a(aVar2, "CO." + name2, "requestBalanceCall - service is disconnected", null);
        }
        this.balanceDataQueue = giftCardComponentState;
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void w() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "showPaymentMethodsDialog", null);
        }
        y0();
        new v().show(getSupportFragmentManager(), "PAYMENT_METHODS_LIST_FRAGMENT");
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void x(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.s.i(paymentMethod, "paymentMethod");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = DropInActivity.class.getName();
            kotlin.jvm.internal.s.f(name);
            String strC1 = x60.r.c1(x60.r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = x60.r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "showComponentDialog", null);
        }
        y0();
        hg.b.a(paymentMethod).show(getSupportFragmentManager(), "COMPONENT_DIALOG_FRAGMENT");
    }

    @Override // com.adyen.checkout.dropin.internal.ui.f.a
    public void y(List<BinLookupData> data) {
        kotlin.jvm.internal.s.i(data, "data");
        ig.b bVar = this.dropInService;
        if (bVar != null) {
            bVar.b(data);
        }
    }
}
