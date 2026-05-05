package jd;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import androidx.view.LifecycleOwner;
import androidx.view.s0;
import com.adyen.checkout.adyen3ds2.Authentication3DS2Exception;
import com.adyen.checkout.adyen3ds2.internal.data.model.ChallengeToken;
import com.adyen.checkout.adyen3ds2.internal.data.model.FingerprintToken;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.BaseThreeds2Action;
import com.adyen.checkout.components.core.action.RedirectAction;
import com.adyen.checkout.components.core.action.Threeds2Action;
import com.adyen.checkout.components.core.action.Threeds2ChallengeAction;
import com.adyen.checkout.components.core.action.Threeds2FingerprintAction;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.core.exception.ModelSerializationException;
import com.adyen.threeds2.AuthenticationRequestParameters;
import com.adyen.threeds2.ChallengeResult;
import com.adyen.threeds2.ChallengeStatusHandler;
import com.adyen.threeds2.InitializeResult;
import com.adyen.threeds2.R;
import com.adyen.threeds2.ThreeDS2Service;
import com.adyen.threeds2.Transaction;
import com.adyen.threeds2.TransactionResult;
import com.adyen.threeds2.exception.InvalidInputException;
import com.adyen.threeds2.exception.SDKNotInitializedException;
import com.adyen.threeds2.exception.SDKRuntimeException;
import com.adyen.threeds2.parameters.ChallengeParameters;
import com.adyen.threeds2.parameters.ConfigParameters;
import com.adyen.threeds2.util.AdyenConfigParameters;
import ef.t;
import ef.x;
import ef.y;
import f70.k;
import f70.k0;
import f70.l0;
import fd.a;
import ff.a;
import ff.i;
import g40.l;
import h70.g;
import hd.c;
import i70.r0;
import kd.Adyen3DS2ComponentParams;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.z;
import l30.j0;
import l30.v;
import ol.j;
import org.json.JSONException;
import org.json.JSONObject;
import p30.h;
import sf.b;
import w30.a;
import x60.r;
import z30.p;

/* JADX INFO: compiled from: DefaultAdyen3DS2Delegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000à\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 Ñ\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u009b\u0001Ba\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u0004\u0018\u0001032\u0006\u00102\u001a\u00020/H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u0001062\u0006\u00102\u001a\u00020/H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020-2\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J \u0010>\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020-H\u0082@¢\u0006\u0004\b>\u0010?J\u001f\u0010B\u001a\u00020 2\u0006\u0010A\u001a\u00020@2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020 2\u0006\u0010A\u001a\u00020DH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020GH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010M\u001a\u00020L2\u0006\u0010K\u001a\u00020JH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010P\u001a\u00020 2\u0006\u0010O\u001a\u00020-H\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020 2\u0006\u0010A\u001a\u00020RH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020 2\u0006\u0010A\u001a\u00020UH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020 2\u0006\u0010A\u001a\u00020XH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020 2\u0006\u0010A\u001a\u00020DH\u0002¢\u0006\u0004\b[\u0010FJ\u0017\u0010]\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\\H\u0002¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\\H\u0002¢\u0006\u0004\b_\u0010^J\u001f\u0010a\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\\2\u0006\u0010`\u001a\u00020-H\u0002¢\u0006\u0004\ba\u0010bJ#\u0010e\u001a\u00020 2\u0006\u0010d\u001a\u00020c2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\be\u0010fJ#\u0010g\u001a\u00020 2\u0006\u0010d\u001a\u00020c2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\bg\u0010fJ\u000f\u0010h\u001a\u00020 H\u0002¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020 H\u0002¢\u0006\u0004\bj\u0010iJ\u0017\u0010m\u001a\u00020 2\u0006\u0010l\u001a\u00020kH\u0002¢\u0006\u0004\bm\u0010nJ!\u0010s\u001a\u00020 2\u0006\u0010p\u001a\u00020o2\b\b\u0002\u0010r\u001a\u00020qH\u0002¢\u0006\u0004\bs\u0010tJ#\u0010v\u001a\u00020o2\u0006\u0010O\u001a\u00020-2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020 H\u0002¢\u0006\u0004\bx\u0010iJ\u0017\u0010{\u001a\u00020 2\u0006\u0010z\u001a\u00020yH\u0016¢\u0006\u0004\b{\u0010|J8\u0010\u0082\u0001\u001a\u00020 2\u0006\u0010~\u001a\u00020}2\u0006\u0010z\u001a\u00020y2\u0014\u0010\u0081\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020 0\u007fH\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u0084\u0001\u0010iJ\"\u0010\u0085\u0001\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\\2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J,\u0010\u0089\u0001\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0007\u0010\u0087\u0001\u001a\u00020-2\u0007\u0010\u0088\u0001\u001a\u00020qH\u0001¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J#\u0010\u008c\u0001\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001e2\u0007\u0010\u008b\u0001\u001a\u00020-H\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001c\u0010\u0090\u0001\u001a\u00020 2\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001b\u0010\u0093\u0001\u001a\u00020 2\u0007\u0010A\u001a\u00030\u0092\u0001H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0019\u0010\u0095\u0001\u001a\u00020 2\u0006\u0010l\u001a\u00020kH\u0016¢\u0006\u0005\b\u0095\u0001\u0010nJ\"\u0010\u0098\u0001\u001a\u00020 2\u000e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020 0\u0096\u0001H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u009a\u0001\u0010iR\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001e\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u001e\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010¥\u0001R\u0015\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bl\u0010¦\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010§\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010ª\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001f\u0010µ\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R'\u0010»\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010¶\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R\u001e\u0010½\u0001\u001a\t\u0012\u0004\u0012\u00020k0±\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010´\u0001R&\u0010À\u0001\u001a\t\u0012\u0004\u0012\u00020k0¶\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¾\u0001\u0010¸\u0001\u001a\u0006\b¿\u0001\u0010º\u0001R)\u0010Ã\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Á\u00010¶\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÂ\u0001\u0010¸\u0001\u001a\u0006\b¯\u0001\u0010º\u0001R\u001a\u0010Å\u0001\u001a\u0004\u0018\u00010y8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b{\u0010Ä\u0001R\u001b\u0010Ç\u0001\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010Æ\u0001R8\u0010\u001d\u001a\u0005\u0018\u00010È\u00012\n\u0010É\u0001\u001a\u0005\u0018\u00010È\u00018B@BX\u0082\u008e\u0002¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R\u0016\u0010z\u001a\u00020y8BX\u0082\u0004¢\u0006\b\u001a\u0006\bÏ\u0001\u0010Ð\u0001¨\u0006Ò\u0001"}, d2 = {"Ljd/d;", "Ljd/b;", "Lcom/adyen/threeds2/ChallengeStatusHandler;", "Lef/x;", "Lef/e;", "observerRepository", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lkd/a;", "componentParams", "Lgd/a;", "submitFingerprintRepository", "Lef/t;", "paymentDataRepository", "Lhd/a;", "adyen3DS2Serializer", "Lml/b;", "redirectHandler", "Lcom/adyen/threeds2/ThreeDS2Service;", "threeDS2Service", "Lf70/k0;", "coroutineDispatcher", "Landroid/app/Application;", "application", "Lff/b;", "analyticsManager", "<init>", "(Lef/e;Landroidx/lifecycle/s0;Lkd/a;Lgd/a;Lef/t;Lhd/a;Lml/b;Lcom/adyen/threeds2/ThreeDS2Service;Lf70/k0;Landroid/app/Application;Lff/b;)V", "Lcom/adyen/checkout/components/core/action/Threeds2FingerprintAction;", "action", "Landroid/app/Activity;", "activity", "Ll30/j0;", "u0", "(Lcom/adyen/checkout/components/core/action/Threeds2FingerprintAction;Landroid/app/Activity;)V", "Lcom/adyen/checkout/components/core/action/Threeds2ChallengeAction;", "t0", "(Lcom/adyen/checkout/components/core/action/Threeds2ChallengeAction;Landroid/app/Activity;)V", "Lcom/adyen/checkout/components/core/action/Threeds2Action;", "r0", "(Lcom/adyen/checkout/components/core/action/Threeds2Action;Landroid/app/Activity;)V", "Lcom/adyen/checkout/components/core/action/Threeds2Action$d;", "subtype", "s0", "(Lcom/adyen/checkout/components/core/action/Threeds2Action;Landroid/app/Activity;Lcom/adyen/checkout/components/core/action/Threeds2Action$d;)V", "", "encoded", "Lcom/adyen/checkout/adyen3ds2/internal/data/model/FingerprintToken;", "k0", "(Ljava/lang/String;)Lcom/adyen/checkout/adyen3ds2/internal/data/model/FingerprintToken;", "fingerprintToken", "Lcom/adyen/threeds2/parameters/ConfigParameters;", "g0", "(Lcom/adyen/checkout/adyen3ds2/internal/data/model/FingerprintToken;)Lcom/adyen/threeds2/parameters/ConfigParameters;", "Lcom/adyen/threeds2/Transaction;", "j0", "(Lcom/adyen/checkout/adyen3ds2/internal/data/model/FingerprintToken;)Lcom/adyen/threeds2/Transaction;", "Lcom/adyen/threeds2/AuthenticationRequestParameters;", "authenticationRequestParameters", "i0", "(Lcom/adyen/threeds2/AuthenticationRequestParameters;)Ljava/lang/String;", "encodedFingerprint", "G0", "(Landroid/app/Activity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lhd/c;", "result", "C0", "(Lhd/c;Landroid/app/Activity;)V", "Lfd/a$a;", "N0", "(Lfd/a$a;)V", "Lcom/adyen/checkout/components/core/action/RedirectAction;", "y0", "(Landroid/app/Activity;Lcom/adyen/checkout/components/core/action/RedirectAction;)V", "Lcom/adyen/checkout/adyen3ds2/internal/data/model/ChallengeToken;", "challenge", "Lcom/adyen/threeds2/parameters/ChallengeParameters;", "h0", "(Lcom/adyen/checkout/adyen3ds2/internal/data/model/ChallengeToken;)Lcom/adyen/threeds2/parameters/ChallengeParameters;", "transactionStatus", "A0", "(Ljava/lang/String;)V", "Lcom/adyen/threeds2/ChallengeResult$Cancelled;", "z0", "(Lcom/adyen/threeds2/ChallengeResult$Cancelled;)V", "Lcom/adyen/threeds2/ChallengeResult$Timeout;", "D0", "(Lcom/adyen/threeds2/ChallengeResult$Timeout;)V", "Lcom/adyen/threeds2/ChallengeResult$Error;", "B0", "(Lcom/adyen/threeds2/ChallengeResult$Error;)V", "J0", "Lcom/adyen/checkout/components/core/action/Action;", "M0", "(Lcom/adyen/checkout/components/core/action/Action;)V", "I0", "message", "H0", "(Lcom/adyen/checkout/components/core/action/Action;Ljava/lang/String;)V", "Lff/i;", "errorEvent", "O0", "(Lff/i;Ljava/lang/String;)V", "K0", "f0", "()V", "d0", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", "n0", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "Lorg/json/JSONObject;", "details", "", "shouldClearState", "l0", "(Lorg/json/JSONObject;Z)V", "errorDetails", "w0", "(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "e0", "Lf70/o0;", "coroutineScope", "q", "(Lf70/o0;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "E0", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "encodedFingerprintToken", "submitFingerprintAutomatically", "v0", "(Landroid/app/Activity;Ljava/lang/String;Z)V", "encodedChallengeToken", "b0", "(Landroid/app/Activity;Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "h", "(Landroid/content/Intent;)V", "Lcom/adyen/threeds2/ChallengeResult;", "onCompletion", "(Lcom/adyen/threeds2/ChallengeResult;)V", "Z", "Lkotlin/Function0;", "listener", "d", "(Lz30/a;)V", "f", "a", "Lef/e;", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "c", "Lkd/a;", "p0", "()Lkd/a;", "Lgd/a;", "Lef/t;", "Lhd/a;", "g", "Lml/b;", "Lcom/adyen/threeds2/ThreeDS2Service;", "i", "Lf70/k0;", "j", "Landroid/app/Application;", "k", "Lff/b;", "Lh70/g;", "Lcom/adyen/checkout/components/core/ActionComponentData;", "l", "Lh70/g;", "detailsChannel", "Li70/g;", "m", "Li70/g;", "z", "()Li70/g;", "detailsFlow", "n", "exceptionChannel", "o", "w", "exceptionFlow", "Lol/j;", "p", "viewFlow", "Lf70/o0;", "_coroutineScope", "Lcom/adyen/threeds2/Transaction;", "currentTransaction", "Lcom/adyen/checkout/components/core/action/BaseThreeds2Action;", "<set-?>", "Lef/y;", "o0", "()Lcom/adyen/checkout/components/core/action/BaseThreeds2Action;", "F0", "(Lcom/adyen/checkout/components/core/action/BaseThreeds2Action;)V", "q0", "()Lf70/o0;", "y", "3ds2_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d implements jd.b, ChallengeStatusHandler, x {
    static final /* synthetic */ l<Object>[] A = {o0.f(new z(d.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/BaseThreeds2Action;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ef.e observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final Adyen3DS2ComponentParams componentParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final gd.a submitFingerprintRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final t paymentDataRepository;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final hd.a adyen3DS2Serializer;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ml.b redirectHandler;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final ThreeDS2Service threeDS2Service;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final k0 coroutineDispatcher;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Application application;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final g<ActionComponentData> detailsChannel;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final i70.g<ActionComponentData> detailsFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final i70.g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final i70.g<j> viewFlow;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private f70.o0 _coroutineScope;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private Transaction currentTransaction;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final y action;

    /* JADX INFO: compiled from: DefaultAdyen3DS2Delegate.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f41861a;

        static {
            int[] iArr = new int[Threeds2Action.d.values().length];
            try {
                iArr[Threeds2Action.d.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Threeds2Action.d.CHALLENGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f41861a = iArr;
        }
    }

    /* JADX INFO: compiled from: CoroutineExceptionHandler.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"jd/d$c", "Lp30/a;", "Lf70/l0;", "Lp30/h;", "context", "", "exception", "Ll30/j0;", "handleException", "(Lp30/h;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends p30.a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f41862a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(l0.Companion companion, d dVar) {
            super(companion);
            this.f41862a = dVar;
        }

        @Override // f70.l0
        public void handleException(h context, Throwable exception) {
            d dVar = this.f41862a;
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = dVar.getClass().getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Unexpected uncaught 3DS2 Exception", exception);
            }
            this.f41862a.O0(i.THREEDS2_FINGERPRINT_HANDLING, "Fingerprint handling failed because of uncaught exception");
            this.f41862a.n0(new CheckoutException("Unexpected 3DS2 exception.", exception));
        }
    }

    /* JADX INFO: renamed from: jd.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultAdyen3DS2Delegate.kt */
    @f(c = "com.adyen.checkout.adyen3ds2.internal.ui.DefaultAdyen3DS2Delegate$identifyShopper$2", f = "DefaultAdyen3DS2Delegate.kt", l = {317}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class C0589d extends m implements p<f70.o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f41863a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f41864b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Activity f41866d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ConfigParameters f41867e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ FingerprintToken f41868f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f41869g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0589d(Activity activity, ConfigParameters configParameters, FingerprintToken fingerprintToken, boolean z11, Continuation<? super C0589d> continuation) {
            super(2, continuation);
            this.f41866d = activity;
            this.f41867e = configParameters;
            this.f41868f = fingerprintToken;
            this.f41869g = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            C0589d c0589d = d.this.new C0589d(this.f41866d, this.f41867e, this.f41868f, this.f41869g, continuation);
            c0589d.f41864b = obj;
            return c0589d;
        }

        @Override // z30.p
        public final Object invoke(f70.o0 o0Var, Continuation<? super j0> continuation) {
            return ((C0589d) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objF = q30.b.f();
            int i11 = this.f41863a;
            if (i11 == 0) {
                v.b(obj);
                f70.o0 o0Var = (f70.o0) this.f41864b;
                d.this.f0();
                sf.a aVar = sf.a.DEBUG;
                b.Companion companion = sf.b.INSTANCE;
                if (companion.a().b(aVar)) {
                    String name = o0Var.getClass().getName();
                    s.f(name);
                    String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                    if (strC1.length() != 0) {
                        name = r.I0(strC1, "Kt");
                    }
                    companion.a().a(aVar, "CO." + name, "initialize 3DS2 SDK", null);
                }
                InitializeResult initializeResultInitialize = d.this.threeDS2Service.initialize(this.f41866d, this.f41867e, null, d.this.getComponentParams().getUiCustomization());
                if (initializeResultInitialize instanceof InitializeResult.Failure) {
                    InitializeResult.Failure failure = (InitializeResult.Failure) initializeResultInitialize;
                    d.m0(d.this, d.this.w0(failure.getTransactionStatus(), failure.getAdditionalDetails()), false, 2, null);
                    return j0.f45804a;
                }
                d dVar = d.this;
                Transaction transactionJ0 = dVar.j0(this.f41868f);
                if (transactionJ0 == null) {
                    return j0.f45804a;
                }
                dVar.currentTransaction = transactionJ0;
                Transaction transaction = d.this.currentTransaction;
                AuthenticationRequestParameters authenticationRequestParameters = transaction != null ? transaction.getAuthenticationRequestParameters() : null;
                if (authenticationRequestParameters == null) {
                    d.this.O0(i.THREEDS2_FINGERPRINT_CREATION, "Fingerprint creation failed because authentication parameters do not exist");
                    d.this.n0(new ComponentException("Failed to retrieve 3DS2 authentication parameters", null, 2, null));
                    return j0.f45804a;
                }
                String strI0 = d.this.i0(authenticationRequestParameters);
                if (this.f41869g) {
                    d dVar2 = d.this;
                    Activity activity = this.f41866d;
                    this.f41863a = 1;
                    if (dVar2.G0(activity, strI0, this) == objF) {
                        return objF;
                    }
                } else {
                    d dVar3 = d.this;
                    dVar3.l0(dVar3.adyen3DS2Serializer.b(strI0), false);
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

    /* JADX INFO: compiled from: DefaultAdyen3DS2Delegate.kt */
    @f(c = "com.adyen.checkout.adyen3ds2.internal.ui.DefaultAdyen3DS2Delegate", f = "DefaultAdyen3DS2Delegate.kt", l = {433}, m = "submitFingerprintAutomatically")
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f41870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f41871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f41872c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f41874e;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f41872c = obj;
            this.f41874e |= Integer.MIN_VALUE;
            return d.this.G0(null, null, this);
        }
    }

    public d(ef.e observerRepository, s0 savedStateHandle, Adyen3DS2ComponentParams componentParams, gd.a submitFingerprintRepository, t paymentDataRepository, hd.a adyen3DS2Serializer, ml.b redirectHandler, ThreeDS2Service threeDS2Service, k0 coroutineDispatcher, Application application, ff.b bVar) {
        s.i(observerRepository, "observerRepository");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(componentParams, "componentParams");
        s.i(submitFingerprintRepository, "submitFingerprintRepository");
        s.i(paymentDataRepository, "paymentDataRepository");
        s.i(adyen3DS2Serializer, "adyen3DS2Serializer");
        s.i(redirectHandler, "redirectHandler");
        s.i(threeDS2Service, "threeDS2Service");
        s.i(coroutineDispatcher, "coroutineDispatcher");
        s.i(application, "application");
        this.observerRepository = observerRepository;
        this.savedStateHandle = savedStateHandle;
        this.componentParams = componentParams;
        this.submitFingerprintRepository = submitFingerprintRepository;
        this.paymentDataRepository = paymentDataRepository;
        this.adyen3DS2Serializer = adyen3DS2Serializer;
        this.redirectHandler = redirectHandler;
        this.threeDS2Service = threeDS2Service;
        this.coroutineDispatcher = coroutineDispatcher;
        this.application = application;
        this.analyticsManager = bVar;
        g<ActionComponentData> gVarA = pf.c.a();
        this.detailsChannel = gVarA;
        this.detailsFlow = i70.i.S(gVarA);
        g<CheckoutException> gVarA2 = pf.c.a();
        this.exceptionChannel = gVarA2;
        this.exceptionFlow = i70.i.S(gVarA2);
        this.viewFlow = r0.a(a.f41838a);
        this.action = new y("ACTION_KEY");
    }

    private final void A0(String transactionStatus) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "challenge completed", null);
        }
        try {
            m0(this, x0(this, transactionStatus, null, 2, null), false, 2, null);
        } catch (CheckoutException e11) {
            K0(i.THREEDS2_CHALLENGE_HANDLING, "Challenge completed and details cannot be created");
            n0(e11);
        }
    }

    private final void B0(ChallengeResult.Error result) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "challenge error", null);
        }
        try {
            m0(this, w0(result.getTransactionStatus(), result.getAdditionalDetails()), false, 2, null);
        } catch (CheckoutException e11) {
            K0(i.THREEDS2_CHALLENGE_HANDLING, "Challenge failed and details cannot be created");
            n0(e11);
        }
    }

    private final void C0(hd.c result, Activity activity) throws Throwable {
        this.paymentDataRepository.d(null);
        if (result instanceof c.a) {
            N0(a.EnumC0411a.COMPLETED);
            m0(this, ((c.a) result).getDetails(), false, 2, null);
        } else if (result instanceof c.b) {
            N0(a.EnumC0411a.REDIRECT);
            y0(activity, ((c.b) result).getAction());
        } else if (result instanceof c.C0492c) {
            N0(a.EnumC0411a.THREEDS2);
            K(((c.C0492c) result).getAction(), activity);
        }
    }

    private final void D0(ChallengeResult.Timeout result) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "challenge timed out", null);
        }
        try {
            m0(this, w0(result.getTransactionStatus(), result.getAdditionalDetails()), false, 2, null);
        } catch (CheckoutException e11) {
            K0(i.THREEDS2_CHALLENGE_HANDLING, "Challenge timed out and details cannot be created");
            n0(e11);
        }
    }

    private final void F0(BaseThreeds2Action baseThreeds2Action) {
        this.action.a(this, A[0], baseThreeds2Action);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G0(android.app.Activity r6, java.lang.String r7, kotlin.coroutines.Continuation<? super l30.j0> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof jd.d.e
            if (r0 == 0) goto L13
            r0 = r8
            jd.d$e r0 = (jd.d.e) r0
            int r1 = r0.f41874e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f41874e = r1
            goto L18
        L13:
            jd.d$e r0 = new jd.d$e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f41872c
            java.lang.Object r1 = q30.b.f()
            int r2 = r0.f41874e
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r6 = r0.f41871b
            android.app.Activity r6 = (android.app.Activity) r6
            java.lang.Object r7 = r0.f41870a
            jd.d r7 = (jd.d) r7
            l30.v.b(r8)
            l30.u r8 = (l30.u) r8
            java.lang.Object r8 = r8.getValue()
            goto L60
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3f:
            l30.v.b(r8)
            gd.a r8 = r5.submitFingerprintRepository
            kd.a r2 = r5.getComponentParams()
            java.lang.String r2 = r2.getClientKey()
            ef.t r4 = r5.paymentDataRepository
            java.lang.String r4 = r4.b()
            r0.f41870a = r5
            r0.f41871b = r6
            r0.f41874e = r3
            java.lang.Object r8 = r8.a(r7, r2, r4, r0)
            if (r8 != r1) goto L5f
            return r1
        L5f:
            r7 = r5
        L60:
            java.lang.Throwable r0 = l30.u.e(r8)
            if (r0 != 0) goto L6c
            hd.c r8 = (hd.c) r8
            r7.C0(r8, r6)
            goto L7d
        L6c:
            ff.i r6 = ff.i.API_THREEDS2
            r8 = 2
            r1 = 0
            P0(r7, r6, r1, r8, r1)
            com.adyen.checkout.core.exception.ComponentException r6 = new com.adyen.checkout.core.exception.ComponentException
            java.lang.String r8 = "Unable to submit fingerprint"
            r6.<init>(r8, r0)
            r7.n0(r6)
        L7d:
            l30.j0 r6 = l30.j0.f45804a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: jd.d.G0(android.app.Activity, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void H0(Action action, String message) {
        ff.j jVar = ff.j.f30326a;
        String paymentMethodType = action.getPaymentMethodType();
        if (paymentMethodType == null) {
            paymentMethodType = "";
        }
        String type = action.getType();
        a.Log logA = jVar.a(paymentMethodType, type != null ? type : "", message);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logA);
        }
    }

    private final void I0(Action action) {
        H0(action, "Challenge action was handled by the SDK");
    }

    private final void J0(a.EnumC0411a result) {
        a.Log logB = fd.a.b(fd.a.f29801a, a.b.CHALLENGE_COMPLETED, result, null, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logB);
        }
    }

    private final void K0(i errorEvent, String message) {
        a.Error errorC = fd.a.f29801a.c(errorEvent, message);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(errorC);
        }
    }

    static /* synthetic */ void L0(d dVar, i iVar, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        dVar.K0(iVar, str);
    }

    private final void M0(Action action) {
        H0(action, "Fingerprint action was handled by the SDK");
    }

    private final void N0(a.EnumC0411a result) {
        a.Log logE = fd.a.e(fd.a.f29801a, a.b.FINGERPRINT_COMPLETED, result, null, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O0(i errorEvent, String message) {
        a.Error errorF = fd.a.f29801a.f(errorEvent, message);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(errorF);
        }
    }

    static /* synthetic */ void P0(d dVar, i iVar, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        dVar.O0(iVar, str);
    }

    private final void d0() {
        try {
            this.threeDS2Service.cleanup(this.application);
        } catch (SDKNotInitializedException unused) {
        }
    }

    private final void e0() {
        F0(null);
        jd.e.f41875a.a();
        f0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0() {
        Transaction transaction = this.currentTransaction;
        if (transaction != null) {
            transaction.close();
        }
        this.currentTransaction = null;
        d0();
    }

    private final ConfigParameters g0(FingerprintToken fingerprintToken) {
        String directoryServerId = fingerprintToken.getDirectoryServerId();
        String directoryServerPublicKey = fingerprintToken.getDirectoryServerPublicKey();
        String directoryServerRootCertificates = fingerprintToken.getDirectoryServerRootCertificates();
        if (directoryServerId != null && directoryServerPublicKey != null && directoryServerRootCertificates != null) {
            return new AdyenConfigParameters.Builder(directoryServerId, directoryServerPublicKey, directoryServerRootCertificates).deviceParameterBlockList(getComponentParams().f()).build();
        }
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "directoryServerId, directoryServerPublicKey or directoryServerRootCertificates is null.", null);
        }
        return null;
    }

    private final ChallengeParameters h0(ChallengeToken challenge) throws Throwable {
        ChallengeParameters challengeParameters = new ChallengeParameters();
        challengeParameters.set3DSServerTransactionID(challenge.getThreeDSServerTransID());
        challengeParameters.setAcsTransactionID(challenge.getAcsTransID());
        challengeParameters.setAcsRefNumber(challenge.getAcsReferenceNumber());
        challengeParameters.setAcsSignedContent(challenge.getAcsSignedContent());
        if (!s.e(challenge.getMessageVersion(), "2.1.0")) {
            challengeParameters.setThreeDSRequestorAppURL(getComponentParams().getThreeDSRequestorAppURL());
        }
        return challengeParameters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String i0(AuthenticationRequestParameters authenticationRequestParameters) throws ComponentException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkAppID", authenticationRequestParameters.getSDKAppID());
            jSONObject.put("sdkEncData", authenticationRequestParameters.getDeviceData());
            jSONObject.put("sdkEphemPubKey", new JSONObject(authenticationRequestParameters.getSDKEphemeralPublicKey()));
            jSONObject.put("sdkReferenceNumber", authenticationRequestParameters.getSDKReferenceNumber());
            jSONObject.put("sdkTransID", authenticationRequestParameters.getSDKTransactionID());
            jSONObject.put("messageVersion", authenticationRequestParameters.getMessageVersion());
            a.Companion companion = w30.a.INSTANCE;
            String string = jSONObject.toString();
            s.h(string, "toString(...)");
            byte[] bytes = string.getBytes(x60.d.UTF_8);
            s.h(bytes, "getBytes(...)");
            return w30.a.m(companion, bytes, 0, 0, 6, null);
        } catch (JSONException e11) {
            throw new ComponentException("Failed to create encoded fingerprint", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Transaction j0(FingerprintToken fingerprintToken) {
        if (fingerprintToken.getThreeDSMessageVersion() == null) {
            O0(i.THREEDS2_TRANSACTION_CREATION, "Transaction creation failed because threeDSMessageVersion is missing");
            n0(new ComponentException("Failed to create 3DS2 Transaction. Missing threeDSMessageVersion inside fingerprintToken.", null, 2, null));
            return null;
        }
        a.Log logE = fd.a.e(fd.a.f29801a, a.b.FINGERPRINT_DATA_SENT, null, null, 6, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logE);
        }
        try {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = d.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "create transaction", null);
            }
            TransactionResult transactionResultCreateTransaction = this.threeDS2Service.createTransaction(null, fingerprintToken.getThreeDSMessageVersion());
            if (transactionResultCreateTransaction instanceof TransactionResult.Failure) {
                m0(this, w0(((TransactionResult.Failure) transactionResultCreateTransaction).getTransactionStatus(), ((TransactionResult.Failure) transactionResultCreateTransaction).getAdditionalDetails()), false, 2, null);
                return null;
            }
            if (transactionResultCreateTransaction instanceof TransactionResult.Success) {
                return ((TransactionResult.Success) transactionResultCreateTransaction).getTransaction();
            }
            throw new NoWhenBranchMatchedException();
        } catch (SDKNotInitializedException e11) {
            O0(i.THREEDS2_TRANSACTION_CREATION, "Transaction creation failed because the SDK is not initialized");
            n0(new ComponentException("Failed to create 3DS2 Transaction", e11));
            return null;
        } catch (SDKRuntimeException e12) {
            O0(i.THREEDS2_TRANSACTION_CREATION, "Transaction creation failed because SDK threw runtime exception");
            n0(new ComponentException("Failed to create 3DS2 Transaction", e12));
            return null;
        }
    }

    private final FingerprintToken k0(String encoded) throws ComponentException, ModelSerializationException {
        try {
            return (FingerprintToken) FingerprintToken.SERIALIZER.b(new JSONObject(new String(w30.a.h(w30.a.INSTANCE, encoded, 0, 0, 6, null), x60.d.UTF_8)));
        } catch (JSONException e11) {
            throw new ComponentException("JSON parsing of FingerprintToken failed", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(JSONObject details, boolean shouldClearState) {
        this.detailsChannel.a(new ActionComponentData(this.paymentDataRepository.b(), details));
        if (shouldClearState) {
            e0();
        }
    }

    static /* synthetic */ void m0(d dVar, JSONObject jSONObject, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        dVar.l0(jSONObject, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(CheckoutException e11) {
        this.exceptionChannel.a(e11);
        e0();
    }

    private final BaseThreeds2Action o0() {
        return (BaseThreeds2Action) this.action.getValue(this, A[0]);
    }

    private final f70.o0 q0() {
        f70.o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final void r0(Threeds2Action action, Activity activity) throws Throwable {
        if (action.getSubtype() == null) {
            n0(new ComponentException("3DS2 Action subtype not found.", null, 2, null));
            return;
        }
        Threeds2Action.d.Companion companion = Threeds2Action.d.INSTANCE;
        String subtype = action.getSubtype();
        if (subtype == null) {
            subtype = "";
        }
        s0(action, activity, companion.a(subtype));
    }

    private final void s0(Threeds2Action action, Activity activity, Threeds2Action.d subtype) throws Throwable {
        String token = action.getToken();
        if (token == null || token.length() == 0) {
            int i11 = b.f41861a[subtype.ordinal()];
            if (i11 == 1) {
                O0(i.THREEDS2_TOKEN_MISSING, "Token is missing for Threeds2Action");
            } else if (i11 == 2) {
                K0(i.THREEDS2_TOKEN_MISSING, "Token is missing for Threeds2Action");
            }
            n0(new ComponentException("3DS2 token not found.", null, 2, null));
            return;
        }
        int i12 = b.f41861a[subtype.ordinal()];
        if (i12 == 1) {
            M0(action);
            v0(activity, token, true);
        } else {
            if (i12 != 2) {
                return;
            }
            I0(action);
            b0(activity, token);
        }
    }

    private final void t0(Threeds2ChallengeAction action, Activity activity) throws Throwable {
        String token = action.getToken();
        if (token == null || token.length() == 0) {
            K0(i.THREEDS2_TOKEN_MISSING, "Token is missing for Threeds2ChallengeAction");
            n0(new ComponentException("Challenge token not found.", null, 2, null));
            return;
        }
        I0(action);
        String token2 = action.getToken();
        if (token2 == null) {
            token2 = "";
        }
        b0(activity, token2);
    }

    private final void u0(Threeds2FingerprintAction action, Activity activity) {
        String token = action.getToken();
        if (token == null || token.length() == 0) {
            O0(i.THREEDS2_TOKEN_MISSING, "Token is missing for Threeds2FingerprintAction");
            n0(new ComponentException("Fingerprint token not found.", null, 2, null));
            return;
        }
        M0(action);
        String token2 = action.getToken();
        if (token2 == null) {
            token2 = "";
        }
        v0(activity, token2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JSONObject w0(String transactionStatus, String errorDetails) {
        BaseThreeds2Action baseThreeds2ActionO0 = o0();
        Threeds2Action threeds2Action = baseThreeds2ActionO0 instanceof Threeds2Action ? (Threeds2Action) baseThreeds2ActionO0 : null;
        String authorisationToken = threeds2Action != null ? threeds2Action.getAuthorisationToken() : null;
        return authorisationToken == null ? this.adyen3DS2Serializer.a(transactionStatus, errorDetails) : this.adyen3DS2Serializer.c(transactionStatus, authorisationToken, errorDetails);
    }

    static /* synthetic */ JSONObject x0(d dVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return dVar.w0(str, str2);
    }

    private final void y0(Activity activity, RedirectAction action) {
        String url = action.getUrl();
        try {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = d.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                sf.b bVarA = companion.a();
                bVarA.a(aVar, "CO." + name, "makeRedirect - " + url, null);
            }
            this.redirectHandler.a(activity, url);
        } catch (CheckoutException e11) {
            n0(e11);
        }
    }

    private final void z0(ChallengeResult.Cancelled result) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "challenge cancelled", null);
        }
        try {
            m0(this, w0(result.getTransactionStatus(), result.getAdditionalDetails()), false, 2, null);
        } catch (CheckoutException e11) {
            K0(i.THREEDS2_CHALLENGE_HANDLING, "Challenge is cancelled and details cannot be created");
            n0(e11);
        }
    }

    public void E0() {
        this.observerRepository.b();
    }

    @Override // nf.a
    public void K(Action action, Activity activity) throws Throwable {
        s.i(action, "action");
        s.i(activity, "activity");
        if (!(action instanceof BaseThreeds2Action)) {
            n0(new ComponentException("Unsupported action", null, 2, null));
            return;
        }
        F0((BaseThreeds2Action) action);
        this.paymentDataRepository.d(action.getPaymentData());
        if (action instanceof Threeds2FingerprintAction) {
            u0((Threeds2FingerprintAction) action, activity);
        } else if (action instanceof Threeds2ChallengeAction) {
            t0((Threeds2ChallengeAction) action, activity);
        } else if (action instanceof Threeds2Action) {
            r0((Threeds2Action) action, activity);
        }
    }

    @Override // nf.a
    public void Z(CheckoutException e11) {
        s.i(e11, "e");
        n0(e11);
    }

    public final void b0(Activity activity, String encodedChallengeToken) throws Throwable {
        s.i(activity, "activity");
        s.i(encodedChallengeToken, "encodedChallengeToken");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "challengeShopper", null);
        }
        if (this.currentTransaction == null) {
            L0(this, i.THREEDS2_TRANSACTION_MISSING, null, 2, null);
            n0(new Authentication3DS2Exception("Failed to make challenge, missing reference to initial transaction."));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(w30.a.h(w30.a.INSTANCE, encodedChallengeToken, 0, 0, 6, null), x60.d.UTF_8));
            fd.a aVar2 = fd.a.f29801a;
            a.Log logB = fd.a.b(aVar2, a.b.CHALLENGE_DATA_SENT, null, null, 6, null);
            ff.b bVar = this.analyticsManager;
            if (bVar != null) {
                bVar.b(logB);
            }
            ChallengeParameters challengeParametersH0 = h0((ChallengeToken) ChallengeToken.SERIALIZER.b(jSONObject));
            try {
                Transaction transaction = this.currentTransaction;
                if (transaction != null) {
                    transaction.doChallenge(activity, challengeParametersH0, jd.e.f41875a, 10);
                }
                a.Log logB2 = fd.a.b(aVar2, a.b.CHALLENGE_DISPLAYED, null, null, 6, null);
                ff.b bVar2 = this.analyticsManager;
                if (bVar2 != null) {
                    bVar2.b(logB2);
                }
            } catch (InvalidInputException e11) {
                K0(i.THREEDS2_CHALLENGE_HANDLING, "Challenge failed because input is invalid");
                n0(new CheckoutException("Error starting challenge", e11));
            }
        } catch (JSONException e12) {
            L0(this, i.THREEDS2_TOKEN_DECODING, null, 2, null);
            n0(new ComponentException("JSON parsing of challenge token failed", e12));
        }
    }

    @Override // nf.g
    public void d(z30.a<j0> listener) {
        s.i(listener, "listener");
        this.redirectHandler.d(listener);
    }

    @Override // nf.b
    public void f() {
        E0();
        jd.e.f41875a.b(null);
        this._coroutineScope = null;
        this.redirectHandler.b();
    }

    @Override // nf.d
    public void h(Intent intent) {
        s.i(intent, "intent");
        try {
            m0(this, this.redirectHandler.c(intent.getData()), false, 2, null);
        } catch (CheckoutException e11) {
            n0(e11);
        }
    }

    @Override // ol.d0
    public i70.g<j> k() {
        return this.viewFlow;
    }

    @Override // com.adyen.threeds2.ChallengeStatusHandler
    public void onCompletion(ChallengeResult result) {
        s.i(result, "result");
        if (result instanceof ChallengeResult.Cancelled) {
            J0(a.EnumC0411a.CANCELLED);
            z0((ChallengeResult.Cancelled) result);
            return;
        }
        if (result instanceof ChallengeResult.Completed) {
            J0(a.EnumC0411a.COMPLETED);
            A0(((ChallengeResult.Completed) result).getTransactionStatus());
        } else if (result instanceof ChallengeResult.Error) {
            J0(a.EnumC0411a.ERROR);
            B0((ChallengeResult.Error) result);
        } else if (result instanceof ChallengeResult.Timeout) {
            J0(a.EnumC0411a.TIMEOUT);
            D0((ChallengeResult.Timeout) result);
        }
    }

    @Override // nf.b
    /* JADX INFO: renamed from: p0, reason: from getter */
    public Adyen3DS2ComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.b
    public void q(f70.o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        jd.e.f41875a.b(this);
    }

    @Override // nf.a
    public void r(LifecycleOwner lifecycleOwner, f70.o0 coroutineScope, z30.l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(z(), w(), null, lifecycleOwner, coroutineScope, callback);
    }

    public final void v0(Activity activity, String encodedFingerprintToken, boolean submitFingerprintAutomatically) {
        s.i(activity, "activity");
        s.i(encodedFingerprintToken, "encodedFingerprintToken");
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = d.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "identifyShopper - submitFingerprintAutomatically: " + submitFingerprintAutomatically, null);
        }
        try {
            FingerprintToken fingerprintTokenK0 = k0(encodedFingerprintToken);
            ConfigParameters configParametersG0 = g0(fingerprintTokenK0);
            if (configParametersG0 == null) {
                O0(i.THREEDS2_FINGERPRINT_CREATION, "Fingerprint creation failed because the token is partial");
                n0(new ComponentException("Failed to create ConfigParameters.", null, 2, null));
            } else {
                k.d(q0(), this.coroutineDispatcher.plus(new c(l0.INSTANCE, this)), null, new C0589d(activity, configParametersG0, fingerprintTokenK0, submitFingerprintAutomatically, null), 2, null);
            }
        } catch (CheckoutException e11) {
            P0(this, i.THREEDS2_TOKEN_DECODING, null, 2, null);
            n0(new ComponentException("Failed to decode fingerprint token", e11));
        }
    }

    @Override // nf.a
    public i70.g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ef.x
    /* JADX INFO: renamed from: x, reason: from getter */
    public s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }

    @Override // nf.c
    public i70.g<ActionComponentData> z() {
        return this.detailsFlow;
    }
}
