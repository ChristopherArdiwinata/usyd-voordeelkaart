package gk;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.view.LifecycleOwner;
import androidx.view.s0;
import com.adyen.checkout.components.core.ActionComponentData;
import com.adyen.checkout.components.core.action.Action;
import com.adyen.checkout.components.core.action.QrCodeAction;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.adyen.checkout.core.exception.CheckoutException;
import com.adyen.checkout.core.exception.ComponentException;
import com.adyen.checkout.ui.core.internal.exception.PermissionRequestException;
import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import ef.PermissionRequestData;
import ef.t;
import ef.x;
import ef.y;
import f70.b2;
import f70.k;
import f70.o0;
import ff.a;
import g40.l;
import hk.QRCodeOutputData;
import hk.c;
import i70.b0;
import i70.g;
import i70.r0;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import kf.h;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.m;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.z;
import l30.j0;
import l30.v;
import of.GenericComponentParams;
import of.TimerData;
import ol.j;
import org.json.JSONException;
import org.json.JSONObject;
import pf.o;
import rl.f;
import sf.b;
import x60.r;
import y60.b;
import z30.p;

/* JADX INFO: compiled from: DefaultQRCodeDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001nBQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00172\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b'\u0010(J%\u0010,\u001a\u00020\u00172\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u00020\u00172\b\u0010.\u001a\u0004\u0018\u00010*2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00172\u0006\u0010.\u001a\u00020*H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00109\u001a\u0002082\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u0002062\u0006\u0010;\u001a\u00020%H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00172\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020\u00172\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0017H\u0002¢\u0006\u0004\bG\u0010\u0019J\u0017\u0010J\u001a\u00020\u00172\u0006\u0010I\u001a\u00020HH\u0001¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020\u00172\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ3\u0010U\u001a\u00020\u00172\u0006\u0010Q\u001a\u00020P2\u0006\u0010M\u001a\u00020L2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u00170RH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0017H\u0016¢\u0006\u0004\bW\u0010\u0019J\u001f\u0010Y\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020X2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u0017H\u0016¢\u0006\u0004\b[\u0010\u0019J\u0017\u0010^\u001a\u00020\u00172\u0006\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\u00172\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\b`\u0010DJ\u0017\u0010c\u001a\u00020\u00172\u0006\u0010b\u001a\u00020aH\u0016¢\u0006\u0004\bc\u0010dJ'\u0010g\u001a\u00020\u00172\u0006\u0010b\u001a\u00020a2\u0006\u0010e\u001a\u00020%2\u0006\u0010T\u001a\u00020fH\u0016¢\u0006\u0004\bg\u0010hJ\u001d\u0010k\u001a\u00020\u00172\f\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00170iH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0017H\u0016¢\u0006\u0004\bm\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010xR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010yR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010zR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010}R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020>0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R%\u0010\u0088\u0001\u001a\t\u0012\u0004\u0012\u00020>0\u0084\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\bt\u0010\u0087\u0001R\u001e\u0010\u008c\u0001\u001a\t\u0012\u0004\u0012\u00020A0\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R&\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020A0\u0084\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u0086\u0001\u001a\u0006\b\u008e\u0001\u0010\u0087\u0001R\u001f\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u0090\u00010\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008b\u0001R'\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0090\u00010\u0084\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0086\u0001\u001a\u0006\b\u0094\u0001\u0010\u0087\u0001R\u001e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u0002080\u0089\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u008b\u0001R%\u0010\u0099\u0001\u001a\t\u0012\u0004\u0012\u0002080\u0084\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bN\u0010\u0086\u0001\u001a\u0006\b\u0098\u0001\u0010\u0087\u0001R\u001e\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0080\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010\u0082\u0001R&\u0010\u009c\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0084\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\br\u0010\u0086\u0001\u001a\u0006\b\u0093\u0001\u0010\u0087\u0001R \u0010\u009e\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u009d\u00010\u0080\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bg\u0010\u0082\u0001R)\u0010\u009f\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u009d\u00010\u0084\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0086\u0001\u001a\u0006\b\u0085\u0001\u0010\u0087\u0001R\u001e\u0010¡\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u0089\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b[\u0010\u008b\u0001R'\u0010£\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u0084\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¢\u0001\u0010\u0086\u0001\u001a\u0006\b\u008d\u0001\u0010\u0087\u0001R\u001b\u0010¦\u0001\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010§\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0019\u0010\u00ad\u0001\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R5\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\t\u0010®\u0001\u001a\u0004\u0018\u00010\u001b8B@BX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0005\b³\u0001\u0010\"R\u0016\u0010M\u001a\u00020L8BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001R\u0016\u0010·\u0001\u001a\u00020>8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010@¨\u0006¸\u0001"}, d2 = {"Lgk/a;", "Lgk/b;", "Lef/x;", "Lef/e;", "observerRepository", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lof/m;", "componentParams", "Lkf/h;", "statusRepository", "Lek/a;", "statusCountDownTimer", "Lml/b;", "redirectHandler", "Lef/t;", "paymentDataRepository", "Lrl/f;", "imageSaver", "Lff/b;", "analyticsManager", "<init>", "(Lef/e;Landroidx/lifecycle/s0;Lof/m;Lkf/h;Lek/a;Lml/b;Lef/t;Lrl/f;Lff/b;)V", "Ll30/j0;", i.f21760u, "()V", "q0", "Lcom/adyen/checkout/components/core/action/QrCodeAction;", "action", "Landroid/app/Activity;", "activity", "k0", "(Lcom/adyen/checkout/components/core/action/QrCodeAction;Landroid/app/Activity;)V", "j0", "(Lcom/adyen/checkout/components/core/action/QrCodeAction;)V", "l0", "(Landroid/app/Activity;Lcom/adyen/checkout/components/core/action/QrCodeAction;)V", "", "paymentData", "t0", "(Ljava/lang/String;Lcom/adyen/checkout/components/core/action/QrCodeAction;)V", "Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "result", "n0", "(Ljava/lang/Object;Lcom/adyen/checkout/components/core/action/QrCodeAction;)V", "statusResponse", "b0", "(Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;Lcom/adyen/checkout/components/core/action/QrCodeAction;)V", "m0", "(Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;)V", "", "s0", "(Lcom/adyen/checkout/components/core/action/QrCodeAction;)Z", "Lorg/json/JSONObject;", "details", "Lcom/adyen/checkout/components/core/ActionComponentData;", "T", "(Lorg/json/JSONObject;)Lcom/adyen/checkout/components/core/ActionComponentData;", StatusResponse.PAYLOAD, "W", "(Ljava/lang/String;)Lorg/json/JSONObject;", "Lhk/a;", "Y", "()Lhk/a;", "Lcom/adyen/checkout/core/exception/CheckoutException;", "e", "e0", "(Lcom/adyen/checkout/core/exception/CheckoutException;)V", "d0", "(Lorg/json/JSONObject;)V", m20.a.f49005b, "", "millisUntilFinished", "o0", "(J)V", "Lf70/o0;", "coroutineScope", "q", "(Lf70/o0;)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lef/b;", "callback", "r", "(Landroidx/lifecycle/LifecycleOwner;Lf70/o0;Lz30/l;)V", "p0", "Lcom/adyen/checkout/components/core/action/Action;", "K", "(Lcom/adyen/checkout/components/core/action/Action;Landroid/app/Activity;)V", "B", "Landroid/content/Intent;", "intent", "h", "(Landroid/content/Intent;)V", "Z", "Landroid/content/Context;", "context", i.f21752m, "(Landroid/content/Context;)V", "requiredPermission", "Lsf/f;", "y", "(Landroid/content/Context;Ljava/lang/String;Lsf/f;)V", "Lkotlin/Function0;", "listener", "d", "(Lz30/a;)V", "f", "a", "Lef/e;", "b", "Landroidx/lifecycle/s0;", "x", "()Landroidx/lifecycle/s0;", "c", "Lof/m;", "g0", "()Lof/m;", "Lkf/h;", "Lek/a;", "Lml/b;", "g", "Lef/t;", "Lrl/f;", "i", "Lff/b;", "Li70/b0;", "j", "Li70/b0;", "_outputDataFlow", "Li70/g;", "k", "Li70/g;", "()Li70/g;", "outputDataFlow", "Lh70/g;", "l", "Lh70/g;", "exceptionChannel", "m", "w", "exceptionFlow", "Lef/w;", "n", "permissionChannel", "o", "A", "permissionFlow", "p", "detailsChannel", "z", "detailsFlow", "Lof/s;", "_timerFlow", "timerFlow", "Lol/j;", "_viewFlow", "viewFlow", "Lhk/c;", "eventChannel", "C", "eventFlow", m20.a.f49006c, "Lf70/o0;", "_coroutineScope", "Lf70/b2;", "E", "Lf70/b2;", "statusPollingJob", "F", "J", "maxPollingDurationMillis", "<set-?>", i.f21753n, "Lef/y;", "f0", "()Lcom/adyen/checkout/components/core/action/QrCodeAction;", "r0", "h0", "()Lf70/o0;", "i0", "outputData", "qr-code_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a implements gk.b, x {
    private static final long Q;
    private static final long X;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final g<j> viewFlow;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final h70.g<hk.c> eventChannel;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final g<hk.c> eventFlow;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private o0 _coroutineScope;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private b2 statusPollingJob;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private long maxPollingDurationMillis;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final y action;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final ef.e observerRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final s0 savedStateHandle;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final GenericComponentParams componentParams;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final h statusRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ek.a statusCountDownTimer;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ml.b redirectHandler;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final t paymentDataRepository;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final f imageSaver;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ff.b analyticsManager;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final b0<QRCodeOutputData> _outputDataFlow;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final g<QRCodeOutputData> outputDataFlow;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final h70.g<CheckoutException> exceptionChannel;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final g<CheckoutException> exceptionFlow;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final h70.g<PermissionRequestData> permissionChannel;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final g<PermissionRequestData> permissionFlow;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final h70.g<ActionComponentData> detailsChannel;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final g<ActionComponentData> detailsFlow;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final b0<TimerData> _timerFlow;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final g<TimerData> timerFlow;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final b0<j> _viewFlow;
    static final /* synthetic */ l<Object>[] M = {kotlin.jvm.internal.o0.f(new z(a.class, "action", "getAction()Lcom/adyen/checkout/components/core/action/QrCodeAction;", 0))};
    private static final List<String> N = u.q("duitnow", "pix", "paynow", "promptpay", "upi_qr");

    /* JADX INFO: compiled from: DefaultQRCodeDelegate.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "millisUntilFinished", "Ll30/j0;", "a", "(J)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends kotlin.jvm.internal.u implements z30.l<Long, j0> {
        b() {
            super(1);
        }

        public final void a(long j11) {
            a.this.o0(j11);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(Long l11) {
            a(l11.longValue());
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultQRCodeDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.qrcode.internal.ui.DefaultQRCodeDelegate$downloadQRImage$1", f = "DefaultQRCodeDelegate.kt", l = {344}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lf70/o0;", "Ll30/j0;", "<anonymous>", "(Lf70/o0;)V"}, k = 3, mv = {1, 9, 0})
    static final class c extends m implements p<o0, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f32532a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f32534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f32535d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, String str, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f32534c = context;
            this.f32535d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            return a.this.new c(this.f32534c, this.f32535d, continuation);
        }

        @Override // z30.p
        public final Object invoke(o0 o0Var, Continuation<? super j0> continuation) {
            return ((c) create(o0Var, continuation)).invokeSuspend(j0.f45804a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object objK;
            Object objF = q30.b.f();
            int i11 = this.f32532a;
            if (i11 == 0) {
                v.b(obj);
                f fVar = a.this.imageSaver;
                Context context = this.f32534c;
                a aVar = a.this;
                String qrImageUrl = aVar.b().getQrImageUrl();
                if (qrImageUrl == null) {
                    qrImageUrl = "";
                }
                String str = this.f32535d;
                this.f32532a = 1;
                cVar = this;
                objK = f.k(fVar, context, aVar, qrImageUrl, str, null, cVar, 16, null);
                if (objK == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                v.b(obj);
                objK = ((l30.u) obj).getValue();
                cVar = this;
            }
            a aVar2 = a.this;
            Throwable thE = l30.u.e(objK);
            if (thE == null) {
                aVar2.eventChannel.a(c.a.C0498c.f35321a);
            } else if (thE instanceof PermissionRequestException) {
                aVar2.eventChannel.a(c.a.b.f35320a);
            } else {
                aVar2.eventChannel.a(new c.a.Failure(thE));
            }
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultQRCodeDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {1, 9, 0})
    static final class d extends kotlin.jvm.internal.u implements z30.a<j0> {
        d() {
            super(0);
        }

        public final void a() {
            a.this.B();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ j0 invoke() {
            a();
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: DefaultQRCodeDelegate.kt */
    @kotlin.coroutines.jvm.internal.f(c = "com.adyen.checkout.qrcode.internal.ui.DefaultQRCodeDelegate$startStatusPolling$1", f = "DefaultQRCodeDelegate.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ll30/u;", "Lcom/adyen/checkout/components/core/internal/data/model/StatusResponse;", "it", "Ll30/j0;", "<anonymous>", "(Ll30/u;)V"}, k = 3, mv = {1, 9, 0})
    static final class e extends m implements p<l30.u<? extends StatusResponse>, Continuation<? super j0>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f32537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f32538b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ QrCodeAction f32540d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(QrCodeAction qrCodeAction, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f32540d = qrCodeAction;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Continuation<j0> create(Object obj, Continuation<?> continuation) {
            e eVar = a.this.new e(this.f32540d, continuation);
            eVar.f32538b = obj;
            return eVar;
        }

        @Override // z30.p
        public /* bridge */ /* synthetic */ Object invoke(l30.u<? extends StatusResponse> uVar, Continuation<? super j0> continuation) {
            return invoke(uVar.getValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            q30.b.f();
            if (this.f32537a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v.b(obj);
            a.this.n0(((l30.u) this.f32538b).getValue(), this.f32540d);
            return j0.f45804a;
        }

        public final Object invoke(Object obj, Continuation<? super j0> continuation) {
            return ((e) create(l30.u.a(obj), continuation)).invokeSuspend(j0.f45804a);
        }
    }

    static {
        b.Companion companion = y60.b.INSTANCE;
        Q = y60.b.w(y60.d.C(1, y60.e.SECONDS));
        X = y60.b.w(y60.d.C(15, y60.e.MINUTES));
    }

    public a(ef.e observerRepository, s0 savedStateHandle, GenericComponentParams componentParams, h statusRepository, ek.a statusCountDownTimer, ml.b redirectHandler, t paymentDataRepository, f imageSaver, ff.b bVar) {
        s.i(observerRepository, "observerRepository");
        s.i(savedStateHandle, "savedStateHandle");
        s.i(componentParams, "componentParams");
        s.i(statusRepository, "statusRepository");
        s.i(statusCountDownTimer, "statusCountDownTimer");
        s.i(redirectHandler, "redirectHandler");
        s.i(paymentDataRepository, "paymentDataRepository");
        s.i(imageSaver, "imageSaver");
        this.observerRepository = observerRepository;
        this.savedStateHandle = savedStateHandle;
        this.componentParams = componentParams;
        this.statusRepository = statusRepository;
        this.statusCountDownTimer = statusCountDownTimer;
        this.redirectHandler = redirectHandler;
        this.paymentDataRepository = paymentDataRepository;
        this.imageSaver = imageSaver;
        this.analyticsManager = bVar;
        b0<QRCodeOutputData> b0VarA = r0.a(Y());
        this._outputDataFlow = b0VarA;
        this.outputDataFlow = b0VarA;
        h70.g<CheckoutException> gVarA = pf.c.a();
        this.exceptionChannel = gVarA;
        this.exceptionFlow = i70.i.S(gVarA);
        h70.g<PermissionRequestData> gVarA2 = pf.c.a();
        this.permissionChannel = gVarA2;
        this.permissionFlow = i70.i.S(gVarA2);
        h70.g<ActionComponentData> gVarA3 = pf.c.a();
        this.detailsChannel = gVarA3;
        this.detailsFlow = i70.i.S(gVarA3);
        b0<TimerData> b0VarA2 = r0.a(new TimerData(0L, 0));
        this._timerFlow = b0VarA2;
        this.timerFlow = b0VarA2;
        b0<j> b0VarA3 = r0.a(null);
        this._viewFlow = b0VarA3;
        this.viewFlow = b0VarA3;
        h70.g<hk.c> gVarA4 = pf.c.a();
        this.eventChannel = gVarA4;
        this.eventFlow = i70.i.S(gVarA4);
        this.maxPollingDurationMillis = X;
        this.action = new y("ACTION_KEY");
    }

    private final void L() {
        this.statusCountDownTimer.a(this.maxPollingDurationMillis, Q, new b());
    }

    private final void S() {
        r0(null);
    }

    private final ActionComponentData T(JSONObject details) {
        return new ActionComponentData(this.paymentDataRepository.b(), details);
    }

    private final JSONObject W(String payload) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(StatusResponse.PAYLOAD, payload);
            return jSONObject;
        } catch (JSONException e11) {
            e0(new ComponentException("Failed to create details.", e11));
            return jSONObject;
        }
    }

    private final QRCodeOutputData Y() {
        return new QRCodeOutputData(false, null, null, null, null, 24, null);
    }

    private final void b0(StatusResponse statusResponse, QrCodeAction action) {
        String str;
        boolean z11 = statusResponse != null && o.f61448a.a(statusResponse);
        if (action.getQrCodeData() != null) {
            String strEncode = Uri.encode(action.getQrCodeData());
            t0 t0Var = t0.f45130a;
            String str2 = String.format("%sbarcode.shtml?barcodeType=qrCode&fileType=png&data=%s", Arrays.copyOf(new Object[]{getComponentParams().getEnvironment().getCheckoutShopperBaseUrl().toString(), strEncode}, 2));
            s.h(str2, "format(...)");
            str = str2;
        } else {
            str = null;
        }
        String paymentMethodType = action.getPaymentMethodType();
        this._outputDataFlow.a(new QRCodeOutputData(z11, action.getPaymentMethodType(), action.getQrCodeData(), str, paymentMethodType != null ? hk.b.INSTANCE.a(paymentMethodType).getMessageTextResource() : null));
    }

    private final void d0(JSONObject details) {
        this.detailsChannel.a(T(details));
        S();
    }

    private final void e0(CheckoutException e11) {
        this.exceptionChannel.a(e11);
        S();
    }

    private final QrCodeAction f0() {
        return (QrCodeAction) this.action.getValue(this, M[0]);
    }

    private final o0 h0() {
        o0 o0Var = this._coroutineScope;
        if (o0Var != null) {
            return o0Var;
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    private final void j0(QrCodeAction action) {
        if (s0(action)) {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Action does not require a view, redirecting.", null);
            }
            this._viewFlow.a(gk.c.REDIRECT);
            return;
        }
        String paymentData = action.getPaymentData();
        if (paymentData != null) {
            gk.c cVar = gk.c.SIMPLE_QR_CODE;
            String paymentMethodType = action.getPaymentMethodType();
            if (paymentMethodType != null) {
                hk.b bVarA = hk.b.INSTANCE.a(paymentMethodType);
                gk.c viewType = bVarA.getViewType();
                this.maxPollingDurationMillis = bVarA.getMaxPollingDurationMillis();
                cVar = viewType;
            }
            this._viewFlow.a(cVar);
            b0(null, action);
            L();
            t0(paymentData, action);
            this.statusCountDownTimer.c();
            return;
        }
        sf.a aVar2 = sf.a.ERROR;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = a.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            companion2.a().a(aVar2, "CO." + name2, "Payment data is null", null);
        }
        e0(new ComponentException("Payment data is null", null, 2, null));
    }

    private final void k0(QrCodeAction action, Activity activity) {
        if (s0(action)) {
            l0(activity, action);
        }
    }

    private final void l0(Activity activity, QrCodeAction action) {
        String url = action.getUrl();
        try {
            sf.a aVar = sf.a.DEBUG;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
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
            e0(e11);
        }
    }

    private final void m0(StatusResponse statusResponse) {
        String payload = statusResponse.getPayload();
        if (o.f61448a.a(statusResponse) && payload != null && payload.length() != 0) {
            d0(W(payload));
            return;
        }
        e0(new ComponentException("Payment was not completed. - " + statusResponse.getResultCode(), null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(Object result, QrCodeAction action) {
        Throwable thE = l30.u.e(result);
        if (thE != null) {
            sf.a aVar = sf.a.ERROR;
            b.Companion companion = sf.b.INSTANCE;
            if (companion.a().b(aVar)) {
                String name = a.class.getName();
                s.f(name);
                String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
                if (strC1.length() != 0) {
                    name = r.I0(strC1, "Kt");
                }
                companion.a().a(aVar, "CO." + name, "Error while polling status", thE);
            }
            e0(new ComponentException("Error while polling status", thE));
            return;
        }
        StatusResponse statusResponse = (StatusResponse) result;
        sf.a aVar2 = sf.a.VERBOSE;
        b.Companion companion2 = sf.b.INSTANCE;
        if (companion2.a().b(aVar2)) {
            String name2 = a.class.getName();
            s.f(name2);
            String strC12 = r.c1(r.g1(name2, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC12.length() != 0) {
                name2 = r.I0(strC12, "Kt");
            }
            sf.b bVarA = companion2.a();
            bVarA.a(aVar2, "CO." + name2, "Status changed - " + statusResponse.getResultCode(), null);
        }
        b0(statusResponse, action);
        if (o.f61448a.a(statusResponse)) {
            m0(statusResponse);
        }
    }

    private final void q0() {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        if (companion.a().b(aVar)) {
            String name = a.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), com.modiface.mfecommon.utils.h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            companion.a().a(aVar, "CO." + name, "Restoring state", null);
        }
        QrCodeAction qrCodeActionF0 = f0();
        if (qrCodeActionF0 != null) {
            j0(qrCodeActionF0);
        }
    }

    private final void r0(QrCodeAction qrCodeAction) {
        this.action.a(this, M[0], qrCodeAction);
    }

    private final boolean s0(QrCodeAction action) {
        return !u.h0(N, action.getPaymentMethodType());
    }

    private final void t0(String paymentData, QrCodeAction action) {
        b2 b2Var = this.statusPollingJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.statusPollingJob = i70.i.K(i70.i.P(this.statusRepository.b(paymentData, this.maxPollingDurationMillis), new e(action, null)), h0());
    }

    @Override // nf.f
    public g<PermissionRequestData> A() {
        return this.permissionFlow;
    }

    @Override // nf.h
    public void B() {
        String strB = this.paymentDataRepository.b();
        if (strB == null) {
            return;
        }
        this.statusRepository.a(strB);
    }

    @Override // nf.a
    public void K(Action action, Activity activity) {
        s.i(action, "action");
        s.i(activity, "activity");
        if (!(action instanceof QrCodeAction)) {
            e0(new ComponentException("Unsupported action", null, 2, null));
            return;
        }
        QrCodeAction qrCodeAction = (QrCodeAction) action;
        r0(qrCodeAction);
        this.paymentDataRepository.d(action.getPaymentData());
        ff.j jVar = ff.j.f30326a;
        String paymentMethodType = action.getPaymentMethodType();
        String str = paymentMethodType == null ? "" : paymentMethodType;
        String type = action.getType();
        a.Log logB = ff.j.b(jVar, str, type == null ? "" : type, null, 4, null);
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(logB);
        }
        k0(qrCodeAction, activity);
        j0(qrCodeAction);
    }

    @Override // gk.b
    public void P(Context context) {
        s.i(context, "context");
        String paymentMethodType = b().getPaymentMethodType();
        if (paymentMethodType == null) {
            paymentMethodType = "";
        }
        pf.j jVar = pf.j.f61443a;
        Calendar calendar = Calendar.getInstance();
        s.h(calendar, "getInstance(...)");
        String strB = pf.j.b(jVar, calendar, null, 2, null);
        t0 t0Var = t0.f45130a;
        String str = String.format("%s-%s.png", Arrays.copyOf(new Object[]{paymentMethodType, strB}, 2));
        s.h(str, "format(...)");
        a.Info infoD = ff.j.f30326a.d(paymentMethodType, "qr_download_button");
        ff.b bVar = this.analyticsManager;
        if (bVar != null) {
            bVar.b(infoD);
        }
        k.d(h0(), null, null, new c(context, str, null), 3, null);
    }

    @Override // nf.a
    public void Z(CheckoutException e11) {
        s.i(e11, "e");
        e0(e11);
    }

    @Override // nf.i
    public g<QRCodeOutputData> c() {
        return this.outputDataFlow;
    }

    @Override // nf.g
    public void d(z30.a<j0> listener) {
        s.i(listener, "listener");
        this.redirectHandler.d(listener);
    }

    @Override // nf.b
    public void f() {
        p0();
        b2 b2Var = this.statusPollingJob;
        if (b2Var != null) {
            b2.a.a(b2Var, null, 1, null);
        }
        this.statusPollingJob = null;
        this.statusCountDownTimer.b();
        this._coroutineScope = null;
        this.redirectHandler.b();
    }

    @Override // nf.b
    /* JADX INFO: renamed from: g0, reason: from getter */
    public GenericComponentParams getComponentParams() {
        return this.componentParams;
    }

    @Override // nf.d
    public void h(Intent intent) {
        s.i(intent, "intent");
        try {
            d0(this.redirectHandler.c(intent.getData()));
        } catch (CheckoutException e11) {
            e0(e11);
        }
    }

    @Override // nf.i
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public QRCodeOutputData b() {
        return this._outputDataFlow.getValue();
    }

    @Override // ol.d0
    public g<j> k() {
        return this.viewFlow;
    }

    @Override // gk.b
    public g<hk.c> m() {
        return this.eventFlow;
    }

    @Override // nf.h
    public g<TimerData> o() {
        return this.timerFlow;
    }

    public final void o0(long millisUntilFinished) {
        this._timerFlow.a(new TimerData(millisUntilFinished, (int) ((((long) 100) * millisUntilFinished) / this.maxPollingDurationMillis)));
    }

    public void p0() {
        this.observerRepository.b();
    }

    @Override // nf.b
    public void q(o0 coroutineScope) {
        s.i(coroutineScope, "coroutineScope");
        this._coroutineScope = coroutineScope;
        q0();
    }

    @Override // nf.a
    public void r(LifecycleOwner lifecycleOwner, o0 coroutineScope, z30.l<? super ef.b, j0> callback) {
        s.i(lifecycleOwner, "lifecycleOwner");
        s.i(coroutineScope, "coroutineScope");
        s.i(callback, "callback");
        this.observerRepository.a(z(), w(), A(), lifecycleOwner, coroutineScope, callback);
        pf.m.a(lifecycleOwner, new d());
    }

    @Override // nf.a
    public g<CheckoutException> w() {
        return this.exceptionFlow;
    }

    @Override // ef.x
    /* JADX INFO: renamed from: x, reason: from getter */
    public s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }

    @Override // vf.d
    public void y(Context context, String requiredPermission, sf.f callback) {
        s.i(context, "context");
        s.i(requiredPermission, "requiredPermission");
        s.i(callback, "callback");
        this.permissionChannel.a(new PermissionRequestData(requiredPermission, callback));
    }

    @Override // nf.c
    public g<ActionComponentData> z() {
        return this.detailsFlow;
    }
}
